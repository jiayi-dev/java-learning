/*
 * 【题目】练习方法重写：
 *
 * 1. Person 定义 show()，输出“我是Person”。
 * 2. Student extends Person。
 * 3. Student 重写 show()，输出“我是Student”。
 * 4. 测试类创建 Student 对象并调用 show()。
 */
package basic_01.inheritance.override_03;

public class OverrideTest {
    public static void main(String[] args){
        Student student = new Student();
        student.show();
    }
}
