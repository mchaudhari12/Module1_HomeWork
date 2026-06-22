package com.coding.cakeBaker.Impl;


import com.coding.cakeBaker.Frosting;
import org.springframework.stereotype.Component;

@Component("chocolateFrosting")
public class ChocolateFrosting implements Frosting {

    @Override
    public String getFrosting() {
        return "Chocolate Frosting...";
    }
}
