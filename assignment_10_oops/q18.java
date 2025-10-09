import java.util.Scanner;

class Product {
    int pid;
    double price;
    int quantity;

    // Parameterized constructor
    public Product(int pid, double price, int quantity) {
        this.pid = pid;
        this.price = price;
        this.quantity = quantity;
    }
}

class XYZ {
    // Method to calculate total amount spent
    static double totalAmount(Product arr[]) {
        double total = 0;
        for (Product p : arr) {
            total += p.price * p.quantity;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Product[] products = new Product[5];

        // Accept 5 product details
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter Product ID, Price, Quantity for product " + (i + 1) + ": ");
            int pid = sc.nextInt();
            double price = sc.nextDouble();
            int qty = sc.nextInt();
            products[i] = new Product(pid, price, qty);
        }

        // Find pid of product with highest price
        Product maxPriceProduct = products[0];
        for (int i = 1; i < products.length; i++) {
            if (products[i].price > maxPriceProduct.price) {
                maxPriceProduct = products[i];
            }
        }
        System.out.println("Product with highest price has PID: " + maxPriceProduct.pid);

        // Calculate total amount spent
        double totalSpent = totalAmount(products);
        System.out.println("Total amount spent on all products: " + totalSpent);
    }
}