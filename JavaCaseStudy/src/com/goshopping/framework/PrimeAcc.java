/*
	To define the behavior of Prime accounts.
	Prime users get 0 delivery charges.
*/

package com.goshopping.framework;

public abstract class PrimeAcc extends ShopAcc {

    private boolean isPrime;
    private static final float deliveryCharges = 0.0f;

    public PrimeAcc(int accNo, String accNm, float charges, boolean isPrime) {
        super(accNo, accNm, charges);
        this.isPrime = isPrime;
    }

    public boolean isPrime() {
        return isPrime;
    }

    public static float getDeliveryCharges() {
        return deliveryCharges;
    }

    @Override
    public void bookProduct(float amount) {
        setCharges(amount);
        System.out.println("Prime Account: Product booked with NO delivery charges. Amount: " + amount);
    }

    @Override
    public String toString() {
        return "PrimeAcc [accNo=" + getAccNo() + ", accNm=" + getAccNm()
                + ", isPrime=" + isPrime + ", charges=" + getCharges() + "]";
    }
}
