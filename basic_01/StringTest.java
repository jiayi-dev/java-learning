//定义两个 String：
//        name = "江江"
//        city = "广东"
//        然后输出：
//        我叫江江，我来自广东
package basic_01;

public class StringTest {

    public static void main(String[] args){
        String name = "江江";
        String city = "广东";
        System.out.println("我叫"+name+","+"我来自"+city);//优化点：中文符号可以写成“，我来自”
    }

}
