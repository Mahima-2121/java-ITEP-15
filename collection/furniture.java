import java.util.ArrayList;

class Category {
    String name;
    
    Category(String name) {
        this.name = name;
    }
    
    @Override
    public String toString() {
        return name;
    }
}

class Product {
    ArrayList<Category> furniture = new ArrayList<>();
    ArrayList<Category> cosmetic = new ArrayList<>();
    ArrayList<Category> electronics = new ArrayList<>();

    public void addFurniture() {
        furniture.add(new Category("chair"));
        furniture.add(new Category("table"));
        furniture.add(new Category("bed"));
    }

    public void addCosmetic() {
        cosmetic.add(new Category("vaseline"));
        cosmetic.add(new Category("lipstick"));
        cosmetic.add(new Category("eyeliner"));
    }

    public void addElectronics() {
        electronics.add(new Category("mobile"));
        electronics.add(new Category("laptop"));
        electronics.add(new Category("tv"));
    }

    public void display() {
        System.out.println("Furniture: " + furniture);
        System.out.println("Cosmetic: " + cosmetic);
        System.out.println("Electronics: " + electronics);
    }
}

class Test {
    public static void main(String args[]) {
        Product p1 = new Product();
        
        p1.addFurniture();
        p1.addCosmetic();
        p1.addElectronics();
        
        p1.display();
    }
}
