//Java继承练习
//创建 Person 类：属性 name、age，方法 eat() 输出“吃饭”。
//创建 Student 类，继承 Person，新增方法 study() 输出“学习Java”。
//在 main 中创建 Student 对象，设置并输出 name、age，调用 eat() 和 study()。
//
//要求：自己完成，不看答案。

package basic_01.inheritance.basic_01;

public class InheritanceTest {
    public static void main (String[] args){
        Student student = new Student();
        student.name="江江";
        student.age=22;
        System.out.println("姓名："+student.name);
        System.out.println("年龄："+student.age+"岁");
        student.eat();
        student.study();
    }


}
