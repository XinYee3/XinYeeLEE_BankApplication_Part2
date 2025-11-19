package com.imt.mines.bank.bdd;

import static org.junit.Assert.assertEquals;
import bankAccountApp.BankAccount;   // adjust import if your BankAccount is in another package
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class BankAccountBasicSteps {
	private BankAccount account;
    private int observedBalance;

    @Given("I have a new bank account")
    public void i_have_a_new_bank_account() {
        // Use the default constructor which initializes balance to 0
        account = new BankAccount();
    }

    @When("I check its balance")
    public void i_check_its_balance() {
        // Read the balance (casting double to int for this specific scenario requirement)
        observedBalance = (int) account.getBalance();
    }

    @Then("the balance should be {int}")
    public void the_balance_should_be(Integer expected) {
        // Assert that observedBalance equals expected
        assertEquals(expected.intValue(), observedBalance);
    }
}