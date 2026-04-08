package ejercicios.ejercicio2;

import java.util.Objects;

public class Account {
    private String first_name;
    private String last_name;
    private final String iban;
    private String bankName;
    private boolean vipCurrentAccount;

    public Account(String first_name, String last_name, String iban, String bankName, boolean vipCurrentAccount) {
        this.first_name = first_name;
        this.last_name = last_name;
        this.iban = iban;
        this.bankName = bankName;
        this.vipCurrentAccount = vipCurrentAccount;
    }

    public String getFirst_name() {
        return first_name;
    }

    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }

    public String getLast_name() {
        return last_name;
    }

    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }

    public String getIban() {
        return iban;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public boolean isVipCurrentAccount() {
        return vipCurrentAccount;
    }

    public void setVipCurrentAccount(boolean vipCurrentAccount) {
        this.vipCurrentAccount = vipCurrentAccount;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Account account = (Account) o;
        return Objects.equals(iban.toLowerCase(), account.iban.toLowerCase());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(iban);
    }

    @Override
    public String toString() {
        return String.format("%s,%s,%s,%s,%b",
                first_name, last_name, iban, bankName, vipCurrentAccount);
    }
}
