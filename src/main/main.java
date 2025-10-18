package main;

import config.config;
import java.util.Scanner;

public class main {

    // ----- PET OWNER METHODS -----
    public static void viewPetOwners(config db) {
        String qry = "SELECT * FROM PetOwner";
        String[] headers = {"Pet Owner ID", "Name", "Email", "Phone Number", "Password"};
        String[] columns = {"pet_owner_id", "name", "email", "phone_number", "password"};
        db.viewRecords(qry, headers, columns);
    }

    public static void addPetOwner(config db) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Pet Owner Name: ");
        String name = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Phone Number: ");
        String phone = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();

        String sql = "INSERT INTO PetOwner(name, email, phone_number, password) VALUES (?, ?, ?, ?)";
        db.addRecord(sql, name, email, phone, pass);
        System.out.println("✅ Pet Owner added successfully!");
    }

    public static void updatePetOwner(config db) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Pet Owner ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("New Name: ");
        String newName = sc.nextLine();
        System.out.print("New Email: ");
        String newEmail = sc.nextLine();
        System.out.print("New Phone: ");
        String newPhone = sc.nextLine();
        System.out.print("New Password: ");
        String newPass = sc.nextLine();

        String sql = "UPDATE PetOwner SET name = ?, email = ?, phone_number = ?, password = ? WHERE pet_owner_id = ?";
        db.updateRecord(sql, newName, newEmail, newPhone, newPass, id);
        System.out.println("✅ Pet Owner updated successfully!");
    }

    public static void deletePetOwner(config db) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Pet Owner ID to delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM PetOwner WHERE pet_owner_id = ?";
        db.deleteRecord(sql, id);
        System.out.println("✅ Pet Owner deleted successfully!");
    }

    // ----- PET METHODS -----
    public static void viewPets(config db) {
        String qry = "SELECT * FROM Pet";
        String[] headers = {"Pet ID", "Name", "Species", "Breed", "Date of Death", "Pet Owner ID"};
        String[] columns = {"pet_id", "name", "species", "breed", "date_of_death", "pet_owner_id"};
        db.viewRecords(qry, headers, columns);
    }

    public static void addPets(config db) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Pet Name: ");
        String name = sc.nextLine();
        System.out.print("Species: ");
        String species = sc.nextLine();
        System.out.print("Breed: ");
        String breed = sc.nextLine();
        System.out.print("Date of Death (YYYY-MM-DD): ");
        String date = sc.nextLine();
        System.out.print("Pet Owner ID: ");
        int ownerid = sc.nextInt();

        String sql = "INSERT INTO Pet(name, species, breed, date_of_death, pet_owner_id) VALUES(?, ?, ?, ?, ?)";
        db.addRecord(sql, name, species, breed, date, ownerid);
        System.out.println("✅ Pet added successfully!");
    }

    // ----- SERVICE METHODS -----
    public static void addService(config db) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Service Type (Burial/Cremation): ");
        String type = sc.nextLine();
        System.out.print("Date of Service (YYYY-MM-DD): ");
        String date = sc.nextLine();
        System.out.print("Cost: ");
        String cost = sc.nextLine();
        System.out.print("Pet ID: ");
        String petId = sc.nextLine();
        System.out.print("Pet Owner ID: ");
        String ownerid = sc.nextLine();
        System.out.print("Plot ID: ");
        int plotid = sc.nextInt();

        String sql = "INSERT INTO Service(service_type, date_of_service, cost, pet_id, pet_owner_id, plot_id) VALUES(?, ?, ?, ?, ?, ?)";
        db.addRecord(sql, type, date, cost, petId, ownerid, plotid);
        System.out.println("✅ Service added successfully!");
    }

    public static void viewServices(config db) {
        String qry = "SELECT * FROM Service";
        String[] headers = {"Service ID", "Type", "Date of Service", "Cost", "Pet ID", "Pet Owner ID", "Plot ID"};
        String[] columns = {"service_id", "service_type", "date_of_service", "cost", "pet_id", "pet_owner_id", "plot_id"};
        db.viewRecords(qry, headers, columns);
    }

    // ----- USER METHODS -----
    public static void viewUsers(config db) {
        String qry = "SELECT * FROM tbl_user";
        String[] headers = {"User ID", "Username", "Name", "Role"};
        String[] columns = {"user_id", "username", "name", "user_role"};
        db.viewRecords(qry, headers, columns);
    }

    public static void addUser(config db) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Username: ");
        String uname = sc.nextLine();
        System.out.print("Enter Password: ");
        String pass = sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Role (Admin/Clerk): ");
        String role = sc.nextLine();

        String sql = "INSERT INTO tbl_user (username, password, name, user_role) VALUES (?, ?, ?, ?)";
        db.addRecord(sql, uname, pass, name, role);
        System.out.println("✅ User added successfully!");
    }

    public static void updateUser(config db) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter User ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("New Username: ");
        String uname = sc.nextLine();
        System.out.print("New Password: ");
        String pass = sc.nextLine();
        System.out.print("New Name: ");
        String name = sc.nextLine();
        System.out.print("New Role (Admin/Clerk): ");
        String role = sc.nextLine();

        String sql = "UPDATE tbl_user SET username = ?, password = ?, name = ?, user_role = ? WHERE user_id = ?";
        db.updateRecord(sql, uname, pass, name, role, id);
        System.out.println("✅ User updated successfully!");
    }

    public static void deleteUser(config db) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter User ID to delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM tbl_user WHERE user_id = ?";
        db.deleteRecord(sql, id);
        System.out.println("✅ User deleted successfully!");
    }

    // ----- AUTH -----
    public static void registerMenu(config db) {
        Scanner sc = new Scanner(System.in);
        char cont;

        do {
            System.out.println("\n=== REGISTER MENU ===");
            System.out.println("1. Register Pet Owner");
            System.out.println("2. Register System User (Admin/Clerk)");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Pet Owner Name: ");
                    String name = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Phone Number: ");
                    String phone = sc.nextLine();
                    System.out.print("Password: ");
                    String pass = sc.nextLine();

                    String sqlOwner = "INSERT INTO PetOwner(name, email, phone_number, password) VALUES (?, ?, ?, ?)";
                    db.addRecord(sqlOwner, name, email, phone, pass);
                    System.out.println("✅ Pet Owner registered successfully!");
                    break;

                case 2:
                    System.out.print("Enter Username: ");
                    String uname = sc.nextLine();
                    System.out.print("Enter Password: ");
                    String upass = sc.nextLine();
                    System.out.print("Enter Name: ");
                    String userName = sc.nextLine();
                    System.out.print("Enter Role (Admin/Clerk): ");
                    String role = sc.nextLine();

                    String sqlUser = "INSERT INTO tbl_user (username, password, name, user_role) VALUES (?, ?, ?, ?)";
                    db.addRecord(sqlUser, uname, upass, userName, role);
                    System.out.println("✅ System User registered successfully!");
                    break;

                default:
                    System.out.println("❌ Invalid choice.");
                    break;
            }

            System.out.print("\nReturn to Main Menu? (Y/N): ");
            cont = sc.next().charAt(0);
            sc.nextLine();

            if (cont == 'Y' || cont == 'y') {
                return;
            } else if (cont == 'N' || cont == 'n') {
                System.out.println("👋 Exiting program...");
                System.exit(0);
            }

        } while (true);
    }

    // ----- LOGIN -----
    public static void loginMenu(config db) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n=== LOGIN MENU ===");
        System.out.println("1. Pet Owner Login");
        System.out.println("2. System User Login");
        System.out.print("Enter choice: ");
        int ch = sc.nextInt();
        sc.nextLine();

        if (ch == 1) {
            System.out.print("Email: ");
            String email = sc.nextLine();
            System.out.print("Password: ");
            String pass = sc.nextLine();

            String qry = "SELECT * FROM PetOwner WHERE email = ? AND password = ?";
            java.util.List<java.util.Map<String, Object>> result = db.fetchRecords(qry, email, pass);

            if (result.isEmpty()) {
                System.out.println("❌ Invalid Pet Owner credentials!");
                return;
            }

            java.util.Map<String, Object> owner = result.get(0);
            System.out.println("✅ Welcome, " + owner.get("name") + "! (Pet Owner)");
            // you can add pet owner menu here later
        }

        else if (ch == 2) {
            System.out.print("Username: ");
            String uname = sc.nextLine();
            System.out.print("Password: ");
            String pass = sc.nextLine();

            String qry = "SELECT * FROM tbl_user WHERE username = ? AND password = ?";
            java.util.List<java.util.Map<String, Object>> result = db.fetchRecords(qry, uname, pass);

            if (result.isEmpty()) {
                System.out.println("❌ Invalid System User credentials!");
                return;
            }

            java.util.Map<String, Object> user = result.get(0);
            String role = user.get("user_role").toString();

            System.out.println("✅ Login successful! Role: " + role);

            if (role.equalsIgnoreCase("Super Admin")) superAdminMenu(db);
            else if (role.equalsIgnoreCase("Admin")) adminMenu(db);
            else if (role.equalsIgnoreCase("Clerk")) clerkMenu(db);
            else System.out.println("❌ Unauthorized role.");
        }
    }

    // ----- MAIN MENU -----
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        config db = new config();
        db.connectDB();

        int choice;
        char cont;

        do {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 : loginMenu(db);
                case 2 : registerMenu(db);
                case 3 : {
                    System.out.println("👋 Exiting program...");
                    System.exit(0);
                }
                default : System.out.println("❌ Invalid choice.");
            }

            System.out.print("\nReturn to Main Menu? (Y/N): ");
            cont = sc.next().charAt(0);
            sc.nextLine();

            if (cont == 'N' || cont == 'n') {
                System.out.println("👋 Exiting program... Goodbye!");
                System.exit(0);
            }

        } while (cont == 'Y' || cont == 'y');
    }

    // Placeholder menus
    public static void superAdminMenu(config db) {
        System.out.println("🛠 Super Admin Menu (under development)");
    }
    public static void adminMenu(config db) {
        System.out.println("🛠 Admin Menu (under development)");
    }
    public static void clerkMenu(config db) {
        System.out.println("🛠 Clerk Menu (under development)");
    }
}
