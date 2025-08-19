package dia4.exercise;

public class Product {

    private String name;
    private int code;
    private String category;
    private double price;


    public Product(){}

    public Product(String name){
        this(name, 0, "Unknown",0.0);
    }

    public Product(String name, int code){
        this(name,code,"Unknown",0.0);
    }

    public Product(String name, int code, String category){
        this(name,code,category,0.0);

    }


    public Product(String name, int code, String category, double price) {
        this.name = name;
        this.code = code;
        this.category = category;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    //Method: Calculate price with Tax
    public double calculatePriceWithTax(double percentageTax){
        if(percentageTax > 0){
            return this.price += this.price * (percentageTax/100);
        }
        return this.price;
    }

    //Method Apply Discount
    public double applyDiscount(double percentageDiscount){
        if(percentageDiscount > 0){
            return this.price -= (percentageDiscount/100);
        }
        return this.price;
    }

    //Method: Print details
    public void printDetails(){
        System.out.printf("\n%-20s: %s%n","Name", this.name);
        System.out.printf("%-20s: %s%n","Code", this.code);
        System.out.printf("%-20s: %s%n","Category", this.category);
        System.out.printf("%-20s: %s%n","Price", this.price);
    }



}
