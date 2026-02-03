package CC3;

public class Customer {
    private String nameOfCustomer;
    private double money;
    private double moneyWithDiscount;

    //Constructor
    public Customer(String nameOfCustomer, double money){
        this.nameOfCustomer = nameOfCustomer;
        this.money = money;
    }

    public String getNameOfCustomer(){
        return nameOfCustomer;
    }

    public boolean processPayment(double amount){
        if (money >= amount){
            money -= amount;
            return true;
        }
        return false;
    }
    public double getMoney(){
        return money;
    }
    public double getMoneyWithDiscount(){
        return moneyWithDiscount;
    }
}
