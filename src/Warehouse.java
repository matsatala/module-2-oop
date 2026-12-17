import java.util.Arrays;

public class Warehouse {
    private final String[] products;
    private int count;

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
        for (String product : products) {
            if (name.equals(product)) {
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

    public boolean removeProduct(String name){
        for(int i = 0; i < count; i++){
            if(name.equals(products[i])){
                products[i] = products[count-1];
                products[count-1] = null;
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
        for (String product : products) {
            if (product == null) {
                continue;
            }
            System.out.println(product);
        }
        System.out.println();
    }
}
