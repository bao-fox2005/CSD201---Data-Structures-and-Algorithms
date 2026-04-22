
public class Bike {

    private String code;   // khóa chính (unique)
    private String owner;
    private double price;
    private int weight;

    public Bike() {
    }

    public Bike(String code, String owner, double price, int weight) {
        this.code = code;
        this.owner = owner;
        this.price = price;
        this.weight = weight;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    @Override
    public String toString() {
        return String.format("Bike{code=%s, owner=%s, price=%.2f, weight=%d}",
                code, owner, price, weight);
    }
}
