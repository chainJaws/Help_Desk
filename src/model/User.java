package src.model;
abstract class User {

    private String name;
    private final int id;
    private static int idCount;
    private String email;

    protected User(String name, String email){
        if(name.isBlank()){
            throw new IllegalArgumentException("Name can`t be empty");
        }
        if(email.isBlank() && !email.contains("@")){
            throw new IllegalArgumentException("Incorrect value");
        }
        this.name = name;
        this.email = email;
        this.id = ++idCount;
    }  

    protected String getName(){
        return name;
    }

    protected String getEmail(){
        return email;
    }
}  