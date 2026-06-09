package com.pluralsight.sneakerdrops.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class DropService {


    public String getLoadingText(){
        return "Sneaker drops loading...";
    }

}
