package exception_4;

public class Student {
    private String name;
    private int score;

    public Student(String stName, int stScore) throws IllegalArgumentException {
        name = stName;
        if (stScore < 0) {
            throw new IllegalArgumentException("Invalid score: " + stScore);
        }
        else if (stScore > 100) {
            throw new IllegalArgumentException("Invalid score: " + stScore);
        }
        else {
            score = stScore;
        }
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int newScore) throws IllegalArgumentException{
        if(newScore < 100 || newScore > 100) {
            throw new IllegalArgumentException("Invalid score: " + newScore);
        }
        score = newScore;
    }

    
}
