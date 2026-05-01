import java.util.*;

public class CrudApiUsersApplication {

    private static final Map<String, User> users = new HashMap<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Create User");
            System.out.println("2. Get All Users");
            System.out.println("3. Get User by ID");
            System.out.println("4. Update User");
            System.out.println("5. Delete User");
            System.out.println("6. Exit");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> createUser();
                case 2 -> getAllUsers();
                case 3 -> getUserById();
                case 4 -> updateUser();
                case 5 -> deleteUser();
                case 6 -> {
                    System.out.println("Exiting... Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void createUser() {
        System.out.println("Enter name:");
        String name = scanner.nextLine();

        System.out.println("Enter email:");
        String email = scanner.nextLine();
        if (!email.matches("^[a-zA-Z0-9_.+-]+@[a-zA-Z0-9-]+\\.[a-zA-Z0-9-.]+$")) {
            System.out.println("Invalid email format.");
            return;
        }

        System.out.println("Enter age:");
        int age;
        try {
            age = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Age must be a valid number.");
            return;
        }

        String userId = UUID.randomUUID().toString();
        User user = new User(userId, name, email, age);
        users.put(userId, user);
        System.out.println("User created successfully with ID: " + userId);
    }

    private static void getAllUsers() {
        if (users.isEmpty()) {
            System.out.println("No users found.");
            return;
        }

        System.out.println("Users:");
        for (User user : users.values()) {
            System.out.println(user);
        }
    }

    private static void getUserById() {
        System.out.println("Enter user ID:");
        String userId = scanner.nextLine();

        User user = users.get(userId);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        System.out.println(user);
    }

    private static void updateUser() {
        System.out.println("Enter user ID to update:");
        String userId = scanner.nextLine();

        User user = users.get(userId);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        System.out.println("Enter new name (leave blank to keep unchanged):");
        String name = scanner.nextLine();
        if (!name.isBlank()) {
            user.setName(name);
        }

        System.out.println("Enter new email (leave blank to keep unchanged):");
        String email = scanner.nextLine();
        if (!email.isBlank()) {
            if (!email.matches("^[a-zA-Z0-9_.+-]+@[a-zA-Z0-9-]+\\.[a-zA-Z0-9-.]+$")) {
                System.out.println("Invalid email format.");
                return;
            }
            user.setEmail(email);
        }

        System.out.println("Enter new age (leave blank to keep unchanged):");
        String ageInput = scanner.nextLine();
        if (!ageInput.isBlank()) {
            try {
                int age = Integer.parseInt(ageInput);
                user.setAge(age);
            } catch (NumberFormatException e) {
                System.out.println("Age must be a valid number.");
                return;
            }
        }

        users.put(userId, user);
        System.out.println("User updated successfully.");
    }

    private static void deleteUser() {
        System.out.println("Enter user ID to delete:");
        String userId = scanner.nextLine();

        if (users.remove(userId) == null) {
            System.out.println("User not found.");
            return;
        }

        System.out.println("User deleted successfully.");
    }
}

class User {
    private final String id;
    private String name;
    private String email;
    private int age;

    public User(String id, String name, String email, int age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "User{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", age=" + age +
                '}';
    }
}
