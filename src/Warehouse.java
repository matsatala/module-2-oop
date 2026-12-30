import java.util.Arrays;

public class Warehouse {
    private static final int DEFAULT_CAPACITY = 10;
    private final String[] products;
    private int count;

    public Warehouse() {
        this(DEFAULT_CAPACITY);
    }

    public Warehouse(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("The capacity cannot be equals or below zero");
        }
        products = new String[capacity];
    }

    private boolean contains(String name) {
        if (name == null) {
            return false;
        }
        for (int i = 0; i < count; i++) {
            if (name.equals(products[i])) {
                return true;
            }
        }
        return false;
    }

    public boolean addProduct(String name) {

        if (name == null || name.isBlank() || this.contains(name) || count == products.length) {
            return false;
        }

        products[count] = name;
        count++;
        return true;
    }

    public boolean removeProduct(String name) {
        if (name == null) {
            return false;
        }
        for (int i = 0; i < count; i++) {
            if (name.equals(products[i])) {
                products[i] = products[count - 1];
                products[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }

    public int getProductCount() {
        return count;
    }

    public String[] getProducts() {
        return Arrays.copyOf(products, count);
    }

    public void printProducts() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(products[i]);
            sb.append(" ");
        }
        System.out.println(sb.toString().trim());
    }
}
