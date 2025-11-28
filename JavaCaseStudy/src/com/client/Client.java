/*
	It is the main driver class.
	Used to test the entire application.
	Demonstrates how the factory creates accounts and how bookings work.
 */

package com.client;

import com.goshopping.application.GSShopFactory;
import com.goshopping.framework.NormalAcc;
import com.goshopping.framework.PrimeAcc;
import com.goshopping.framework.ShopFactory;

public class Client {

    public static void main(String[] args) {

        ShopFactory factory = new GSShopFactory();

        PrimeAcc p = factory.getNewPrimeAcc(101, "Vidya", 0, true);
        NormalAcc n = factory.getNewNormalAcc(102, "Preetham", 0, 50);

        System.out.println("\n=== PRIME ACCOUNT BOOKING ===");
        p.bookProduct(500);

        System.out.println("\n=== NORMAL ACCOUNT BOOKING ===");
        n.bookProduct(500);

        System.out.println("\n=== ACCOUNT DETAILS ===");
        System.out.println(p);
        System.out.println(n);
    }
}
