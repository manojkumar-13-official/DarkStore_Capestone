package org.example.service;

import org.example.dao.interfaces.RiderDao;
import org.example.entity.Rider;

import java.util.List;

public class RiderService {
    public RiderDao riderDao = null;
    public RiderService(RiderDao riderDao){
        this.riderDao = riderDao;
    }

    public Rider getRiderById(int riderId){
        return riderDao.getRiderById(riderId);
    }

    public List<Rider> getAllRiders(){
        return riderDao.getAllRiders();
    }

    public String addRider(Rider riderData){
        return riderDao.addRider(riderData);
    }

    public Rider updateRider(Rider riderData){
        return riderDao.updateRider(riderData);
    }

    public String deleteRider(int riderId){
        return riderDao.deleteRider(riderId);
    }
}
