/* 
	To implement the Factory Method Pattern.
	This factory creates different account objects (Prime or Normal).
	Acts as a template for real factories.
*/

package com.goshopping.framework;

public abstract class ShopFactory {

    public abstract PrimeAcc getNewPrimeAcc(
            int accNo, String accNm, float charges, boolean isPrime);

    public abstract NormalAcc getNewNormalAcc(
            int accNo, String accNm, float charges, float deliveryCharges);
}
