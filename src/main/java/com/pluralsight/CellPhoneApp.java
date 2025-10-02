package com.pluralsight;

import java.util.Scanner;

public class CellPhoneApp {
    public static void main(String[] args) {
//        ********THE CODE IN THIS CASE IS HARD SET - IT CAN ALSO BE USED WITH SCANNER********
        Scanner scanner = new Scanner(System.in);
        CellPhone cell1 = new CellPhone();
//        System.out.println("What is the serial number?");
        cell1.setSerialNumber(546547684);
//        cell.setSerialNumber(Long.parseLong(scanner.nextLine()));
//        System.out.println("What model is the phone?");
        cell1.setModel("iPhone");
//        cell.setModel(scanner.nextLine());
//        System.out.println("Who is the carrier?");
        cell1.setCarrier("T-Mobile");
//        cell.setCarrier(scanner.nextLine());
//        System.out.println("What is the phone number?");
        cell1.setPhoneNumber("206-488-4586");
//        cell.setPhoneNumber(scanner.nextLine());
//        System.out.println("Who is the owner of the phone?");
        cell1.setOwner("Richie Yin");
//        cell.setOwner(scanner.nextLine());

        CellPhone cell2 = new CellPhone();
//        System.out.println("What is the serial number?");
        cell2.setSerialNumber(766867688);
//        cell.setSerialNumber(Long.parseLong(scanner.nextLine()));
//        System.out.println("What model is the phone?");
        cell2.setModel("Samsung");
//        cell.setModel(scanner.nextLine());
//        System.out.println("Who is the carrier?");
        cell2.setCarrier("Verizon");
//        cell.setCarrier(scanner.nextLine());
//        System.out.println("What is the phone number?");
        cell2.setPhoneNumber("425-876-5668");
//        cell.setPhoneNumber(scanner.nextLine());
//        System.out.println("Who is the owner of the phone?");
        cell2.setOwner("Rich Lean");
//        cell.setOwner(scanner.nextLine());

//        overload assignment
        CellPhone cell3 = new CellPhone();
        cell3.setSerialNumber(645345454);
        cell3.setModel("HTC");
        cell3.setCarrier("Mint");
        cell3.setPhoneNumber("725-486-4678");
        cell3.setOwner("Yith Rich");

        display(cell3);
        System.out.printf("\n");

        System.out.printf("\n");
        display(cell1);
        System.out.printf("\n");
        System.out.printf("\n");
        display(cell2);
        System.out.printf("\n");
        System.out.printf("\n");

        cell1.dial(cell2.getPhoneNumber());
        System.out.printf("\n");
        cell2.dial(cell1.getPhoneNumber());


    }
    public static void display(CellPhone cellPhone) {
        System.out.printf("serial number: %s \nmodel: %s \ncarrier: %s \nphone number: %s \nowner: %s", cellPhone.getSerialNumber(), cellPhone.getModel(), cellPhone.getCarrier(), cellPhone.getPhoneNumber(), cellPhone.getOwner());
    }


}
