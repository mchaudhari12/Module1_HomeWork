package com.coding.cakeBaker.Impl;


import com.coding.cakeBaker.Syrup;
import org.springframework.stereotype.Component;

@Component("chocolateSyrup")
public class ChocolateSyrup implements Syrup {

    @Override
    public String getSyrupType() {
        return "Chocolate Syrup...";
    }

}
