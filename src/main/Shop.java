package main;

import java.util.ArrayList;
import model.Product;
import model.Sale;
import java.util.Scanner;
import model.Cliente;
import model.Employee;

public class Shop {

    private double cash = 100.00;
    private ArrayList<Product> inventory = new ArrayList<>();
    private int numberProducts;
    private ArrayList<Sale> sales = new ArrayList<>();

    final static double TAX_RATE = 1.04;

    public Shop() {

    }

    public static void main(String[] args) {
        Shop shop = new Shop();

        shop.loadInventory();

        boolean bucleSesion = false;
        do {
            bucleSesion = shop.initSession();
        } while (!bucleSesion);

        Scanner scanner = new Scanner(System.in);
        int opcion = 0;
        boolean exit = false;

        do {
            System.out.println("\n");
            System.out.println("===========================");
            System.out.println("Menu principal miTienda.com");
            System.out.println("===========================");
            System.out.println("1) Contar caja");
            System.out.println("2) A\u00f1adir producto");
            System.out.println("3) A\u00f1adir stock");
            System.out.println("4) Marcar producto proxima caducidad");
            System.out.println("5) Ver inventario");
            System.out.println("6) Venta");
            System.out.println("7) Ver ventas");
            System.out.println("8) Eliminar producto");
            System.out.println("10) Salir programa");
            System.out.print("Seleccione una opcion: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    shop.showCash();
                    break;

                case 2:
                    shop.addProduct();
                    break;

                case 3:
                    shop.addStock();
                    break;

                case 4:
                    shop.setExpired();
                    break;

                case 5:
                    shop.showInventory();
                    break;

                case 6:
                    shop.sale();
                    break;

                case 7:
                    shop.showSales();
                    break;

                case 8:
                    shop.removeProduct();
                    break;
                case 10:
                    exit = true;
                    break;

            }
        } while (!exit);
    }

    /**
     * load initial inventory to shop
     */
    public void loadInventory() {
        addProduct(new Product("Manzana", 10.00, true, 10));
        addProduct(new Product("Pera", 20.00, true, 20));
        addProduct(new Product("Hamburguesa", 30.00, true, 30));
        addProduct(new Product("Fresa", 5.00, true, 20));
    }

    /**
     * show current total cash
     */
    private void showCash() {
        System.out.println("Dinero actual: ");
    }

    /**
     * add a new product to inventory getting data from console
     */
    public void addProduct() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nombre: ");
        String name = scanner.nextLine();
        System.out.print("Precio mayorista: ");
        double wholesalerPrice = scanner.nextDouble();
        System.out.print("Stock: ");
        int stock = scanner.nextInt();

        addProduct(new Product(name, wholesalerPrice, true, stock));
    }

    /**
     * add stock for a specific product
     */
    public void addStock() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Seleccione un nombre de producto: ");
        String name = scanner.next();
        Product product = findProduct(name);

        if (product != null) {
            // ask for stock
            System.out.print("Seleccione la cantidad a a\u00f1adir: ");
            int stock = scanner.nextInt();
            // update stock product
            product.setStock(stock);
            System.out.println("El stock del producto " + name + " ha sido actualizado a " + product.getStock());

        } else {
            System.out.println("No se ha encontrado el producto con nombre " + name);
        }
    }

    /**
     * set a product as expired
     */
    private void setExpired() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Seleccione un nombre de producto: ");
        String name = scanner.next();

        Product product = findProduct(name);

        if (product != null) {
            System.out.println("El stock del producto " + name + " ha sido actualizado a " + product.getPublicPrice());

        }
    }

    /**
     * show all inventory
     */
    public void showInventory() {
        System.out.println("Contenido actual de la tienda:");
        for (Product product : inventory) {
            if (product != null) {
                System.out.println(product);
            }
        }
    }

    /**
     * make a sale of products to a client
     */
    public void sale() {
        // ask for client name
        Scanner sc = new Scanner(System.in);

        Cliente cliente = new Cliente(456, 50, "Juanjo José");
        ArrayList<Product> cart = new ArrayList<>();

        cliente.toString();

        // sale product until input name is not 0
        double totalAmount = 0.0;
        String name = "";
        while (!name.equals("0")) {
            System.out.println("Introduce el nombre del producto, escribir 0 para terminar:");
            name = sc.nextLine();

            if (name.equals("0")) {
                break;
            }
            Product product = findProduct(name);
            boolean productAvailable = false;

            if (product != null && product.isAvailable()) {
                productAvailable = true;
                totalAmount += product.getWholesalerPrice();
                product.setStock(product.getStock() - 1);
                cart.add(product);
                // if no more stock, set as not available to sale
                if (product.getStock() == 0) {
                    product.setAvailable(false);
                }
                System.out.println("Producto a\u00f1adido con Ã©xito");
            }

            if (!productAvailable) {
                System.out.println("Producto no encontrado o sin stock");
            }
        }

        // show cost total
        totalAmount = totalAmount * TAX_RATE;

        Boolean pay = cliente.pay(totalAmount);
        double dinersDeuda = cliente.getBalance() - totalAmount;

        if (!pay) {
            cliente.setBalance(dinersDeuda);
            System.out.println("Saldo insuficiente, dinero actual tras la compra: " + dinersDeuda);
        } else {
            double diners = cliente.getBalance() - totalAmount;

            cliente.setBalance(diners);
        }

        sales.add(new Sale(cliente, cart, totalAmount));
        cash += totalAmount;
        System.out.println("Venta realizada con exito, total: " + totalAmount + cart + "\n");
        System.out.println("Saldo disponible tras la compra: " + cliente.getBalance());
    }

    /**
     * show all sales
     */
    private void showSales() {
        System.out.println("Lista de ventas:");
        for (Sale sale : sales) {
            if (sale != null) {
                System.out.println(sale);
            }
        }
    }

    /**
     * add a product to inventory
     *
     * @param product
     */
    public void addProduct(Product product) {

        inventory.add(numberProducts, product);
        numberProducts++;

        System.out.println("El producto ha sido añadido con exito");
    }

    /**
     * check if inventory is full or not
     *
     * @return true if inventory is full
     */
    /**
     * find product by name
     *
     * @param name
     * @return product found by name
     */
    public Product findProduct(String name) {
        for (int i = 0; i < inventory.size(); i++) {
            if (inventory.get(i) != null && inventory.get(i).getName().equals(name)) {
                return inventory.get(i);
            }
        }
        return null;
    }

    public void removeProduct() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Que producto deseas eliminar?:");
        String product = sc.nextLine();

        Product deleting = findProduct(product);

        if (deleting != null) {
            inventory.remove(deleting);
            System.out.println("Producto eliminado correctamente.");
        } else {
            System.out.println("El producto no existe, intentelo otra vez.");
        }
    }

    public boolean initSession() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Buenos dias, introduzcamos los datos del empleado!");
        System.out.println("");
        System.out.println("Introduce el id del empleado:");
        int idEmployee = sc.nextInt();
        sc.nextLine();
        System.out.println("Introduce la contraseña del empleado:");
        String contraseña = sc.nextLine();

        Employee empleado = new Employee(idEmployee, contraseña, "Mauricio");

        Boolean access = empleado.login(idEmployee, contraseña);

        if (access) {
            System.out.println("Bienvenido Mauricio!");
            return true;
        } else {
            System.out.println("Credenciales incorrectas");
            return false;
        }
    }
}
