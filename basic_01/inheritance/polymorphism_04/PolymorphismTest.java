/*
 * 【题目】练习多态：
 *
 * Person 定义 show()，输出“Person”。
 * Student 继承 Person，并重写 show()，输出“Student”。
 * 测试类使用：
 * Person person = new Student();
 * 调用 person.show()。
 */
package basic_01.inheritance.polymorphism_04;

public class PolymorphismTest {
    public static void main(String[] args){
        Person person = new Student();
        person.show();
    }
}
