package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Rider;

import java.util.HashMap;
import java.util.Map;

public class RiderService {

    private final Map<String, Rider> riders = new HashMap<>();

    public void addRider(Rider rider) {
        riders.put(rider.getId(), rider);
    }

    public Rider getRider(String id) {
        return riders.get(id);
    }
}