package bankAccountApp;

import static org.junit.Assert.*;
import org.junit.Test;

public class BankAccountTest {
	// 1. Happy Path: Valid Deposit
    @Test
    public void testDepositHappyPath() {
        // Setup: Create an account with $100 and a $1000 limit
        BankAccount account = new BankAccount(100.0, 1000.0, "2025-01-01", null);
        
        // Action: Deposit $50
        account.depositMoney(50.0);
        
        // Assertion: Balance should be $150
        // The 0.001 is the "delta" (margin of error) for double comparison
        assertEquals(150.0, account.getBalance(), 0.001); 
    }

    // 2. Edge Case: Withdraw more than balance
    @Test
    public void testWithdrawInsufficientFunds() {
        // Setup: Account has $100
        BankAccount account = new BankAccount(100.0, 1000.0, "2025-01-01", null);
        
        // Action: Try to withdraw $200
        boolean result = account.withdrawMoney(200.0);
        
        // Assertion: The method should return false (failure)
        assertFalse("Withdrawal should fail when amount exceeds balance", result);
        
        // Assertion: Balance should remain $100
        assertEquals(100.0, account.getBalance(), 0.001);
    }
    
    // 3. Edge Case: Negative Deposit (Testing existing logic)
    @Test
    public void testDepositNegativeAmount() {
    	BankAccount account = new BankAccount(100.0, 1000.0, "2025-01-01", null);
    	
    	// Action: Try to deposit -$50
    	account.depositMoney(-50.0);
    	
    	// Assertion: The code currently ignores negative deposits, so balance should stay 100.
    	assertEquals(100.0, account.getBalance(), 0.001);
    }
}
