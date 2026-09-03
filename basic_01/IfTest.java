//1.main主方法版本；

//package basic_01;
//
//public class IfTest {
//    //如果 score >= 60 输出“及格”，否则输出“不及格”。
//
//    public static void main(String[] args){
//        int score = 75;
//        if(score>=60){
//            System.out.println("及格");
//        }else
//            System.out.println("不及格");
//    }
//}

////2.普通方法版本；
//package basic_01;
//public class IfTest{
//    public static void IfWork(){
//        int score = 75;
//        if(score>=60){
//            System.out.println("及格");
//        }else
//            System.out.println("不及格");
//    }
//    public static void main(String[] args){
//        IfWork();
//    }
//}

//3.把你的 IfWork() 改造成判断三个等级：
//package basic_01;
//public class IfTest{
//    public static void IfWork(){
//        int score = 55;
//        if(score>=90){
//            System.out.println("优秀");
//        }else if(score>=60) {
//            System.out.println("及格");
//        }else System.out.println("不及格");
//    }
//    public static void main(String[] args){
//        IfWork();
//    }
//}

//不要把ifWork() 里面把分数写死了：
package basic_01;
public class IfTest{
    public static void IfWork(int score){

        if(score>=90){
            System.out.println("优秀");
        }else if(score>=60) {
            System.out.println("及格");
        }else System.out.println("不及格");
    }
    public static void main(String[] args){
        IfWork(95);
    }
}