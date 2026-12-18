package org.example.dao.interfaces;


import org.example.entity.DarkStore;

import java.util.List;

public interface DarkStoreDao {
    DarkStore getDarkStoreById(int darkStoreId);

    List<DarkStore> getAllDarkStore();

    String addDarkStore(DarkStore darkStoreData);

    DarkStore updateDarkStore(DarkStore darkStoreData);

    String deleteDarkStore(int darkStoreId);

}
