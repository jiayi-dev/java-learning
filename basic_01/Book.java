//Book 类 📖----get/set方法训练
//
//要求你自己完成：
//
//Book
//├── private String title
//├── private double price
//├── getTitle()
//├── setTitle()
//├── getPrice()
//└── setPrice()
package basic_01;

public class Book {
    private String title;
    private double price;

    public String getTitle(){
        return this.title;
    }

    public void setTitle(String title){
        this.title=title;
    }

    public double getPrice(){
        return this.price;
    }

    public void setPrice(double price){
        this.price=price;
    }

}
