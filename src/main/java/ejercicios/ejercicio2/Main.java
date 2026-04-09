package ejercicios.ejercicio2;


import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        //lectura fichero json
        Gson gson = new Gson();
        Type tipoLista = new TypeToken<List<Account>>(){}.getType();
        List<Account> accounts = gson.fromJson(new FileReader("ficheros/accounts.json"), tipoLista);
        System.out.printf("Nº cuentas leídas desde el fichero: %d%n", accounts.size());
        System.out.println("========================================");
        //creamos un objeto gestoría
        ManagementAgency mAgency = new ManagementAgency("Gestoría");
        //añddimos las cuentas a la gestoría
        for (Account account : accounts)
            mAgency.addAccount(account);
        List<Account> accounts1 = mAgency.getAccounts(); //refactorizado
        int size = accounts1.size();  //refactorizado
        System.out.printf("Nº cuentas añadidas a la gestoría: %d%n", size);
        int posicionAleatoria = new Random().nextInt(size);
        System.out.printf("Cuenta nº %d%n", posicionAleatoria);
        System.out.printf("Cuenta nº %s%n", accounts1.get(posicionAleatoria));
        System.out.println("========================================");
        //obtener una cuenta dada el iban
        Account account = mAgency.getAccountByIBAN("AZ39 BTBW SGUR F2AW CELH LM7W H2VA");
        System.out.printf("Cuenta con iban %s%n", "AZ39 BTBW SGUR F2AW CELH LM7W H2VA");
        System.out.println(account);
        account = mAgency.getAccountByIBAN("iban falso");
        System.out.printf("Cuenta con iban falso: %s%n", account);
        account = mAgency.getAccountByIBAN(null);
        System.out.printf("Cuenta con iban null: %s%n", account);
        System.out.println("========================================");
        //mostrando apellidos de cuentas VIP
        mAgency.printLastNameOfVIPAccount();
        System.out.println("========================================");
        //obteniendo lista de cuentas de un banco
        String banco = "Raiffeisenbank Oberland-Reutte eGen";
        mAgency.getAccountsFromABank(banco).forEach(System.out::println);
        banco = "banco no existente";
        System.out.println("No existe el banco");
        mAgency.getAccountsFromABank(banco).forEach(System.out::println);
        banco = null;System.out.println("referencia banco null");
        mAgency.getAccountsFromABank(banco).forEach(System.out::println);
        System.out.println("======================================");
        banco = "COLUMBIA STATE BANK";
        System.out.printf("Nº cuentas VIP del banco %s: %d%n", banco,
                mAgency.getNumberOfAccountsVIPFromABank(banco));



    }
}
