////创建一个 int 数组，里面放：
////        10, 20, 30, 40, 50
////        然后分别输出：
////        第一个元素
////        第三个元素
////        第五个元素
//package basic_01;
//
//public class ArrayTest {
//    public static void arrayTest() {
//        int[] array = {10, 20, 30, 40, 50};
//        int i;
//        for (i = 0; i <= 4;i += 2) {
//            System.out.println(array[i]);
//        }
//
//
//
//    }
//    public static void main(String[] args){
//        arrayTest();
//    }
//}


//创建一个 int 数组，里面放：
//        10, 20, 30, 40, 50
//        然后输出全部数据
package basic_01;

public class ArrayTest {
    public static void arrayTest() {
        int[] array = {10, 20, 30, 40, 50};
        int i;
        for (i = 0; i <= array.length-1;i++) {//或者继续条件写成i<array.length（这里就不能=，不然就溢出啦）
            System.out.println(array[i]);
        }
    }
    public static void main(String[] args){
        arrayTest();
    }
}