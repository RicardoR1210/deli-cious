# DELI-cious Sandwich Shop

## Project Overview

DELI-cious is a Java-based point-of-sale (POS) application
for a sandwich shop. The application allows customers to
create customized sandwiches, add drinks and chips to
their orders, and receive a receipt after checking out.

This project is my second capstone for the Year Up United
Software Development program. It demonstrates my
understanding of object-oriented programming, inheritance,
polymorphism, interfaces, and file handling in Java.

## Features

- Create new customer orders
- Customize sandwiches
  - Select sandwich size
  - Select bread type
  - Add meats and cheeses
  - Add regular toppings, sauces, and sides
  - Request extra toppings
  - Choose whether the sandwich is toasted
- Add drinks and chips
- Automatically calculate item prices and order totals
- Display current order details
- Confirm or cancel an order
- Prevent checkout with an empty order
- Generate and save receipts as text files
- Automatically create a receipts directory if needed

## Technologies Used

- Java 17
- IntelliJ IDEA
- Git
- GitHub
- Lucidchart

## Object-Oriented Programming

This project uses several object-oriented programming
concepts to organize the application.

### Encapsulation

Private variables and public methods are used to manage
access to object information.

### Inheritance

The Sandwich, Drink, and Chip classes inherit from the
abstract MenuItem class.

### Polymorphism

Different menu items are stored in a single list of
MenuItem objects. Each item has its own implementation
of the getPrice() and toString() methods.

### Interfaces

The PricedItem interface provides a common getPrice()
method. Both MenuItem and Order implement this interface,
allowing different objects to share the same pricing
contract.

### Abstraction

The abstract MenuItem class provides a common structure
for the different products available in the sandwich shop.

## Class Structure

| Class / Interface | Responsibility |
|---|---|
| DeliApp | Starts the application |
| UserInterface | Handles menus and user input |
| MenuItem | Abstract parent class for menu items |
| PricedItem | Interface for objects that have a price |
| Sandwich | Manages sandwich customization and pricing |
| Drink | Manages drink sizes, flavors, and pricing |
| Chip | Manages chip types and pricing |
| Topping | Stores topping information |
| Order | Manages order items and calculates the total |
| Receipt | Generates and formats receipt information |
| ReceiptFileManager | Saves receipts to text files |

## UML Class Diagram

The UML class diagram represents the structure of the
application and the relationships between its classes
and interface.

![UML Class Diagram](images/uml-diagram.png)

## Interesting Piece of Code

One of the most interesting methods I created was
`addPremiumTopping()`. This method handles both meat
and cheese selection

```java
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
```


## Receipt Storage

After an order is confirmed, a receipt is generated and
saved inside the `receipts` directory.

Each receipt uses the following filename format:

`yyyyMMdd-HHmmss.txt`

Each receipt contains:

- Order date and time
- Purchased items
- Sandwich customization details
- Individual item prices
- Total order price

## How to Run

### Requirements

- Java 17 or newer
- IntelliJ IDEA

### Instructions

1. Clone the repository:

   ```bash
   git clone https://github.com/RicardoR1210/deli-cious.git
   ```

2. Open the project in IntelliJ IDEA.
3. Navigate to `src/main/java/com/pluralsight`.
4. Open the `DeliApp` class.
5. Run the main method.
6. Follow the application menus to create an order.

## Challenges and Lessons Learned

Throughout this project, I learned how to organize a
larger Java application using multiple classes and
object-oriented programming principles.

One of the challenges I faced was calculating sandwich
prices based on different sizes, premium toppings,
and extra toppings. I solved this by separating the
pricing logic into smaller methods.

Another challenge was avoiding duplicate code when
creating the different topping selection menus.
I solved this by creating reusable methods that
accept different parameters.

I also gained more experience using interfaces,
inheritance, polymorphism, and file handling.

This project helped me understand the importance of
planning, testing, refactoring, and organizing code
before completing an application.

## Future Improvements

- Add customizable signature sandwiches
- Allow customers to remove items from their orders
- Improve user input validation

## Author

Ricardo Rios

Aspiring Software Developer | Year Up United

[GitHub](https://github.com/RicardoR1210)
