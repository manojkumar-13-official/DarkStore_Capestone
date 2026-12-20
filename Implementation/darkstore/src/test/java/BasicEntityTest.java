import org.example.entity.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class BasicEntityTest {

    // 1. Test DarkStore creation and getters
    @Test
    void testDarkStoreCreation() {
        DarkStore store = new DarkStore(1, "siruseri hub", "siruseri, chennai", "603103", "9840100101", "open");

        assertEquals(1, store.getId());
        assertEquals("siruseri hub", store.getName());
        assertEquals("603103", store.getPincode());
        assertEquals("open", store.getStatus());
    }

    // 2. Test Customer creation and fields
    @Test
    void testCustomerCreation() {
        Customer customer = new Customer(1, "arun", "kumar", "9841200001", "siruseri, chennai", "603103");

        assertEquals("arun", customer.getFirstname());
        assertEquals("kumar", customer.getLastname());
        assertEquals("9841200001", customer.getPhone());
        assertEquals("siruseri, chennai", customer.getAddress());
    }

    // 3. Test Product creation and price update
    @Test
    void testProductPriceUpdate() {
        Product product = new Product(1, "milk", 30.0, "dairy", "500 ml");
        product.setPrice(35.0);

        assertEquals("milk", product.getName());
        assertEquals(35.0, product.getPrice());
        assertEquals("500 ml", product.getUnit());
    }

    // 4. Test Rider default status is 'available'
    @Test
    void testRiderDefaultStatus() {
        Rider rider = new Rider();

        assertEquals("available", rider.getStatus());
    }

    // 5. Test Rider status change to 'busy'
    @Test
    void testRiderStatusUpdate() {
        Rider rider = new Rider(1, 1, "karthik", "raja", "9841200010", "available", "bike");
        rider.setStatus("busy");

        assertEquals("busy", rider.getStatus());
        assertEquals("bike", rider.getVehicleType());
    }

    // 6. Test Coupon default values
    @Test
    void testCouponDefaultValues() {
        Coupon coupon = new Coupon();

        assertEquals("flat", coupon.getDiscountType());
        assertEquals(0.0, coupon.getMinAmount());
    }

    // 7. Test Coupon validity date check (not expired)
    @Test
    void testCouponIsValidDate() {
        LocalDate futureDate = LocalDate.now().plusDays(10);
        Coupon coupon = new Coupon(1, "save50", futureDate, 50.0, "flat", 200.0);

        assertFalse(coupon.getValidity().isBefore(LocalDate.now()));
    }

    // 8. Test StockBatch quantity and expiry date
    @Test
    void testStockBatchCreation() {
        LocalDate expiry = LocalDate.now().plusDays(30);
        StockBatch batch = new StockBatch(1, 1, 1, "B101", 50, expiry);

        assertEquals("B101", batch.getBatchNumber());
        assertEquals(50, batch.getQuantityAvailable());
        assertEquals(expiry, batch.getExpiryDate());
    }

    // 9. Test Orders default status and total calculation
    @Test
    void testOrderTotalCalculation() {
        Orders order = new Orders();
        order.setSubtotal(500.0);
        order.setDiscountAmount(50.0);
        order.setTotalAmount(order.getSubtotal() - order.getDiscountAmount());

        assertEquals("placed", order.getStatus());
        assertEquals(450.0, order.getTotalAmount());
        assertNull(order.getRiderId());
        assertNull(order.getDeliveredAt());
    }

    // 10. Test OrderItem subtotal calculation
    @Test
    void testOrderItemSubtotalCalculation() {
        OrderItem item = new OrderItem(1, 1, 1, 1, 4, 25.0, 100.0);

        assertEquals(4 * 25.0, item.getSubtotal());
        assertEquals(4, item.getQuantity());
    }
}