package com.coding.cakeBaker.Impl;


import com.coding.cakeBaker.Frosting;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component("strawberryFrosting")
public class StrawberryFrosting  implements Frosting {

    @Override
    public String getFrosting() {
        return "Strawberry Frosting...";
    }
}
