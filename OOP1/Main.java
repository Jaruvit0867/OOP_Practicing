package OOP1;

public class Main {
    public static void main (String[] args) throws Exception {
        Teacher t1 = new Teacher("Komdech.P", 45, "Thai");

        Student s1 = new Student("Jaruvit.S", 20,70);
        Student s2 = new Student("Koraphon.S", 19,88);
        Student s3 = new Student("Thanawan.A", 21,80);
        Student s4 = new Student("Chiratpat.C", 20,90);
        Student s5 = new Student("Pattita.J", 20,40);

        Classroom c1 = new Classroom();
        
        c1.setTeacher(t1);

        c1.addStudent(s1);
        c1.addStudent(s2);
        c1.addStudent(s3);
        c1.addStudent(s4);
        c1.addStudent(s5);

        c1.printAll();

        System.out.println(String.format("Average Score = %s",c1.getAverageScore()));

        System.out.println(String.format("Student that passed the test = %s",c1.countPassed()));

        Student top = c1.getTopStudent();
        System.out.println(String.format("Top student is = %s", top.getName()));
    }
}
