package org.example.service;

import org.example.dao.interfaces.DarkStoreDao;
import org.example.entity.DarkStore;

import java.util.List;

public class DarkStoreService {

    public DarkStoreDao darkStoreDao;

    public DarkStoreService(DarkStoreDao darkStoreDao){
        this.darkStoreDao = darkStoreDao;
    }

    public DarkStore getDarkStoreById(int darkStoreId){
        return darkStoreDao.getDarkStoreById(darkStoreId);
    }

    public List<DarkStore> getAllDarkStore(){
        return darkStoreDao.getAllDarkStore();
    }

    public String addDarkStore(DarkStore darkStoreData){
        return darkStoreDao.addDarkStore(darkStoreData);
    }

    public DarkStore updateDarkStore(DarkStore darkStoreData){
        return darkStoreDao.updateDarkStore(darkStoreData);
    }

    public String deleteDarkStore(int darkStoreId){
        return darkStoreDao.deleteDarkStore(darkStoreId);
    }

}
