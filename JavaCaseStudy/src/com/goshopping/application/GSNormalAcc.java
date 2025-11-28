//To implement the factory for GoShopping platform.

package com.goshopping.application;

import com.goshopping.framework.NormalAcc;

public class GSNormalAcc extends NormalAcc {

    public GSNormalAcc(int accNo, String accNm, float charges, float deliveryCharges) {
        super(accNo, accNm, charges, deliveryCharges);
    }

    @Override
    public void bookProduct(float amount) {
        super.bookProduct(amount);
        System.out.println("GoShopping Normal: Upgrade to Prime to avoid delivery charges!");
    }

    @Override
    public String toString() {
        return "GSNormalAcc [accNo=" + getAccNo() + ", accNm=" + getAccNm()
                + ", charges=" + getCharges() + ", deliveryCharges=" + getDeliveryCharges() + "]";
    }
}
