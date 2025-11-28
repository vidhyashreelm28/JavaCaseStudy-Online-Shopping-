/* 
	It is the parent superclass for all types of shopping accounts.
	Represents common features for all accounts (Prime or Normal).  
*/

package com.goshopping.framework;

public abstract class ShopAcc {

    private int accNo;         // Read-only
    private String accNm;      // Read-Write
    private float charges;     // Read-only

    public ShopAcc(int accNo, String accNm, float charges) {
        this.accNo = accNo;
        this.accNm = accNm;
        this.charges = charges;
    }

    public int getAccNo() {
        return accNo;
    }

    public String getAccNm() {
        return accNm;
    }

    public void setAccNm(String accNm) {
        this.accNm = accNm;
    }

    public float getCharges() {
        return charges;
    }

    protected void setCharges(float charges) {
        this.charges = charges;
    }

    public abstract void bookProduct(float amount);

    public void items(float amount) {
        System.out.println("Items selected worth: " + amount);
    }

    @Override
    public String toString() {
        return "ShopAcc [accNo=" + accNo + ", accNm=" + accNm + ", charges=" + charges + "]";
    }
}


