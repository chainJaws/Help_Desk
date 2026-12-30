package src.model;
public abstract class User {

    private final String name;
    private final int id;
    private static int idCount;
    private final String email;
    private final String login;
    private final String password;

    protected User(String name, String email, String login, String password){
        if(name.isBlank()){
            throw new IllegalArgumentException("Name can`t be empty");
        }
        if(email.isBlank() || email.isEmpty() ||!email.contains("@")){
            throw new IllegalArgumentException("Incorrect value");
        }
        if(login.isBlank()){
            throw new IllegalArgumentException("Incorrect value");
        }
        if(password.isBlank()){
            throw new IllegalArgumentException("Incorrect format");
        }
        this.login = login;
        this.password = password;
        this.name = name;
        this.email = email;
        this.id = ++idCount;
    }  

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

    public String getLogin(){
        return login;
    }
    
    public void showMenu(){
        System.out.println("MENU:");
    }

    public boolean checkPassword(String password){
       return this.password.equals(password);
    }
}  