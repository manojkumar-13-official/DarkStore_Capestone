package org.example.dao.interfaces;

import org.example.entity.StockBatch;

import java.util.List;

public interface StockBatchDao {
    StockBatch getStockBatchById(int stockBatchId);
    List<StockBatch> getAllStockBatch();
    String addStockBatch(StockBatch stockBatchData);
    StockBatch updateStockBatch(StockBatch stockBatchData);
    String deleteStockBatch(int stockBatchId);
}
