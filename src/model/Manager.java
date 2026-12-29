package src.model;
public class Manager extends User{

    public  Manager(String name, String email, String login, String password) {
        super(name, email, login, password);
    }

    @Override
    public final void showMenu(){
        System.out.println("===== MENU =====\n" + //
                        "\n" + //
                        "1. Show all tickets\n" + //
                        "2. Set priority to ticket\n" + //
                        "3. Exit");
    }
    
}
