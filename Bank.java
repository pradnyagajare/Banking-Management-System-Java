import java.util.ArrayList;

public class Bank {

    private ArrayList<Account> accounts =
            new ArrayList<>();

    public void createAccount(Account account) {

        accounts.add(account);
    }

    public Account searchAccount(int accNo) {

        for(Account acc : accounts) {

            if(acc.getAccountNo() == accNo) {

                return acc;
            }
        }

        return null;
    }

    public boolean deleteAccount(int accNo) {

        Account acc = searchAccount(accNo);

        if(acc != null) {

            accounts.remove(acc);

            return true;
        }

        return false;
    }

    public ArrayList<Account> getAccounts() {

        return accounts;
    }
}