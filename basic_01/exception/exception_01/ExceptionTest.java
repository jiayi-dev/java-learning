//*
// * 【练习】异常基础：
// *
// * 1. 定义 int a = 10;
// * 2. 定义 int b = 0;
// * 3. 使用 try-catch 执行 a / b。
// * 4. 捕获异常并输出“不能除以0”。
// * 5. 程序不能因为异常直接结束。
// */
package basic_01.exception.exception_01;

public class ExceptionTest {
    public static void main(String[] args){
        int a=10;

        int b=0;

        try{
            int result = a/b;
        }catch(ArithmeticException e){
 System.out.println("发生异常");
        }finally{
            System.out.println("程序结束");
        }
        /*
         * 【练习】finally：
         *
         * 1. 使用 try-catch-finally 完成 10 / 0。
         * 2. catch 输出：“发生异常”。
         * 3. finally 输出：“程序结束”。
         *
         * 要求：程序最终输出两句话。
         */
    }
}
