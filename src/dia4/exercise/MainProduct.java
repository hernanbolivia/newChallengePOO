package dia4.exercise;

import java.sql.SQLOutput;

public class MainProduct {
    public static void main(String[] args) {

        Product product1 = new Product();
        Product product2 = new Product("Milk");
        Product product3 = new Product("Rice",12);
        Product product4 = new Product("Oil",123,"Oil");
        Product product5 = new Product("Table",321,"Furniture",45.90);

        //Print details
        product1.printDetails();
        product2.printDetails();
        product3.printDetails();
        product4.printDetails();
        product5.printDetails();

        //Print with tax, product 5
        System.out.println("\n****Apply tax****");
        System.out.printf("%-20s: %.2f%n","Actually Price",product5.getPrice());
        System.out.printf("%-20s: %.2f%n","Price with Tax",product5.calculatePriceWithTax(18));

        //Print with discount, product 5
        System.out.println("\n****Apply Discount****");
        System.out.printf("%-20s: %.2f%n","Actually Price",product5.getPrice());
        System.out.printf("%-20s: %.2f%n", "Price with discount",product5.applyDiscount(25));

    }



}
