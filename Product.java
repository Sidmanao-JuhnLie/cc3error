package CC3;

public class Product {
    public String nameOfFood;
    public double price;

    //Constructor
    public Product(String nameOfFood, double price){
        this.nameOfFood = nameOfFood;
        this.price = price;
    }

    /*public void setPrice(){
        price = price - (price * 0.10);
    }*/

    public double getPrice(){
       // price = price - (price * 0.05);
        return price;
    }

    public double getApplyDiscountPrice(){
        return price * 0.05;
    }

    public String getNameOfFood(){
        return nameOfFood;
    }
}
