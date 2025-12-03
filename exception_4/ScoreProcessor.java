package exception_4;

public class ScoreProcessor {
    public static void checkPass(Student s) throws FailException {
        if (s.getScore() < 50) {
            throw new FailException("Student Failed: " + s.getName());
        }

        else {
            System.out.println("Student passed: " + s.getName());
        }
    }
}
