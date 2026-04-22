
public class Bike {

    private String code;   // khóa chính (duy nhất)
    private String owner;
    private double price;
    private int weight;

    // Constructor rỗng
    public Bike() {
    }

    // Constructor đầy đủ
    public Bike(String code, String owner, double price, int weight) {
        this.code = code;
        this.owner = owner;
        this.price = price;
        this.weight = weight;
    }

    // Getter/Setter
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

    // toString gọn gàng để in ra danh sách
    @Override
    public String toString() {
        return String.format("Bike{code=%s, owner=%s, price=%.2f, weight=%d}",
                code, owner, price, weight);
    }

    // equals/hashCode theo khóa 'code'
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;      // cùng tham chiếu
        }
        if (obj == null) {
            return false;     // null thì khác
        }
        if (getClass() != obj.getClass()) {
            return false; // khác lớp
        }
        Bike other = (Bike) obj;
        if (code == null) {
            return other.code == null;
        }
        return code.equals(other.code);
    }

    @Override
    public int hashCode() {
        return code == null ? 0 : code.hashCode();
    }
}
