/**
* Write a description of sub class department here.
*
* @author (23056541 Lian Gurung)
* @version (a version number or a date)
*/
class Department extends Store {
    private String Product_name;
    private double Marked_price;
    private double Selling_price;
    private boolean isInSales;

    public Department(int Store_id, String Store_name, String Location, String Opening_hour, double Total_sales, double Total_discount, String Product_name, double Marked_price,boolean isInSales) {
        super(Store_id, Store_name, Location, Opening_hour);
        super.setTotalSales(Total_sales);
        super.setTotalDiscount(Total_discount);
        this.Product_name = Product_name;
        this.Marked_price = Marked_price;
        this.Selling_price = 0;
        this.isInSales=isInSales;
    }

    public String getProductName() {
        return this.Product_name;
    }

    public double getMarkedPrice() {
        return this.Marked_price;
    }

    public boolean getIsInSales() {
        return this.isInSales;
    }

    public double getSellingPrice() {
        return this.Selling_price;
    }

    public void setMarkedPrice(double Marked_price) {
        this.Marked_price = Marked_price;
    }

    public void calculateDiscountPrice(boolean isInSales, double Marked_price) {
        double Discount_percentage = 0;
        if (isInSales) {
            if (Marked_price >= 5000) {
                Discount_percentage = 0.2;
            } else if (Marked_price >= 3000) {
                Discount_percentage = 0.2;
            } else if (Marked_price >= 1000) {
                Discount_percentage = 0.05;
            }

            Selling_price = Marked_price - (Marked_price * Discount_percentage);
            setTotalDiscount(Marked_price * Discount_percentage);
            setTotalSales(Selling_price);
            this.isInSales = false;
        } else {
            System.out.println("This product is sold out");
            this.isInSales = false;
        }
    }

    public void displayDepartmentDetails() {
        super.displayStoreDetails();
        if (isInSales) {
            System.out.println("Product Name is " + Product_name);
            System.out.println("Marked Price is " + Marked_price);
        } else {
            System.out.println("Product Name is " + Product_name);
            System.out.println("Selling Price is " + Selling_price);
        }
    }
}
 
