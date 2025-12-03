package exception_prac1;

public class User {
    private String username;
    private String password;
    private int age;

    public User(String username, String password, int age) throws InvalidRegistrationException{
        RegisterValidator.validateUsername(username);
        RegisterValidator.validatePassword(password);
        RegisterValidator.validateAge(age);

        this.username = username;
        this.password = password;
        this.age = age;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public int getAge() {
        return age;
    }
}
