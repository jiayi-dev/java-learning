///*
// * 【Java 综合练习】
// *
// * 1. Person：
// *    - 定义 name
// *    - 定义 show()，输出姓名
// *
// * 2. Student extends Person：
// *    - 定义 score
// *    - 使用构造方法初始化 name 和 score
// *    - 使用 super 调用父类构造方法
// *    - 重写 show()，输出姓名和成绩
// *
// * 3. 测试类：
// *    - 使用多态：Person person = new Student(...)
// *    - 调用 show()
// *
// * 4. 创建 ArrayList<Person>
// *    - 添加上面的 Student 对象
// *    - 遍历集合并调用 show()
// *
// * 5. 使用 try-catch 处理 100 / 0，
// *    输出“发生异常”。
// */
package comprehensive.comprehensive_01;

import java.util.ArrayList;

public class ComprehensiveTest {
    public static void main(String[] args){
        Person person = new Student("江江",100);
        person.show();

        ArrayList<Person> list = new ArrayList<>();
        list.add(person);
        int i;
        for(i=0;i< list.size();i++){
            list.get(i).show();
        }
        try{
            int exc=100/0;
        }catch(ArithmeticException e){
            System.out.println("输出异常");
        }
    }
}
