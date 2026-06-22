package com.coding.cakeBaker;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class BakeCake {

    final Frosting frosting;
    final Syrup syrup;

    public BakeCake(@Qualifier("chocolateFrosting") Frosting frosting, @Qualifier("chocolateSyrup") Syrup syrup){
        this.frosting = frosting;
        this.syrup = syrup;
    }

    public void makeCake(){
        System.out.println("Cake is being baked...");
        System.out.println("Frosting  : " + frosting.getFrosting());
        System.out.println("Syrup : " + syrup.getSyrupType());
        System.out.println("Cake is Ready...");
    }

}
