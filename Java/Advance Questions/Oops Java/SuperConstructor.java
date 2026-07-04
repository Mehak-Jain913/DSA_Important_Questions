class Product {
    int id;
    double price;

    Product(int id, double price) {
        this.id = id;
        this.price = price;
    }

    public void showData() {
        System.out.println("id: " + id + " price: " + price);
    }
}

class ElectronicItem extends Product {
    int warrantyPeriod;

    ElectronicItem(int warrantyPeriod) {
        super(10, 23.2);
        this.showData();
        this.warrantyPeriod = warrantyPeriod;
    }

    public void getData() {
        System.out.println("warrantyPeriod: " + warrantyPeriod);
    }
}

public class SuperConstructor {
    public static void main(String[] args) {
        ElectronicItem e = new ElectronicItem(7);
        e.getData();
    }
}