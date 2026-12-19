package org.example.service;

import org.example.dao.interfaces.StockBatchDao;
import org.example.entity.StockBatch;

import java.util.List;

public class StockBatchService {

    public StockBatchDao stockBatchDao;

    public StockBatchService(StockBatchDao stockBatchDao){
        this.stockBatchDao = stockBatchDao;
    }

    public StockBatch getStockBatchById(int stockBatchId){
        return stockBatchDao.getStockBatchById(stockBatchId);
    }

    public List<StockBatch> getAllStockBatch(){
        return stockBatchDao.getAllStockBatch();
    }

    public String addStockBatch(StockBatch stockBatchData){
        return stockBatchDao.addStockBatch(stockBatchData);
    }

    public StockBatch updateStockBatch(StockBatch stockBatchData){
        return stockBatchDao.updateStockBatch(stockBatchData);
    }

    public String deleteStockBatch(int stockBatchId){
        return stockBatchDao.deleteStockBatch(stockBatchId);
    }
}
