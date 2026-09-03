//Product----Java封装----get/set--oop练习
//├── private String name
//├── private double price
//├── private int stock
//├── getName()
//├── setName()
//├── getPrice()
//├── setPrice()
//├── getStock()
//└── setStock()
package basic_01;

public class Product {
    private String name;
    private double price;
    private int stock;

    public String getName(){
        return this.name;
    }
    public void setName(String name){
        this.name=name;
    }

    public double getPrice(){
        return this.price;
    }
    public void setPrice(double price){
        this.price=price;
    }

    public int getStock(){
        return this.stock;
    }
    public void setStock(int stock){
        this.stock=stock;
    }
}
