package com.example.spring_di_lab.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class StoreInfoService {

    @Value("${app.store.name}")
    private String storeName;

    @Value("${app.store.open-hour}")
    private String openHour;

    @Value("${app.store.close-hour}")
    private String closeHour;

    public String getStoreInfo() {
        return "Nama Toko: " + storeName +
                "<br>Jam Buka: " + openHour +
                "<br>Jam Tutup: " + closeHour;
    }
}
