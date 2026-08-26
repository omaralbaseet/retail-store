import java.util.Scanner;

public class RetailStore {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        Employee[] employees = new Employee[3];
        for(int i = 0; i < employees.length; i++){
            System.out.print("Enter employee name: ");
            String eName = s.nextLine();
            System.out.print("Enter employee position: ");
            String ePosition = s.nextLine();
            employees[i] = new Employee(eName, ePosition);
        }

        Product[] product = new Product[3];
        for(int i = 0; i < product.length; i++){
            System.out.print("Enter product name: ");
            String pName = s.nextLine();
            System.out.print("Enter product price: ");
            double pPrice = s.nextDouble();
            System.out.print("Enter product quantity: ");
            int pQuantity = s.nextInt();
            s.nextLine();
            product[i] = new Product(pName, pPrice, pQuantity);
        }

        Customer[] customers = new Customer[3];
        for(int i = 0; i < customers.length; i++){
            System.out.print("Enter customer name: ");
            String cName = s.nextLine();
            System.out.print("Enter customer phone: ");
            String cPhone = s.nextLine();
            customers[i] = new Customer(cName, cPhone);
        }

        Customer guest = new Customer();

        Supplier[] suppliers = new Supplier[2];
        for(int i = 0; i < suppliers.length; i++){
            System.out.print("Enter supplier name: ");
            String sName = s.nextLine();
            System.out.print("Enter supplier phone: ");
            String sPhone = s.nextLine();
            suppliers[i] = new Supplier(sName, sPhone);
        }

        Store store = new Store("Levant Wardrobe", employees, product);
        System.out.println("----------------------------------------------");
        System.out.println("======== STORE INFO ========");
        store.displayStore();

        System.out.println("\n-------- Customers -------- ");
        for(Customer c : customers){
            c.displayCustomer();
        }

        guest.displayCustomer();

        System.out.println("\n-------- Suppliers -------- ");
        for(Supplier sup : suppliers){
            sup.displaySupplier();
        }

        Product[] orderProducts = { product[0], product[2] };
        Order order1 = new Order(orderProducts, customers[0], employees[0]);

        System.out.println("==============================");
        System.out.println("\n======== ORDER SUMMARY ========");
        order1.displayOrder();
        System.out.println("===================================================================");

        System.out.println("\nAfter updating product name:");
        product[0].setName("Jacket");
        System.out.println("Updated product name: " + product[0].getName());
        System.out.println("Employee position: " + employees[1].getPosition());

        s.close();
    }
}

class Store{
    private String name;
    Address address;
    Employee[] employees;
    Product[] products;
    
    public Store(String name, Employee[] employees, Product[] products){
        this.name = name;
        this.address = new Address("Petra St", "Amman");
        this.employees = employees;
        this.products = products;
    }

    public String getName() {
        return name;
    }

    public void displayStore(){
        System.out.print("Store Name: " + name);
        System.out.println();
        address.displayAddress();

        System.out.println("\n-------- Employees --------");
        for(Employee e : employees){
            e.displayEmployee();
        }

        System.out.println("\n-------- Products --------");
        for(Product p : products){
            p.displayProduct();
        }
    }
}

class Address{
    private String street;
    private String city;

    public Address(String street, String city){
        this.street = street;
        this.city = city;
    }

    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }

    public void displayAddress(){
        System.out.print("Address: " + street + " - " + city);
            System.out.println();
        }
}

class Product{
    private String name;
    private double price;
    private int quantity;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void displayProduct(){
        System.out.print(name + " | Price: " + price);
        System.out.println(" | Stock: " + quantity);
    }

    public double calculateTotalPrice(){
        return price * quantity;
    }
}

class Customer{
    private String name;
    private String phone;

    public Customer() {
        this("Unknown", "000-000-0000");
    }

    public Customer(String name, String phone){
        this.name = name;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void displayCustomer(){
        System.out.print(name);
        System.out.println(" | Phone: " + phone);
    }
}

class Employee{
    private String name;
    private String position;

    public Employee(String name, String position){
        this.name = name;
        this.position = position;
    }

    public String getName() {
        return name;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void displayEmployee(){
        System.out.print(name);
        System.out.println(" | Position: " + position);
    }
}

class Supplier{
    private String name;
    private String phone;

    public Supplier(String name, String phone){
        this.name = name;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void displaySupplier(){
        System.out.print(name);
        System.out.println(" | Phone: " + phone);
    }
}

class Order{
    Product[] product;
    Customer customer;
    Employee employee;
    private int orderId;

    public Order(Product[] product, Customer customer, Employee employee){
        this.product = product;
        this.customer = customer;
        this.employee = employee;
        this.orderId = (int)(Math.random() * 1000) + 1;
    }

    public Product[] getProduct() {
        return product;
    }

    public void setProduct(Product[] product) {
        this.product = product;
    }

    public void displayOrder(){
        System.out.println("Order: " + orderId);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Handled by: " + employee.getName() + "(" + employee.getPosition() + ")");
        System.out.println("\nProducts in this order:");

        double totalPrice = 0;

        for (Product p : product){
            System.out.println(p.getName() + " | Price: " + p.getPrice());
            totalPrice += p.getPrice();
        }

        System.out.println("Total Price: " + totalPrice);
    }
}