import java.util.ArrayList;
import java.util.List;

public class User {
    private String username;
    private String password;
    private String accountNumber;
    private double balance;
    private List<String> history ;

    User(String username, String password, String accountNumber, double balance) {
        this.username=username;
        this.password=password;
        this.accountNumber=accountNumber;
        this.balance=balance;
        this.history = new ArrayList<>();
    }

    public String getUsername(){

        return username;
    }

    public String getPassword(){

        return password;
    }

    public String getAccountNumber(){

        return accountNumber;
    }

    public double getBalance(){

        return balance;
    }

    public List<String> getTransactionHistory(){
        return history;
    }

    public void setBalance(double balance){
        this.balance=balance;
    }
}
