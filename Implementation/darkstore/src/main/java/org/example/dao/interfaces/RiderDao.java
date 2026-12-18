package org.example.dao.interfaces;

import org.example.entity.Rider;

import java.util.List;

public interface RiderDao {
    Rider getRiderById(int riderId);

    List<Rider> getAllRiders();

    String addRider(Rider riderData);

    Rider updateRider(Rider riderData);

    String deleteRider(int riderId);
}
