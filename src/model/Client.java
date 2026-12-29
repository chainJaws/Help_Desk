package src.model;


public class Client extends User {

    public Client(String name, String email, String login, String password) {
        super(name, email, login, password);
    }

    @Override
    public final void showMenu(){
        System.out.println("===== MENU =====\n" + //
                        "\n" + //
                        "1. Add Ticket\n" + //
                        "2. Show my tickets\n" + //
                        "3. Exit");
    }
    
}
