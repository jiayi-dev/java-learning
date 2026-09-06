package basic_01.inheritance.super_02;

public class Student extends Person{
    int score;
    public Student(String name,int score){
        super(name);//相当于父类里面this.name=name;
        this.score=score;
    }
    public void showStudent(){

        System.out.println(this.name);
        System.out.println(this.score);
    }




}
