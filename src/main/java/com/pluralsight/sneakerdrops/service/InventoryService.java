package com.pluralsight.sneakerdrops.service;

import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    public String getInventoryStatus(){
        return "Inventory module ready.";
    }
}
