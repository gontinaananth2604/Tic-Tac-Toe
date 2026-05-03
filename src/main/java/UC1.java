class User {
    private String name;
    private int id;

    // Constructor
    public User(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // Method to display user details
    public void display() {
        System.out.println("User Name: " + name);
        System.out.println("User ID: " + id);
    }
}

public class UC1{
    public static void main(String[] args) {
        User user1 = new User("Ananth", 101);
        user1.display();
    }
}