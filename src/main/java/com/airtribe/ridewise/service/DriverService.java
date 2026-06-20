package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Driver;

import java.util.*;

public class DriverService {

    private final Map<String, Driver> drivers = new HashMap<>();

    public void addDriver(Driver driver) {
        drivers.put(driver.getId(), driver);
    }

    public List<Driver> getAvailableDrivers() {

        return drivers.values()
                .stream()
                .filter(Driver::isAvailable)
                .toList();
    }
}