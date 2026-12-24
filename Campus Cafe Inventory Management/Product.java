public class Product {
    //Static variable
    protected static int productCount;

    //product attributes
    String name;
    double price;
    int qty;

    //Getters and Setters
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        if(validValue(price)){
        this.price = price;
        }else{
            System.out.println("Price of an article can not be less than zero");
        }
    }
    public int getQty() {
        return qty;
    }
    public void setQty(int qty) {
        if(validValue(qty)){
        this.qty = qty;
        }else{
            System.out.println("Quantity of an article must be grater than zero");
        }
    }

    // Constructors
    public Product(){
        name = "Unknown";
        price = 0;
        qty = 0;
        productCount++;
    }
    public Product(String name, double price, int qty) {
        this.name = name;
        this.price = price;
        this.qty = qty;
        productCount++;
    }
    public Product(Product p){
        this.name = p.name +" (copy)";
        this.price = p.price;
        this.qty = p.qty;
        productCount++;
    }

    // Functions
    public void display(){
        System.out.println(name+" | Rs "+price+"  | qty "+qty);
    }
    public static boolean validValue(double price){
        return !(price<=0);
    }
    public static boolean validValue(int qty){
        return !(qty<0);
    }
    double stockValue() {
        return price*qty;
    }
}
