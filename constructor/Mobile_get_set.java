package constructor;

class Mobile {
    private String brand;
    private String model;
    private double price;

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getModel() {
        return model;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }
}

public class Mobile_get_set {
    public static void main(String[] args) {
        Mobile m = new Mobile();
        m.setBrand("realme");
        m.setModel("narzo 5g");
        m.setPrice(15000.00);

        System.out.println(m.getBrand());
        System.out.println(m.getModel());
        System.out.println(m.getPrice());
    }
}
