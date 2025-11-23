package ComparatorComparable.grocery;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<GroceryItem> items = new ArrayList<>(Arrays.asList(
                new GroceryItem("aple",9.99),
                new GroceryItem("mango",12.99),
                new GroceryItem("banana",4.99)

        ));
       Collections.sort(items);
        System.out.println(items);
    }
}
