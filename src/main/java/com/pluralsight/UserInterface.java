package com.pluralsight;

import java.util.Scanner;

public class UserInterface {
    private static Scanner scanner = new Scanner(System.in);
    private Order order;

    public void homeScreen() {
        boolean running = true;
        while (running) {
            System.out.println("===== DELI-cious =====");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    order = new Order();
                    orderScreen();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void orderScreen() {
        boolean running = true;
        while (running) {
            System.out.println("===== Order Menu =====");
            displayOrderItems();
            System.out.println("1) Add Sandwich");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    addSandwich();
                    break;
                case 2:
                    addDrink();
                    break;
                case 3:
                    addChips();
                    break;
                case 4:
                    if(checkOut()){
                        running = false;
                    }
                    break;
                case 0:
                    order.clearOrder();
                    running = false;
                    break;
            }

        }

    }
    private void addDrink(){
        boolean running = true;
        int size = 0;
        while (running) {
            System.out.println("===== Add Drink =====");
            System.out.println("1) Small");
            System.out.println("2) Medium");
            System.out.println("3) Large");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    size = 12;
                    running = false;
                    break;
                case 2:
                    size = 16;
                    running = false;
                    break;
                case 3:
                    size = 22;
                    running = false;
                    break;
            }
        }
        System.out.println("Enter Drink Name/Flavor: ");
        String drinkName = scanner.nextLine();

        Drink drink = new Drink("Drink", size, drinkName);
        order.addItem(drink);
        System.out.println("Drink successfully added to order!");
    }
    private void addChips(){
        boolean running = true;
            System.out.println("===== Add Chip =====");
            System.out.println("All Chips $1.50");
            System.out.println("Enter chip type");
            String chipType = scanner.nextLine();

        Chip chip = new Chip("Chip", chipType);
        order.addItem(chip);
    }
    private int selectSize(){
        while (true) {
            System.out.println("===== Select Size =====");
            System.out.println("1. 4 inch- $5.50");
            System.out.println("2. 8 inch- $7.00");
            System.out.println("3. 12 inch- $8.50");
            System.out.print("Select your size: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    return 4;
                case 2:
                    return 8;
                case 3:
                    return 12;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    private String selectBread(){
        while (true) {
            System.out.println("===== Select Bread =====");
            System.out.println("1. White");
            System.out.println("2. Wheat");
            System.out.println("3. Rye");
            System.out.println("4. Wrap");
            System.out.print("Select your bread: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    return "White";
                case 2:
                    return "Wheat";
                case 3:
                    return "Rye";
                case 4:
                    return "Wrap";
                    default:
                        System.out.println("Invalid choice.");
            }
        }
    }
    private boolean selectToasted(){
        while (true) {
            System.out.println("===== Select Toasted =====");
            System.out.println("1. Yes");
            System.out.println("2. No");
            System.out.print("Select your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    return true;
                case 2:
                    return false;
                    default:
                        System.out.println("Invalid choice.");
            }
        }
    }
    private void addToppings(Sandwich sandwich) {
        while (true) {
            System.out.println("===== Customize Sandwich =====");
            System.out.println("1. Add Meat");
            System.out.println("2. Add Cheese");
            System.out.println("3. Add Regular Toppings");
            System.out.println("4. Add Sauces");
            System.out.println("5. Add Sides");
            System.out.println("0. Finish Customization");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addMeat(sandwich);
                    break;
                case 2:
                    addCheese(sandwich);
                    break;
                case 3:
                    addRegularToppings(sandwich);
                    break;
                case 4:
                    addSauces(sandwich);
                    break;
                case 5:
                    addSides(sandwich);
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    private void addMeat(Sandwich sandwich) {
        String[] meats = {
                "Steak", "Ham", "Salami",
                "Roast Beef", "Chicken", "Bacon"
        };

        addPremiumTopping(sandwich, "Meat", meats);
    }
    private void addCheese(Sandwich sandwich) {
        String[] cheeses = {
                "American", "Provolone", "Cheddar", "Swiss"
        };
        addPremiumTopping(sandwich, "Cheese", cheeses);
    }
    private void addPremiumTopping(Sandwich sandwich, String type, String[] options) {
        String toppingName;

        while (true) {
            System.out.println("===== Select " + type + " =====");

            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ". " + options[i]);
            }

            System.out.println("0. Back");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 0) {
                return;
            }

            if (choice >= 1 && choice <= options.length) {
                toppingName = options[choice - 1];
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }

        sandwich.addTopping(
                new Topping(toppingName, "Premium", type, false));

        System.out.print("Would you like extra " + toppingName + "? (Y/N): ");
        String extra = scanner.nextLine();

        if (extra.equalsIgnoreCase("Y")) {
            sandwich.addTopping(
                    new Topping(toppingName, "Premium", type, true));
        }

        System.out.println(toppingName + " successfully added!");
    }
    private void addFreeTopping(Sandwich sandwich, String type, String[] options) {
        String toppingName;

        while (true) {
            System.out.println("===== Select " + type + " =====");

            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ". " + options[i]);
            }

            System.out.println("0. Back");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 0) {
                return;
            }

            if (choice >= 1 && choice <= options.length) {
                toppingName = options[choice - 1];
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }

        sandwich.addTopping(
                new Topping(toppingName, "Regular", type, false));
        System.out.print("Would you like extra " + toppingName + "? (Y/N): ");
        String extra = scanner.nextLine();

        if (extra.equalsIgnoreCase("Y")) {
            sandwich.addTopping(
                    new Topping(toppingName, "Regular", type, true));
        }

        System.out.println(toppingName + " successfully added!");
    }
    private void addRegularToppings(Sandwich sandwich) {
        String[] toppings = {
                "Lettuce", "Peppers", "Onions",
                "Tomatoes", "Jalapenos", "Cucumbers",
                "Pickles", "Guacamole", "Mushrooms"
        };

        addFreeTopping(sandwich, "Regular", toppings);
    }
    private void addSauces(Sandwich sandwich) {
        String[] sauces = {
                "Mayo", "Mustard", "Ketchup",
                "Italian", "Thousand Island", "Vinaigrette"
        };

        addFreeTopping(sandwich, "Sauce", sauces);
    }
    private void addSides(Sandwich sandwich) {
        String[] sides = {"Au Jus", "Sauce"};

        addFreeTopping(sandwich, "Side", sides);
    }
    private void addSandwich() {
        System.out.println("===== Add Sandwich =====");

        int size = selectSize();
        String bread = selectBread();
        boolean toasted = selectToasted();
        Sandwich sandwich = new Sandwich(bread,size,toasted);

        addToppings(sandwich);
        order.addItem(sandwich);

        System.out.println("Sandwich successfully added to order!");

    }
    private boolean checkOut(){
        if (order.isEmpty()){
            System.out.println("There is no order!");
            return false;
        }
        Receipt receipt = new Receipt(order);

        System.out.println("===== Checkout =====");
        System.out.println(receipt.generateReceipt());

        while (true) {
            System.out.println("1. Confirm Order");
            System.out.println("0. Cancel Order");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1:
                    ReceiptFileManager.saveReceipt(receipt);
                    System.out.println("Order Confirmed!");
                    return true;
                case 0:
                    order.clearOrder();
                    System.out.println("Order Cancelled!");
                    return true;

                    default:
                        System.out.println("Invalid choice.");

            }
        }
    }
    private void displayOrderItems(){
        if  (order.isEmpty()){
            System.out.println("No items in Order!");
        }else{
            System.out.println("===== Current Order =====");

            for (MenuItem item : order.getItems()){
                System.out.println(item.getName() + " - $" + item.getPrice());
                System.out.println(item);

            }
            System.out.println("Total: $" + order.getTotalPrice());
            System.out.println(" ");
        }
    }

}
