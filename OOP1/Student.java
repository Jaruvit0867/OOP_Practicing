package OOP1;

public class Student extends Person{
    private int score;

    public Student(String name, int age, int studentScore) {
        super(name, age);
        score = studentScore;
    }

    public int getScore() {
        return score;
    }

    public boolean isPass() {
        return score >= 50;
    }

    @Override
    public void describe() {
        System.out.println(String.format("Student: %s, Age: %s, Score: %s", getName(), getAge(), score));
    }
}
