package ejercicios.ejercicio2;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class ManagementAgency {
    private String managementAgency;
    private final Map<String, Account> accounts = new HashMap();

    public ManagementAgency(String managementAgency) {
        this.managementAgency = managementAgency;
    }
    public void addAccount(Account account) {
        accounts.put(account.getIban(), account);
    }
    public void changeVipState(String iban) {
        Account account = accounts.get(iban);
        if (account == null)
            return;
        if (account.isVipCurrentAccount())
            account.setVipCurrentAccount(false);
        else
            account.setVipCurrentAccount(true);
    }
    public void deleteAccount (String iban) {
        accounts.remove(iban);
    }
    public List<Account> getAccounts() {
        return (List<Account>) accounts.values();
    }
    public Account getAccountByIBAN (String iban) {
        return accounts.get(iban);
    }
    public void printLastNameOfVIPAccount() {
        accounts.values().stream().
                filter(Account::isVipCurrentAccount).
                map(Account::getLast_name).
                sorted().
                forEach(System.out::println);
    }
    public Set<Account> getAccountsFromABank(String bankName) {
        return accounts.values().stream().
                filter(account -> account.getBankName().equalsIgnoreCase(bankName)).
                collect(Collectors.toSet());
    }
    public long getNumberOfAccountsFromABank (String bankName) {
        return getAccountsFromABank(bankName).stream().
                filter(Account::isVipCurrentAccount).
                count();
    }







}
