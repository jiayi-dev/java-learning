package basic_01;

public class StudentTest {
    public static void main(String[] args){
        Student student1 = new Student("小明",20);
        Student student2 = new Student("小红",21);

        System.out.println(student1.name);
        System.out.println(student1.age);
        System.out.println(student2.name);
        System.out.println(student2.age);
    }
}
