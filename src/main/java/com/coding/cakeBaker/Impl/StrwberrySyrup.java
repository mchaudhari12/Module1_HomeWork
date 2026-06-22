package com.coding.cakeBaker.Impl;


import com.coding.cakeBaker.Syrup;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("strawberrySyrup")
public class StrwberrySyrup implements Syrup {

    @Override
    public String getSyrupType() {
        return "Strwberry Syrup...";
    }
}
