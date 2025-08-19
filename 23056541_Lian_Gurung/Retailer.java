/**
* Write a description of sub class retailer here.
*
* @author (23056541 Lian Gurung)
* @version (a version number or a date)
*/
import java.time.LocalDate;

class Retailer extends Store {
    private int VAT_inclusive_price;
    private boolean isPaymentOnline;
    private LocalDate purchasedDate;
    private int Loyalty_point;

    public Retailer(int Store_id, String Store_name, String Location, String Opening_hour, double Total_sales, double Total_discount, int VAT_inclusive_price, boolean isPaymentOnline, LocalDate purchasedDate) {
        super(Store_id, Store_name, Location, Opening_hour);
        super.setTotalSales(Total_sales);
        super.setTotalDiscount(Total_discount);
        this.VAT_inclusive_price = VAT_inclusive_price;
        this.isPaymentOnline = isPaymentOnline;
        this.purchasedDate = purchasedDate;
        this.Loyalty_point = 0;
    }

    public int getVatInclusivePrice() {
        return this.VAT_inclusive_price;
    }

    public int getLoyaltyPoint() {
        return this.Loyalty_point;
    }

    public boolean getIsPaymentOnline() {
        return this.isPaymentOnline;
    }

    public LocalDate getPurchasedDate() {
        return this.purchasedDate;
    }

    public void setIsPaymentOnline(boolean isPaymentOnline) {
        this.isPaymentOnline = isPaymentOnline;
    }

    public void setLoyaltyPoint() {
        if (isPaymentOnline) {
            this.Loyalty_point += (VAT_inclusive_price + 99) / 100; // Added +99 to round up
        } else {
            System.out.println("Payment is not made online");
        }
    }

    public void removeProduct() {
        LocalDate oneYearAgo = LocalDate.now().minusYears(1);
        if (Loyalty_point == 0 && purchasedDate.isBefore(oneYearAgo)) {
            this.VAT_inclusive_price = 0;
            this.Loyalty_point = 0;
            this.isPaymentOnline = false;
            System.out.println("This product is removed since it does not have loyalty points and is older than 1 year");
        }
    }

    public void displayRetailerDetails() {
        super.displayStoreDetails();
        if (isPaymentOnline && purchasedDate.isAfter(LocalDate.now().minusYears(1))) {
            System.out.println("VAT inclusive price = " + VAT_inclusive_price);
            System.out.println("Loyalty points = " + Loyalty_point);
            System.out.println("Purchased year = " + purchasedDate.getYear());
        } else {
            System.out.println("The product is removed from the store since it does not have loyalty points or is older than 1 year");
        }
    }
}
