import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Product[] productsArray = new Product[10];

        int count = 0;
        int choice;
        do {
            System.out.println("\n--- Campus Cafe Inventory ---");
            System.out.println("1. Add product");
            System.out.println("2. Display all products");
            System.out.println("3. Total stock value");
            System.out.println("4. Average price");
            System.out.println("5. Restock a product");
            System.out.println("6. Duplicate a product");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine();
            if (choice < 0 || choice > 6) {
                System.out.println("Invalid choice, try again.");
            }
            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Quantity: ");
                    int quantity = sc.nextInt();
                    sc.nextLine();
                    if (count != 10) {
                        if (Product.validValue(quantity) && Product.validValue(price)) {
                            Product prod = new Product(name, price, quantity);
                            productsArray[count] = prod;
                            count++;
                        } else {
                            System.out.println("Please enter valid values for price and quiantity.");
                        }
                    } else {
                        System.out.println("The Products Array is full!!");
                    }
                    break;
                case 2:
                    if (count == 0) {
                        System.out.println("There are no product in the system");
                    } else {
                        for (int i = 0; i < count; i++) {
                            int row = i;
                            System.out.print((row + 1) + ". ");
                            productsArray[i].display();
                        }
                    }
                    break;
                case 3:
                    if (count == 0) {
                        System.out.println("There are no product in the system");
                    } else {
                        double total = 0;
                        for (int i = 0; i < count; i++) {
                            total += productsArray[i].stockValue();
                        }
                        System.out.println("The total stock value is Rs." + total);
                    }
                    break;
                case 4:
                    if (count == 0) {
                        System.out.println("There are no product in the system");
                    } else {
                        double total = 0;
                        for (int i = 0; i < count; i++) {
                            total += productsArray[i].stockValue();
                        }
                        total = total / count;
                        System.out.println("The average price is Rs." + (int) total);
                    }
                    break;
                case 5:
                    System.out.print("Product number: ");
                    int num = sc.nextInt();
                    System.out.print("Quantity to add: ");
                    int extra = sc.nextInt();
                    sc.nextLine();
                    if ((num >= 1 && num <= count) && extra > 0) {
                        Product current = productsArray[num - 1];
                        current.qty += extra;
                    } else {
                        System.out.println("Please enter valid product number and extra quantity");
                    }
                    break;
                case 6:
                    System.out.print("Product number: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    if (count != 10) {
                        if (n >= 1 && n <= count) {
                            Product prod = new Product(productsArray[n - 1]);
                            productsArray[count] = prod;
                            count++;
                        } else {
                            System.out.println("Please enter a valid product number.");
                        }
                    } else {
                        System.out.println("The Products Array is full!!");
                    }
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
            }
            System.out.println("Products created in total: " + Product.productCount);
        } while (choice != 0);
        sc.close();
    }
}
