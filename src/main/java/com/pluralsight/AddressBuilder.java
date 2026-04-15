package com.pluralsight;
import java.util.Scanner;
import java.lang.StringBuilder;


public class AddressBuilder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StringBuilder addressLine = new StringBuilder();
        System.out.println("Please provide the following information below:");

        System.out.print("\nFull Name: ");
        addressLine.append(scanner.nextLine() + "\n");

        addressLine.append("\nBilling Address:\n");

        System.out.print("\nBilling Street: ");
        addressLine.append(scanner.nextLine() + "\n");

        System.out.print("\nBilling City: ");
        addressLine.append(scanner.nextLine() + ", ");

        System.out.print("\nBilling State: ");
        addressLine.append(scanner.nextLine() + " ");

        System.out.print("\nBilling Zip: ");
        addressLine.append(scanner.nextLine() + "\n");

        addressLine.append("\nShipping Address:\n");

        System.out.print("\nShipping Street: ");
        addressLine.append(scanner.nextLine() + "\n");

        System.out.print("\nShipping City: ");
        addressLine.append(scanner.nextLine() + ", ");

        System.out.print("\nShipping State: ");
        addressLine.append(scanner.nextLine() + "");

        System.out.print("\nShipping Zip: ");
        addressLine.append(scanner.nextLine());

       String myAddressLine = addressLine.toString();
        System.out.println("\n "+ myAddressLine);
    }
}
