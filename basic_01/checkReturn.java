//不用打印结果，写一个方法：
//接收两个 int 参数 a 和 b，返回它们较大的那个数。
//package basic_01;
//
//public class checkReturn {
//    public static int Max(int a,int b){
//        if(a>b){
//            return a;
//        }else return b;
//    }
//    public static void main(String[] args){
//        int result = Max(7,8);
//        System.out.println(result);
//    }
//
//}


//测试逻辑运算符（与）&&：写一个方法：
//接收一个人的 score 和 age。
//只有同时满足：
//score >= 60
//age >= 18
//才返回 true，否则返回 false。
//package basic_01;
//public class checkReturn{
//    public static boolean test01(int score,int age){
//        if(score>=60&&age>=18){
//            return true;
//        }else return false;
//
//    }
//
//    public static void main(String[] args){
//        boolean result = test01(52,19);
//System.out.println(result);
//    }
//}

//测试逻辑运算符||（或）要求
//写一个方法 canEnter：
//接收两个参数：
//int age
//boolean hasTicket
//只要满足其中一个条件就返回 true：
//年龄 age >= 18
//或者
//有票 hasTicket == true
//否则返回 false。
package basic_01;
public class checkReturn {
    public static boolean canEnter(int age,boolean hasTicket){
        if(age>=18||hasTicket==true){
            return true;
        }else return false;
    }

    public static void main(String[] args){
        boolean result = canEnter(18,true);
        System.out.println(result);
    }
}