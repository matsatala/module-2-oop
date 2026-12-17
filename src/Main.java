import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        Warehouse warehouse = new Warehouse(5);

        String name = "milk";

        // warehouse.adding item to warehouse
        warehouse.addProduct(name);
        // printing items of  table
        warehouse.printProducts();

        // attempt to warehouse.add null and duplicate
        System.out.println(warehouse.addProduct(null));
        // adding duplicate
        System.out.println(warehouse.addProduct(new String("milk")));
        //  should remain unchanged
        System.out.println();
        warehouse.printProducts();

        int count = warehouse.getProductCount() + 5;
        // the next method invocation should return accurate value "1"
        System.out.println(warehouse.getProductCount() + ", " + count);
        System.out.println();

        // adding items to fill the table
        warehouse.addProduct("cheese");
        warehouse.addProduct("ham");

        // creating copy
        String[] copy = warehouse.getProducts();

        // filling the table continuation
        warehouse.addProduct("flour");
        warehouse.addProduct("eggs");

        warehouse.printProducts();

        // adding excessive item
        warehouse.addProduct("bread");
        warehouse.printProducts();

        // printing copy table to see the difference
        System.out.println(Arrays.toString(copy));

        copy[0] = "No to ładnie";
        System.out.println("kopia: " + copy[0] + ", Orginał: " + warehouse.getProducts()[0]);

        warehouse.removeProduct("cheese");
        warehouse.printProducts();

        warehouse.addProduct("cheese");
        warehouse.printProducts();

    }
}
