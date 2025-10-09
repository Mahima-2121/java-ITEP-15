class Product {
    private int id, quantity, price;
    private String name;

    public void setName(String name) {
        this.name = name;
    }

    public void setIdQuantity(int id, int quantity) {
        this.id = id;
        this.quantity = quantity;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int totalPrice() {
        return quantity * price;
    }

    public String getName() {
        return name;
    }
}

class Test {
    public static void main(String args[]) {
        Product obj = new Product();

        obj.setName("Mahima");
        obj.setIdQuantity(2001, 4);
        obj.setPrice(500);

        System.out.println("Name: " + obj.getName());

        int total = obj.totalPrice();
        System.out.println("Total Price: " + total);
    }
}

