package com.pluralsight;

public class VariableApp{
        public static void main(String[] args) {


                String favColor = "green";
                int yearClass = 2026;
                char middleIn = 'K';
                Boolean havePets = true;
                int daysInWeek = 7;
                double price = 4.99;

                System.out.println("My favorite color is: " + favColor);
                System.out.println("I started this class in: " + yearClass);
                System.out.println("My middle initial is: " + middleIn);
                System.out.println("Do I have pets? " + havePets);
                System.out.println("There is " + daysInWeek + " days in the week");
                System.out.println("The price of a sandwich is" + price);

                int applesBought = 6;
                double applePrice = 3.47;
                double appleFinalPrice = applePrice * applesBought;

                System.out.printf("You have bought %d apples for %.2f", applesBought,appleFinalPrice);





        }
}

