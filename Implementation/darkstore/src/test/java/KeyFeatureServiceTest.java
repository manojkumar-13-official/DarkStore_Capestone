import org.example.dao.interfaces.KeyFeatureDao;
import org.example.exception.InSufficientStockException;
import org.example.exception.InvalidCouponException;
import org.example.service.KeyFeatureService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class KeyFeatureServiceTest {

    private FakeKeyFeatureDao fakeDao;
    private KeyFeatureService keyFeatureService;

    @BeforeEach
    void setUp() {
        fakeDao = new FakeKeyFeatureDao();
        keyFeatureService = new KeyFeatureService(fakeDao);
    }

    // Simple fake DAO (replaces Mockito so it works cleanly on Java 25)
    private static class FakeKeyFeatureDao implements KeyFeatureDao {
        int nextOrderId = 101;
        String statusResponse = "";
        String cancelResponse = "";
        Exception exceptionToThrow = null;
        int placeOrderCalls = 0;
        int statusCalls = 0;
        int cancelCalls = 0;
        int lowStockCalls = 0;
        int reportsCalls = 0;

        @Override
        public int placeOrderWithCart(int customerId, int darkStoreId, String deliveryAddress,
                                      Map<Integer, Integer> cart, String couponCode)
                throws InSufficientStockException, InvalidCouponException, SQLException {
            placeOrderCalls++;
            if (exceptionToThrow instanceof InSufficientStockException e) throw e;
            if (exceptionToThrow instanceof InvalidCouponException e) throw e;
            if (exceptionToThrow instanceof SQLException e) throw e;
            return nextOrderId;
        }

        @Override
        public String updateOrderStatus(int orderId, String newStatus, Integer riderId) throws SQLException {
            statusCalls++;
            if (exceptionToThrow instanceof SQLException e) throw e;
            return statusResponse;
        }

        @Override
        public String cancelOrderAndRestoreStock(int orderId) throws SQLException {
            cancelCalls++;
            if (exceptionToThrow instanceof SQLException e) throw e;
            return cancelResponse;
        }

        @Override
        public void printLowStockAndRestockReport(int threshold) throws SQLException {
            lowStockCalls++;
            if (exceptionToThrow instanceof SQLException e) throw e;
        }

        @Override
        public void printExpiredAndBestSellingReports() throws SQLException {
            reportsCalls++;
            if (exceptionToThrow instanceof SQLException e) throw e;
        }
    }

    // 1. FR2: Place order successfully without coupon
    @Test
    void testPlaceOrderWithoutCoupon_Success() throws Exception {
        Map<Integer, Integer> cart = new LinkedHashMap<>();
        cart.put(1, 2);
        fakeDao.nextOrderId = 101;

        int orderId = keyFeatureService.placeOrderWithCart(1, 1, "siruseri", cart, "");

        assertEquals(101, orderId);
        assertEquals(1, fakeDao.placeOrderCalls);
    }

    // 2. FR2 + BR4: Place order successfully with valid coupon
    @Test
    void testPlaceOrderWithValidCoupon_Success() throws Exception {
        Map<Integer, Integer> cart = new LinkedHashMap<>();
        cart.put(1, 5);
        fakeDao.nextOrderId = 102;

        int orderId = keyFeatureService.placeOrderWithCart(1, 1, "anna nagar", cart, "save50");

        assertEquals(102, orderId);
        assertEquals(1, fakeDao.placeOrderCalls);
    }

    // 3. BR1 & BR2 & BR3: Insufficient non-expired stock throws InSufficientStockException
    @Test
    void testPlaceOrder_InsufficientStock_ThrowsException() {
        Map<Integer, Integer> cart = new LinkedHashMap<>();
        cart.put(1, 100);
        fakeDao.exceptionToThrow = new InSufficientStockException("Insufficient non-expired stock for Product ID 1");

        InSufficientStockException ex = assertThrows(
                InSufficientStockException.class,
                () -> keyFeatureService.placeOrderWithCart(1, 1, "velachery", cart, "")
        );

        assertTrue(ex.getMessage().contains("Insufficient non-expired stock"));
    }

    // 4. BR3: Zero or negative quantity throws InSufficientStockException
    @Test
    void testPlaceOrder_InvalidQuantity_ThrowsException() {
        Map<Integer, Integer> cart = new LinkedHashMap<>();
        cart.put(2, 0);
        fakeDao.exceptionToThrow = new InSufficientStockException("Quantity must be greater than 0 for product ID 2");

        assertThrows(
                InSufficientStockException.class,
                () -> keyFeatureService.placeOrderWithCart(1, 1, "adyar", cart, "")
        );
    }

    // 5. BR4: Expired coupon throws InvalidCouponException
    @Test
    void testPlaceOrder_ExpiredCoupon_ThrowsException() {
        Map<Integer, Integer> cart = new LinkedHashMap<>();
        cart.put(1, 3);
        fakeDao.exceptionToThrow = new InvalidCouponException("Coupon 'old10' expired");

        InvalidCouponException ex = assertThrows(
                InvalidCouponException.class,
                () -> keyFeatureService.placeOrderWithCart(1, 1, "chennai", cart, "old10")
        );

        assertTrue(ex.getMessage().contains("expired"));
    }

    // 6. BR4: Cart below minimum amount throws InvalidCouponException
    @Test
    void testPlaceOrder_CouponBelowMinAmount_ThrowsException() {
        Map<Integer, Integer> cart = new LinkedHashMap<>();
        cart.put(1, 1);
        fakeDao.exceptionToThrow = new InvalidCouponException("Cart subtotal is below minimum");

        assertThrows(
                InvalidCouponException.class,
                () -> keyFeatureService.placeOrderWithCart(1, 1, "chennai", cart, "big100")
        );
    }

    // 7. FR2: Database error during placeOrder propagates SQLException
    @Test
    void testPlaceOrder_DatabaseError_ThrowsSQLException() {
        Map<Integer, Integer> cart = new LinkedHashMap<>();
        cart.put(1, 2);
        fakeDao.exceptionToThrow = new SQLException("Connection lost");

        assertThrows(
                SQLException.class,
                () -> keyFeatureService.placeOrderWithCart(1, 1, "chennai", cart, "")
        );
    }

    // 8. FR3: Pack order successfully
    @Test
    void testUpdateOrderStatus_Packed_Success() throws Exception {
        fakeDao.statusResponse = "Order 101 marked as PACKED.";

        String result = keyFeatureService.updateOrderStatus(101, "packed", null);

        assertEquals("Order 101 marked as PACKED.", result);
        assertEquals(1, fakeDao.statusCalls);
    }

    // 9. FR3: Assign rider and dispatch order
    @Test
    void testUpdateOrderStatus_OutForDelivery_Success() throws Exception {
        fakeDao.statusResponse = "Rider 5 assigned. Order 101 is OUT_FOR_DELIVERY.";

        String result = keyFeatureService.updateOrderStatus(101, "out_for_delivery", 5);

        assertTrue(result.contains("OUT_FOR_DELIVERY"));
        assertEquals(1, fakeDao.statusCalls);
    }

    // 10. FR3: Dispatch fails when riderId is missing
    @Test
    void testUpdateOrderStatus_OutForDelivery_MissingRider() throws Exception {
        fakeDao.statusResponse = "A valid Rider ID is required for 'out_for_delivery'.";

        String result = keyFeatureService.updateOrderStatus(101, "out_for_delivery", null);

        assertTrue(result.contains("valid Rider ID"));
    }

    // 11. FR3: Mark order as delivered
    @Test
    void testUpdateOrderStatus_Delivered_Success() throws Exception {
        fakeDao.statusResponse = "Order 101 marked as DELIVERED.";

        String result = keyFeatureService.updateOrderStatus(101, "delivered", null);

        assertEquals("Order 101 marked as DELIVERED.", result);
    }

    // 12. FR4: Cancel order and restore stock successfully
    @Test
    void testCancelOrderAndRestoreStock_Success() throws Exception {
        fakeDao.cancelResponse = "Order 101 CANCELLED and stock restored successfully.";

        String result = keyFeatureService.cancelOrderAndRestoreStock(101);

        assertTrue(result.contains("CANCELLED"));
        assertEquals(1, fakeDao.cancelCalls);
    }

    // 13. FR4: Cannot cancel an already delivered order
    @Test
    void testCancelOrder_AlreadyDelivered_Rejected() throws Exception {
        fakeDao.cancelResponse = "Cannot cancel an order that is already delivered.";

        String result = keyFeatureService.cancelOrderAndRestoreStock(101);

        assertTrue(result.contains("Cannot cancel"));
    }

    // 14. FR5 & R1: Low-stock and restock suggestions report executes cleanly
    @Test
    void testPrintLowStockAndRestockReport_Success() {
        assertDoesNotThrow(() -> keyFeatureService.printLowStockAndRestockReport(10));
        assertEquals(1, fakeDao.lowStockCalls);
    }

    // 15. R2 & R3: Expired stock value & best-selling products reports execute cleanly
    @Test
    void testPrintExpiredAndBestSellingReports_Success() {
        assertDoesNotThrow(() -> keyFeatureService.printExpiredAndBestSellingReports());
        assertEquals(1, fakeDao.reportsCalls);
    }
}