package client;

import proxy.EBank;
import proxy.EBankService;
import proxy.BankAccount;

import java.util.List;

public class ClientWS {

    public static void main(String[] args) {

        // Création du proxy pour communiquer avec le Web Service
        EBankService middleware = new EBank().getEBankServicePort();

        // 1. Conversion Euro vers DH
        System.out.println("===== Conversion Euro vers DH =====");
        System.out.println(middleware.convertEuroToDH(6500));

        // 2. Récupération d'un compte bancaire
        System.out.println("===== Récupération d'un compte =====");

        BankAccount bankAccount = middleware.getAccount(1);

        System.out.println(bankAccount.getAccountId());
        System.out.println(bankAccount.getBalance());
        System.out.println(bankAccount.getCreatedAt());

        // 3. Récupération de la liste des comptes
        System.out.println("===== Liste des comptes =====");

        List<BankAccount> accounts = middleware.accountList();

        accounts.forEach(acc -> {
            System.out.println("---------------");
            System.out.println(acc.getAccountId());
            System.out.println(acc.getBalance());
            System.out.println(acc.getCreatedAt());
        });
    }
}