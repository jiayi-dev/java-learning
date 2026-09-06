///*
// * 【练习】尝试使用 ArrayList：
// *
// * 1. 创建一个存放 String 的 ArrayList。
// * 2. 添加 "Java"、"MySQL"、"Spring Boot"。
// * 3. 输出集合中的数据。
// */
package basic_01.collection.arraylist_01;

import java.util.ArrayList;

public class ArrayListTest {

    public static void main(String[] args){
        ArrayList<String> list = new ArrayList<>();
        list.add("Java");
        list.add("MYSQL");
        list.add("Spring Boot");
        System.out.println(list);
        ///*
// * 【练习】掌握 ArrayList 基本操作：
// *
// * 已有：
// * [Java, MYSQL, Spring Boot]
// *
// * 1. 使用 get() 获取第 2 个元素并输出。
// * 2. 使用 remove() 删除 "MYSQL"。
// * 3. 使用 size() 输出删除后的元素数量。
// */

        System.out.println(list.get(1));
        list.remove(1);
        System.out.println(list.size());

        // * 【练习】 使用 for 循环把集合中的每个元素依次输出。
        // * 要求：一个元素一行。
       int i;
        for(i=0;i< list.size();i++){
            System.out.println(list.get(i));


        }
    }
}


