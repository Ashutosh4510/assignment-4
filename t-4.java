class Item {
    int itemCode;
    String itemName;
    double price;

    Item(int itemCode, String itemName, double price) {
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.price = price;
    }

    double calculateTotalCost(int quantity) {
        return price * quantity;
    }

    void displayDetails(int quantity) {
        System.out.println("Item Code   : " + itemCode);
        System.out.println("Item Name   : " + itemName);
        System.out.println("Price       : " + price);
        System.out.println("Quantity    : " + quantity);
        System.out.println("Total Cost  : " + calculateTotalCost(quantity));
    }
}

public class Main {
    public static void main(String[] args) {
        Item item1 = new Item(201, "Book", 250);
        item1.displayDetails(3);

        System.out.println();

        Item item2 = new Item(202, "Pen", 20);
        item2.displayDetails(10);
    }
}
