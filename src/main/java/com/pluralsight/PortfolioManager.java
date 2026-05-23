package com.pluralsight;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PortfolioManager {

    static Scanner input = new Scanner(System.in);

    //All Assets========================================
    static List<List<? extends Valuable>> assets = new ArrayList<>();
    static List<Jewlery> jewelries = new ArrayList<>();
    static List<Gold> golds = new ArrayList<>();
    static List<House> houses = new ArrayList<>();
    static List<CreditCard> creditCards = new ArrayList<>();
    static List<CheckingAccount> debitCards = new ArrayList<>();

    static boolean runHome = false;


    public static void main(String[] args) {

        //Jewelry Assets--------------------------
        jewlery();

        //Gold Assets--------------------------
        gold();

        //House Assets--------------------------
        house();

        //Credit Card Assets--------------------------
        creditCard();

        //Debit Card Assets--------------------------
        checkingAccount();

        //IU========================================
        homeScreen();


    }


    public static void jewlery() {
        //Jewelry Assets--------------------------
        Jewlery tiara1 = new Jewlery("Fringe Tiara", 200);
        Jewlery tiara2 = new Jewlery("Lover's Knot Tiara", 120);
        Jewlery tiara3 = new Jewlery("The Burmese Ruby Tiara", 250);
        Jewlery tiara4 = new Jewlery("The Greville Emerald Kokoshnik Tiara", 230);

        jewelries.add(tiara1);
        jewelries.add(tiara2);
        jewelries.add(tiara3);
        jewelries.add(tiara4);

        assets.add(jewelries);
    }

    public static void gold() {
        //Gold Assets--------------------------
        Gold bangleSet1 = new Gold("Thin Bangles", 150);
        Gold bangleSet2 = new Gold("Thick Bangles", 210);
        Gold bangleSet3 = new Gold("Bicep Bangles", 175);
        Gold bangleSet4 = new Gold("Feet Bangles", 130);

        golds.add(bangleSet1);
        golds.add(bangleSet2);
        golds.add(bangleSet3);
        golds.add(bangleSet4);

        assets.add(golds);

    }

    public static void house() {
        //House Assets--------------------------
        House house1 = new House("Mr.Bobinsky's Pink Palace", 1855, 7000, 5, 4);
        House house2 = new House("Moana's Island", 1, 125_000_000, 60, 1);
        House house3 = new House("Mulan's estate", 429, 50_000, 6, 3);
        House house4 = new House("Elsa's Castle", 1840, 35_000, 15, 1);

        houses.add(house1);
        houses.add(house2);
        houses.add(house3);
        houses.add(house4);

        assets.add(houses);

    }

    public static void creditCard() {
        //Credit Card Assets--------------------------
        CreditCard card1 = new CreditCard("Chase", "123edc456x", 550_000);
        CreditCard card2 = new CreditCard("Wells Fargo", "123rfv456x", 150_000);
        CreditCard card3 = new CreditCard("Bank of America", "123tgb456x", 2_100_000);
        CreditCard card4 = new CreditCard("Credit Union", "123yhn456x", 5_000_000);

        creditCards.add(card1);
        creditCards.add(card2);
        creditCards.add(card3);
        creditCards.add(card4);

        assets.add(creditCards);
    }

    public static void checkingAccount() {
       //Debit Card Assets--------------------------
        CheckingAccount debit1 = new CheckingAccount("Chase", "123edc456x", 550_000);
        CheckingAccount debit2 = new CheckingAccount("Wells Fargo", "123rfv456x", 550_000);
        CheckingAccount debit3 = new CheckingAccount("Bank of America", "123tgb456x", 550_000);
        CheckingAccount debit4 = new CheckingAccount("Citibank", "123yhn456x", 550_000);

        debitCards.add(debit1);
        debitCards.add(debit2);
        debitCards.add(debit3);
        debitCards.add(debit4);

        assets.add(debitCards);

    }

    public static void homeScreen(){
        runHome = true;
        while(runHome) {
            System.out.println("""
                    1. Add Asset
                    2. View Assets""");
            int screenChoice = input.nextInt();
            switch (screenChoice) {
                case 1 -> {
                    System.out.println("""
                            What Type?\n
                            1. Jewelry
                            2. Gold
                            3. House
                            4. Deposit
                            """);
                    int addChoice = input.nextInt();
                    switch (addChoice) {
                        case 1 -> {
                            addJewlery();
                        }
                        case 2 -> {
                            addGold();
                        }
                        case 3 -> {
                            addHouse();
                        }
                        case 4 -> {
                            addDeposit();
                        }
                    }
                }
                case 2 -> {
                    System.out.println("""
                            What Type?\n
                              1. Jewelry
                              2. Gold
                              3. House
                              4. Credit Cards
                              5. Checking Accounts""");
                    int viewChoice = input.nextInt();
                    switch (viewChoice) {
                        case 1 -> {
                            System.out.println(jewelries);
                        }
                        case 2 -> {
                            System.out.println(golds);
                        }
                        case 3 -> {
                            System.out.println(houses);
                        }
                        case 4 -> {
                            System.out.println(creditCards);
                        }
                        case 5 -> {
                            System.out.println(debitCards);
                        }
                    }
                }

            }
            runHome = false;
        }

    }

    //Add Assets
    public static void addJewlery() {
        boolean addJewlery = true;
        boolean confirm = true;
        while (addJewlery) {
            Jewlery tiara5 = new Jewlery(tiara5.getName(), tiara5.getCarat());

            System.out.print("Enter Jewelry Name: ");
            String jewelryName = input.next();
            tiara5.setName(jewelryName);

            System.out.print("Enter Jewelry Carat: ");
            double jewelryCarat = input.nextDouble();
            tiara5.setCarat(jewelryCarat);

            while(confirm) {
                System.out.println("Confirm: " + tiara5);
                System.out.println("""
                        1. Yes
                        2. No""");
                int confirmChoice = input.nextInt();
                switch (confirmChoice) {
                    case 1 -> {jewelries.add(tiara5);

                    }
                    case 2 -> {}
                }
            }
        }

        runHome = true;

    }

    public static void addGold() {}

    public static void addHouse() {}

    public static void addCreditCard() {}

    public static void addDeposit() {}

}
