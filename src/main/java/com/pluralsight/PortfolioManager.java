package com.pluralsight;

import java.util.ArrayList;
import java.util.List;

public class PortfolioManager {

    //All Assets========================================
    static List<List<? extends Valuable>> assets = new ArrayList<>();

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

        //All Assets========================================


    }


    public static void jewlery() {
        //Jewelry Assets--------------------------
        Jewlery tiara1 = new Jewlery("Fringe Tiara", 200);
        Jewlery tiara2 = new Jewlery("Lover's Knot Tiara", 120);
        Jewlery tiara3 = new Jewlery("The Burmese Ruby Tiara", 250);
        Jewlery tiara4 = new Jewlery("The Greville Emerald Kokoshnik Tiara", 230);


        List<Jewlery> jewelries = new ArrayList<>();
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


        List<Gold> golds = new ArrayList<>();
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

        List<House> houses = new ArrayList<>();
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

        List<CreditCard> creditCards = new ArrayList<>();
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

        List<CheckingAccount> debitCards = new ArrayList<>();
        debitCards.add(debit1);
        debitCards.add(debit2);
        debitCards.add(debit3);
        debitCards.add(debit4);

        assets.add(debitCards);

    }

    public static void addAsset(){

    }
}
