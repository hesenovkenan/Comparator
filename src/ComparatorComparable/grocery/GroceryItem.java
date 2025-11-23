package ComparatorComparable.grocery;

public class GroceryItem implements  Comparable<GroceryItem> {
 private String name;

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    private double price;

    public GroceryItem(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return "GroceryItem{" +
                "name='" + name + '\'' +
                ", price=" + price +
                '}';
    }


    @Override
    public int compareTo(GroceryItem o) {
        return Double.compare(this.price, o.price);
    }
}
