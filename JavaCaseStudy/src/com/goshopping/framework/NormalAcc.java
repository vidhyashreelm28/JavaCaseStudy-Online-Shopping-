/*
   To model the behavior of Normal shopping accounts.
   Normal users pay extra delivery charges.
*/
package com.goshopping.framework;

public abstract class NormalAcc extends ShopAcc {

    private final float deliveryCharges;

    public NormalAcc(int accNo, String accNm, float charges, float deliveryCharges) {
        super(accNo, accNm, charges);
        this.deliveryCharges = deliveryCharges;
    }

    public float getDeliveryCharges() {
        return deliveryCharges;
    }

    @Override
    public void bookProduct(float amount) {
        float total = amount + deliveryCharges;
        setCharges(total);

        System.out.println("Normal Account: Product booked WITH delivery charges.");
        System.out.println("Product Amount: " + amount);
        System.out.println("Delivery Charges: " + deliveryCharges);
        System.out.println("Total: " + total);
    }

    @Override
    public String toString() {
        return "NormalAcc [accNo=" + getAccNo() + ", accNm=" + getAccNm()
                + ", deliveryCharges=" + deliveryCharges + ", charges=" + getCharges() + "]";
    }
}
