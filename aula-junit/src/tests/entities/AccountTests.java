package tests.entities;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import entities.Account;

public class AccountTests {

    @Test
    public void depositShouldIncreaseBalanceWhenPositiveAmount() {

        double amount = 200.0;
        double expectedValue = 200.0;
        Account account = new Account(1L, 0.0);

        account.deposit(amount);

        Assertions.assertEquals(expectedValue, account.getBalance());

    }
}
