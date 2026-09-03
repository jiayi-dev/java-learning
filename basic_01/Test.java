//写一个 multiply 方法，接收两个 int 类型的参数 a 和 b，返回它们相乘的结果。
//
//        然后在 main 中调用 multiply(3, 4)，并打印结果。
package basic_01;
public class Test{
 public static int multiply(int a,int b){
    return a*b;
        }

        public static void main (String[] args){
  int result = multiply(3,4);
  System.out.println(result);
        }
}

