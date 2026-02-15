package com.example.spring_di_lab.controller;

import com.example.spring_di_lab.service.StoreInfoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StoreController {

    private final StoreInfoService storeInfoService;

    public StoreController(StoreInfoService storeInfoService) {
        this.storeInfoService = storeInfoService;
    }

    @GetMapping("/store")
    public String getStore() {
        return storeInfoService.getStoreInfo();
    }
}
