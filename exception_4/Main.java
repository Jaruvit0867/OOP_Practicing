package exception_4;

public class Main {
    public static void main(String[] args) {
        Student s1 = null;
        Student s2 = null;
        Student s3 = null;

        try {
        s1 = new Student("A", 70);
        s2 = new Student("B", 45);
        s3 = new Student("A", -10);

        ScoreProcessor.checkPass(s1);
        ScoreProcessor.checkPass(s2);
        ScoreProcessor.checkPass(s3);
        }

        catch (IllegalArgumentException e) {
            System.out.println("Invalid student score: " + e.getMessage());
        }

        catch (FailException e) {
            System.out.println("error");
        }

        finally {
            System.out.println("Operation Finished");
        }
    }
    
}
