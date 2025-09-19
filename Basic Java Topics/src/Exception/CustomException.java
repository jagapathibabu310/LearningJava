package Exception;

public class CustomException
{
//     What is a Custom Exception?
//          A custom exception is a user-defined class that extends Exception (for checked) or
//          RuntimeException (for unchecked), used when you want to throw specific, meaningful errors in your application.

//    Real-Time Example: Bank Application
//    🔸Use Case:
//                You want to withdraw money from a bank account, but if the balance is not enough,
//                 you want to throw a custom exception.

//    📌 Why Use Custom Exceptions?
//              More readable and maintainable
//              Clear understanding of what went wrong
//              Makes error handling domain-specific


//    ✅ Step-by-Step Implementation
//          1. Create a Custom Exception:

//      class InsufficientBalanceException extends Exception {
//          public InsufficientBalanceException(String message) {
//              super(message);
//              }
//           }

//    2. Bank Class with Withdrawal Logic:

//    class BankAccount {
//        private double balance = 1000;
//
//        public void withdraw(double amount) throws InsufficientBalanceException {
//            if (amount > balance) {
//                throw new InsufficientBalanceException("Not enough balance to withdraw " + amount);
//            }
//            balance -= amount;
//            System.out.println("Withdrawn: " + amount + ", Remaining Balance: " + balance);
//        }
//    }

//    3. Call the Method and Handle the Exception

//    public class BankApp {
//        public static void main(String[] args) {
//            BankAccount account = new BankAccount();
//
//            try {
//                account.withdraw(1500);
//            } catch (InsufficientBalanceException e) {
//                System.out.println("Exception Caught: " + e.getMessage());
//            }
//        }
//    }

}
