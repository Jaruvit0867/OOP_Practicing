package OOP1;

import java.util.*;

public class Classroom {
    private Teacher teacher;
    private List<Student> students;

    public Classroom() {
        students = new ArrayList<>();
    }

    public void setTeacher(Teacher t) {
        teacher = t;
    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public void printAll() {
        teacher.describe();
        for (Student s: students) {
            s.describe();
        }
    }

    public double getAverageScore() {
        double total = 0;
        for (Student s: students) {
            total += s.getScore();
        }
        double average = total / students.size();
        return average;
    }

    public int countPassed() {
        int count = 0;
        for (Student s: students) {
            if (s.isPass() == true) {
                count += 1;
            }
        }
        return count;
    }

    public Student getTopStudent() {
        Student top = students.get(0);
        for (Student s: students) {
            if (s.getScore() > top.getScore()) {
                top = s;
            }
        }
        return top;
    }



}
