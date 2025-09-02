import java.io.*;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Scanner;



public class Main {

    static HashMap<String, User> Users = new HashMap<>();
    static Scanner input = new Scanner(System.in);

    static int accountCounter = 1000;


    public static void main(String[] args) {

        loadAllUsersFromFile();

        while (true) {
            System.out.println("~~~~~~ WELCOME TO KITTY BANK ^^ ~~~~~~");
            System.out.println("1. Login");
            System.out.println("2. Sign Up");
            System.out.println("3. Exit");


            System.out.println("Choose 1,  2 or 3: ");
            int mainPage = input.nextInt();
            switch (mainPage) {
                case 1:
                    login();
                    break;

                case 2:
                    signUp();
                    break;

                case 3:
                    System.out.println("Thank you for using Kitty Banking! ^^");
                    System.out.println("Exiting...");
                    System.out.println();
                    return;

                default:
                    System.out.println("Invalid Input!");
            }
        }
    }


    static void login() {
        while (true) {

            System.out.println("~~~~~~LOGIN PAGE~~~~~~");
            System.out.println("1. Admin ");
            System.out.println("2. User");
            System.out.println("3. Exit");


            int loginPage = input.nextInt();

            switch (loginPage) {
                case 1:
                    adminLogin();
                    break;

                case 2:
                    userLogin();
                    break;

                case 3:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid Input. Try Again.");


            }
        }
    }

    static void adminLogin() {
        String adminUsername = "admin";
        String adminPassword = "admin123";

            input.nextLine();
            System.out.println("Enter Admin Username: ");
            String username = input.nextLine();

            System.out.println("Enter Admin Password: ");
            String password = input.nextLine();

            if (username.equals(adminUsername) && password.equals(adminPassword)) {
                System.out.println("Login Successful!");
                System.out.println(" ");
                adminDashboard();
            } else {
                System.out.println("Incorrect Username or Password. Try Again! :(");
            }

    }

    static void adminDashboard() {

        while (true) {
            System.out.println("~~~~~~WELCOME TO ADMIN DASHBOARD~~~~~~!");
            System.out.println("1. Create Users");
            System.out.println("2. VIew all Accounts ");
            System.out.println("3. Remove Accounts");
            System.out.println("4. View Total Bank Balance");
            System.out.println("5. Logout");


            int adminDashboard = input.nextInt();

            switch (adminDashboard) {
                case 1:
                    createUser();
                    break;

                case 2:
                    viewAccounts();
                    break;

                case 3:
                    removeAccounts();
                    break;

                case 4:
                    viewTotalBankBalance();
                    break;

                case 5:
                    if (logoutAdmin()) {
                    return;
                }
                break;

                default:
                    System.out.println("Invalid Input. Try Again!");
            }
        }
    }


    static void createUser() {
        while (true) {

            input.nextLine();
            System.out.println("Enter username: ");
            String username = input.nextLine();

            if (Users.containsKey(username)) {
                System.out.println("Username already exists. Try Again!");
            }
            else {
                System.out.println("Enter password: ");
                String password = input.nextLine();

                String accountNumber = "KITTY" + accountCounter++;

                double balance = 0.0;

                User user1 = new User(username, password, accountNumber, balance);

                Users.put(username, user1);
                System.out.println("Username and Password added successfully!");
                System.out.println(" ");
                System.out.println("ACCOUNT DETAILS: ");
                System.out.println("Username: " + username);
                System.out.println("Password: " + password);
                System.out.println("Account Number: " + accountNumber);
                System.out.println("Balance: " + balance);
                System.out.println(" ");

              saveUserToFile();

                break;
            }
        }
    }

    static void viewAccounts() {
        if (Users.isEmpty()) {
            System.out.println("No users found.");
        } else {
            System.out.println(" ");
            System.out.println("~~~~~~ALL ACCOUNTS~~~~~~");


            for (User user : Users.values()) {

                System.out.println("Username: " + user.getUsername());
                System.out.println("Password: " + user.getPassword());
                System.out.println("Account Number: " + user.getAccountNumber());
                System.out.println("Total Balance: " + user.getBalance());
                System.out.println(" ");

            }
        }
    }



    static void removeAccounts() {
        if (Users.isEmpty()) {
            System.out.println("No users found.");
        } else {
            System.out.println(" ");
            System.out.println("~~~~~~LIST OF ALL ACCOUNTS~~~~~~");
            for (String username : Users.keySet()) {
                System.out.println(username);
            }
            input.nextLine();
            System.out.println("Enter the username you want to remove: ");
            String name = input.nextLine();

            if (Users.containsKey(name)) {
                Users.remove(name);
                System.out.println("User " + " '" + name + "' " + " successfully deleted.");
                System.out.println(" ");

                saveUserToFile();
            } else {
                System.out.println("Error deleting the user.");
            }

        }
    }

    static void viewTotalBankBalance() {
        double sum = 0.0;
        for (User users : Users.values()) {
            sum += users.getBalance();

        }
        System.out.println("Total Bank Balance: " + sum);
        System.out.println(" ");
    }

    static boolean  logoutAdmin() {

            input.nextLine();
            System.out.println("Are you sure you want to logout (yes/no)? ");
            String choice = input.nextLine();

            if (choice.equalsIgnoreCase("yes")) {
                System.out.println("Thank you for using Kitty Banking! ^^");
                System.out.println("Logging Out...");
                System.out.println(" ");
                return true;

            } else if (choice.equalsIgnoreCase("no")) {
                System.out.println("Logout cancelled. Staying on the current page.");
                System.out.println();
                return false;

            } else {
                System.out.println("Invalid Input. ");
                System.out.println(" ");
                return logoutAdmin();
            }
        }


    static void userLogin() {
        System.out.println("~~~~~~USER LOGIN PAGE~~~~~~");

            if (Users.isEmpty()) {
                System.out.println("No user found. Please create an account first.");
                System.out.println(" ");
                return;
            }

            input.nextLine();
            System.out.println("Enter your username: ");
            String un = input.nextLine();

            System.out.println("Enter your password: ");
            String pd = input.nextLine();

            boolean found = false;

            for (User user : Users.values()) {
                if ((un.equals(user.getUsername())) && (pd.equals(user.getPassword()))) {
                    System.out.println("Login Successful!");
                    System.out.println(" ");

                    loadUserTransaction(user);
                    userDashboard( user);
                    found = true;
                    break;
                }

            }
            if (!found) {
                System.out.println("Incorrect Username or Password. Try Again. :(");
                System.out.println(" ");
                return;

            }

        }


    static void userDashboard(User user){
        while (true) {
            System.out.println("~~~~~~USER DASHBOARD~~~~~~");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Logout");

            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    depositMoney(user);
                    break;

                case 2:
                    withdrawMoney(user);
                    break;

                case 3:
                    checkBalance(user);
                    break;

                case 4:
                    transactionHistory(user);
                    break;

                case 5:
                    if (logOutUser(user)){
                        return;
                    }
                    break;

                default:
                    System.out.println("Invalid Input. Try Again. :(");
                    break;
            }
        }
    }

    static void depositMoney(User user) {

                System.out.println("Current Balance: " + user.getBalance());

                System.out.println("Enter the amount you want to deposit: ");
                double deposit = input.nextDouble();

                if (deposit <= 0) {
                    System.out.println("Invalid Amount. Try Again. :(");
                    System.out.println(" ");
                }
                else {
                    user.setBalance(user.getBalance() + deposit);
                    user.getTransactionHistory().add(LocalDateTime.now()+ " | "+"Deposited Amount: "+deposit +" | "+ "New Balance: "+user.getBalance()+ " | ");

                    saveUserTransaction(user, LocalDateTime.now()+ " | "+"Deposited Amount: "+deposit +" | "+ "New Balance: "+user.getBalance()+ " | ");

                    System.out.println("Updated Balance: " + user.getBalance());
                    System.out.println(" ");

                    saveUserToFile();


                }
    }

    static void withdrawMoney(User user) {
        while (true) {
            System.out.println("Current Balance: " + user.getBalance());

            System.out.println("Enter the amount you want to withdraw: ");
            double withdraw = input.nextDouble();
            input.nextLine();

            if (withdraw > user.getBalance()) {
                System.out.println("Insufficient Amount :(");
                System.out.println(" ");

            } else if (withdraw <= 0) {
                System.out.println("Invalid input. :(");
                System.out.println(" ");

            } else {
                user.setBalance(user.getBalance() - withdraw);
                user.getTransactionHistory().add(LocalDateTime.now() + " | Withdrawn Amount: " + withdraw + " | New Balance: " + user.getBalance()+ " | ");

                saveUserTransaction(user, LocalDateTime.now() + " | Withdrawn Amount: " + withdraw + " | New Balance: " + user.getBalance()+ " | ");

                System.out.println(" Withdrawal Successful! ^^");
                System.out.println("New Balance: " + user.getBalance());
                System.out.println(" ");

                saveUserToFile();

                return;
            }
        }
    }


    static void checkBalance(User user){
        System.out.println("~~~~~~CHECKING BALANCE~~~~~~");
        System.out.println("Your total balance is: "+ user.getBalance());
        System.out.println(" ");
        return;
    }

    static void transactionHistory(User user){
        System.out.println("~~~~~~TRANSACTION HISTORY~~~~~~");
        System.out.println(" ");

        System.out.println("Transaction History for "+user.getUsername()+" : ");
        int i=1;
        if (user.getTransactionHistory().isEmpty()){
            System.out.println("No transaction found");
        }
        else {
            for (String transaction : user.getTransactionHistory()) {
                System.out.println(i++ + ". "+transaction);
            }
            System.out.println(" ");
            return;
        }

    }

    static boolean logOutUser(User user) {

            input.nextLine();
            System.out.println("Are you sure you want to logout (yes/no) ?");
            String choice = input.nextLine();

            if (choice.equalsIgnoreCase("yes")) {
                System.out.println("Thank you for using Kitty Banking! ^^");
                System.out.println("Logging Out...");
                System.out.println(" ");
                return true;


            } else if (choice.equalsIgnoreCase("no")) {
                System.out.println("Logout cancelled. Staying on the current page.");
                System.out.println(" ");
                return false;

            }
            else {
                System.out.println("Invalid Input. Try Again. :( ");
                System.out.println(" ");
                return logOutUser(user);


            }
        }


    static void signUp() {
        System.out.println("Sign Up Page");
        System.out.println("1. Create new account");
        System.out.println("2. Exit");

        int sign = input.nextInt();
        input.nextLine();
        switch (sign) {
            case 1:
                createAccount();
                break;

            case 2:
                System.out.println("Thank you for using Kitty Banking.");
                System.out.println("Exiting...");
                return;

            default:
                System.out.println("Invalid Input. Try Again.");
                break;

        }
    }

    static void createAccount() {
        System.out.println("~~~~~~REGISTER YOUR ACCOUNT~~~~~~");
        System.out.println(" ");

        String username;
        while (true) {
            System.out.println("Enter username: ");
             username = input.nextLine();

            if (Users.containsKey(username.toLowerCase())) {
                System.out.println("Username already exists. :(");
            } else {
                break;
            }
        }

        String password;
        while (true) {

            System.out.println("Enter password: ");
             password = input.nextLine();

            System.out.println("Re-enter password: ");
            String rePassword = input.nextLine();

            if (rePassword.equals(password)){
                System.out.println("✅");
                break;
            }
            else {
                System.out.println("Password didn't match. Try Again.");
            }
        }


        String accountNumber;
        do {
            accountNumber = "KITTY" + accountCounter++;
        } while (Users.containsKey(accountNumber));

        double bal = 0.0; // initial balance

        User user1 = new User(username, password, accountNumber, bal);

        Users.put(username.toLowerCase(),user1 );

        System.out.println(" ");
        System.out.println("Account Created Successfully");
        System.out.println("Username: "+user1.getUsername());
        System.out.println("Password: "+user1.getPassword());
        System.out.println("Account Number: "+user1.getAccountNumber());
        System.out.println("Balance: "+ user1.getBalance());
        System.out.println(" ");
    }


    static void loadAllUsersFromFile(){
        try (BufferedReader reader = new BufferedReader(new FileReader("users.txt"))) {
            String line;
            while((line = reader.readLine()) != null){

                String[] parts = line.split(", ");
                if (parts.length == 4){
                    String username = parts[0];
                    String password = parts[1];
                    String accountNumber = parts[2];
                    double balance = Double.parseDouble(parts[3]);

                    User user = new User(username, password, accountNumber, balance);
                    Users.put(username, user);
                }
            }
        } catch (Exception e) {
            System.out.println("No previous user data found. Starting fresh.");
        }
    }

    static void saveUserToFile(){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("users.txt"))) {
            for(User user: Users.values()){
                String line = user.getUsername() + ", " + user.getPassword() + ", " +
                        user.getAccountNumber() + ", " + user.getBalance();
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error! Could not save user data :(");
        }
    }

    static void saveUserTransaction(User user, String transaction){
        String filename = user.getUsername()+ "_transaction.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true))) {
            writer.write(transaction);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error! Could not save transaction for "+ filename);
        }
    }

    static void loadUserTransaction(User user){
        String filename = user.getUsername()+ "_transaction.txt";
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while((line = reader.readLine()) != null){
                user.getTransactionHistory().add(line);
            }
        } catch (IOException e) {
            System.out.println("No previous transactions found for " + user.getUsername());
        }
    }


}