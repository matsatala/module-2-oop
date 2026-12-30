import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        Warehouse warehouse = new Warehouse(5);

        String name = "milk";

        // adding item to warehouse
        warehouse.addProduct(name);
        // printing items of  table
        warehouse.printProducts();

        // attempt to add null and duplicate
        System.out.println(warehouse.addProduct(null));
        // adding duplicate
        System.out.println(warehouse.addProduct(new String("milk")));
        //  should remain unchanged
        System.out.println();
        warehouse.printProducts();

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
        System.out.println(warehouse.addProduct("bread"));
        warehouse.printProducts();

        // printing copy table to see the difference
        System.out.println(Arrays.toString(copy));

        copy[0] = "You're hacked";
        System.out.println("copy: " + copy[0] + ", original: " + warehouse.getProducts()[0]);

        System.out.println(warehouse.removeProduct("cheese"));
        warehouse.printProducts();

        System.out.println(warehouse.addProduct("cheese"));
        warehouse.printProducts();

        // default constructor test
        Warehouse test = new Warehouse();
        for (int i = 0; i < 11; i++) {
            System.out.print(test.addProduct(String.valueOf(i)) + " ");
        }
        System.out.println();
        // inheritance test
        Warehouse cold = new ColdWarehouse(5, 3);
        cold.addProduct("milk");

        // should change the temperature and print the new one
        ColdWarehouse setTest = new ColdWarehouse(5, 3);
        setTest.setTemperature(-3);
        System.out.println(setTest.getTemperature());

        // should be version from ColdWarehouse
        cold.printProducts();

//        should get exception
//        Warehouse error = new ColdWarehouse(5,15);
    }
}
