/*
 	To give GoShopping-specific Prime account behavior.
	Adds branding messages like "Enjoy exclusive Prime benefits!"
*/

package com.goshopping.application;

import com.goshopping.framework.PrimeAcc;

public class GSPrimeAcc extends PrimeAcc {

    public GSPrimeAcc(int accNo, String accNm, float charges, boolean isPrime) {
        super(accNo, accNm, charges, isPrime);
    }

    @Override
    public void bookProduct(float amount) {
        super.bookProduct(amount);
        System.out.println("GoShopping Prime: Enjoy exclusive Prime benefits!");
    }

    @Override
    public String toString() {
        return "GSPrimeAcc [accNo=" + getAccNo() + ", accNm=" + getAccNm()
                + ", charges=" + getCharges() + "]";
    }
}
