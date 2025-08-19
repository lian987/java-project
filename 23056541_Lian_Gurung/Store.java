public class Store {
    private int Store_id;
    private String Store_name;
    private String Location;
    private String Opening_hour;
    private double Total_sales;
    private double Total_discount;

    public Store(int Store_id, String Store_name, String Location, String Opening_hour) {
        this.Store_id = Store_id;
        this.Store_name = Store_name;
        this.Location = Location;
        this.Opening_hour = Opening_hour;
        Total_sales = 0;
        Total_discount = 0;
    }

    public int getStoreID() {
        return this.Store_id;
    }

    public String getStoreName() {
        return this.Store_name;
    }

    public String getLocation() {
        return this.Location;
    }

    public String getOpeningHour() {
        return this.Opening_hour;
    }

    public double getTotalSales() {
        return Total_sales;
    }

    public double getTotalDiscount() {
        return Total_discount;
    }

    public void setTotalSales(double Total_sales) {
        this.Total_sales = this.Total_sales + Total_sales;
    }

    public void setTotalDiscount(double Total_discount) {
        this.Total_discount = this.Total_discount + Total_discount;
    }

    public void displayStoreDetails() {
        System.out.println("Store ID is " + Store_id);
        System.out.println("Store Name is " + Store_name);
        System.out.println("Location is " + Location);
        System.out.println("Opening Hour is " + Opening_hour);

        if (Total_sales == 0 && Total_discount == 0) {
            System.out.println("This store does not have sales and discount");
        } else {
            System.out.println("Total Sales is " + Total_sales);
            System.out.println("Total Discount is " + Total_discount);
        }
    }
}
