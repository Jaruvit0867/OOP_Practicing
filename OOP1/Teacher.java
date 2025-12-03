package OOP1;

public class Teacher extends Person{
    private String subject;

    public Teacher(String name, int age, String studySubject) {
        super(name, age);
        subject = studySubject;
    }

    public String getSubject() {
        return subject;
    } 

    @Override
    public void describe() {
        System.out.println(String.format("Teacher: %s, Age: %s, Subject: %s", getName(), getAge(), subject));
    }
}
