<h1 align="center">TACO-BELLA LUGOSI'S</h1>

<p align="center">
  <em>Serving the living and the undead since twilight.</em>
</p>

<p align="center">
  <img src="assets/dracula.gif" alt="Dracula" width="450">
</p>

A little taqueria where the tacos are to die for, the elixirs are perfectly ordinary soft drinks, and the receipts are proof that capitalism survives death.

Taco Bella-Lugosi's is a Java console-based point-of-sale (POS) application that allows customers to customize entrées, add drinks and sides, review their orders, and generate detailed, timestamped receipts.

## ♱ A tour of the crypt

![Taco Bella-Lugosi's home screen, Feeding Menu and checkout](assets/taco-ui.png)

## ♱ A bite of functionality

- Customize a Single Tacomb, 3 Blood Platelet or Burried-to with your choice of ingredients.
- Add extra meat or cheese, with pricing based on the entrée selected.
- Add Elixirs and Crypts and Salsa with or without an entrée.
- Review the order, selected toppings, extra portions and total before checkout.
- Validate menu input, prevent empty checkouts and allow orders to be cancelled.
- Save confirmed orders as timestamped receipts in `receipts/` (`yyyyMMdd-HHmmss.txt`).

## ♱ How to summon the application

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA and configure the project's JDK.
3. Make sure a `receipts` folder exists in the project root.
4. Run `Main.java` from the `ordering` package.
5. Select `1) Invoke an Order` to begin or `0) Banish & Exit` to close the application.

## ♱ The bare bones

```text
com.pluralsight/
├── enums/      Fixed menu choices
├── ordering/   Items, orders, pricing and receipts
├── toppings/   Regular and premium toppings
└── ui/         Menus and user input
```

### UML class diagram

![Taco Bella-Lugosi's final UML class diagram](assets/uml.png)

[View the full UML (PDF)](assets/uml.pdf)

## ♱ A piece of code worth resurrecting

One of my favorite pieces of code is the way I used inheritance and method overriding to display extra portions without duplicating the logic in both `Meat` and `Cheese`.

`Toppings.java` returns the topping's name:

```java
public String getDetails() {
    return this.getName();
}
```

`PremiumToppings.java` overrides the method to indicate when an extra portion was selected:

```java
@Override
public String getDetails() {
    if (this.isExtra()) {
        return this.getName() + " (Extra)";
    }
    return this.getName();
}
```

Both `Meat` and `Cheese` inherit the overridden method. Inside `Taco.java`, the same loop retrieves the appropriate description for every topping:

```java
for (Toppings topping : this.toppings) {
    details += "  " + topping.getDetails() + "\n";
}
```

This demonstrates **polymorphism**: the same method call can produce different behavior depending on the actual type of topping, without the loop needing to distinguish between regular and premium toppings.

## ♱ What I learned from the ordeal

One of my biggest challenges was connecting the individual classes to the user interface without repeating the same logic throughout the application. I became more comfortable with class relationships, inheritance, abstraction, interfaces and deciding when to use different loops.

I also learned the value of returning information instead of immediately printing it. My `getSummary()` method supplies both the checkout display and the saved receipt.

---

<p align="center">
  <em>Fangs for stopping by. Rest in queso. ♱</em>
</p>
