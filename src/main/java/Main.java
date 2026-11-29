public class Main {
    public static void main(String[] args) {

        DrinkChoice firstDrink = new DrinkChoice("Coke ", (DrinkSize.SMALL));
        System.out.print(firstDrink.getName());
        System.out.printf("%.2f", firstDrink.getPrice());
        System.out.println();

        DrinkChoice secondDrink = new DrinkChoice("Dr.Pepper ", (DrinkSize.MEDIUM));
        System.out.print(secondDrink.getName());
        System.out.printf("%.2f", secondDrink.getPrice());
        System.out.println();

        DrinkChoice thirdDrink = new DrinkChoice("Pepsi ", (DrinkSize.LARGE));
        System.out.print(thirdDrink.getName());
        System.out.printf("%.2f", thirdDrink.getPrice());

    }
}
