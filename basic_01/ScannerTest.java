//输出：请输入你的年龄：
//用户自己输入一个整数，例如 22
//程序输出：你的年龄是：22
package basic_01;
import java.util.Scanner;
public class ScannerTest {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入你的年龄：");

        int age = scanner.nextInt();

        System.out.println("你的年龄是："+age);
    }
}
