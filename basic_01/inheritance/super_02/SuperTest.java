//```java
///*
// * 【题目】使用继承和 super 完成以下要求：
// *
// * 1. Person：定义 name、构造方法和 show() 方法。
// * 2. Student extends Person：定义 score。
// * 3. Student 构造方法接收 name 和 score，
// *    使用 super 调用父类构造方法。
// * 4. SuperTest：创建 Student 对象并调用 showStudent()，
// *    输出学生姓名和成绩。
// */
//```
package basic_01.inheritance.super_02;

public class SuperTest {
    public static void main(String[] args){
        //Person person =  new Person("江江");
      Student test = new Student("江嘉怡",100);
      test.showStudent();


    }

}
