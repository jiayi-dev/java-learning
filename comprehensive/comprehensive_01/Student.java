package comprehensive.comprehensive_01;

public class Student extends Person{

    int score;
    public Student(String name,int score){
        super(name);
        this.score=score;
    }

    @Override
    public void show() {
        System.out.println(this.name);

        System.out.println(this.score);
    }
}
