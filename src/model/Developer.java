package src.model;

public class Developer extends User {

    public  Developer(String name, String email, String login, String password) {
        super(name, email, login, password);
    }

    @Override
    public final void showMenu(){
        System.out.println("===== MENU =====\n" + //
                        "\n" + //
                        "1. Show available tickets\n" + //
                        "2. Set status to ticket\n" + //
                        "3. Exit");
    }

   
}
