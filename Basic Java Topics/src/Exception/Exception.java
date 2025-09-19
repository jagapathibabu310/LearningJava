package Exception;

public class Exception
{
//    What is an Exception?
//         An exception is an unexpected event that disrupts the normal flow of your program.
//
//          ➡️ Example: Dividing by zero, accessing an invalid index, or file not found.


//      try - Code that may throw an exception
//      catch	- Handles the exception
//      finally - Code that runs always (cleanup etc.)
//      throw	- To throw an exception manually
//      throws	- To declare an exception in method signature

//    Types of Exceptions:
//      1. Checked Exceptions: Checked at compile-time
//              Must be either caught or declared using throws
//              ✅ Example: IOException, SQLException
//                          public void readFile() throws IOException {
//                          FileReader file = new FileReader("file.txt");}

//    2. Unchecked Exceptions (Runtime Exceptions): Checked at runtime only
//          You can handle them, but not forced to
//          ✅ Example: NullPointerException, ArrayIndexOutOfBoundsException

//                        int[] arr = new int[3];
//                        System.out.println(arr[5]); // Throws ArrayIndexOutOfBoundsException

//    3. Errors
//          Serious problems that your app usually can't recover from
//          ✅ Example: OutOfMemoryError, StackOverflowError

//    1. Local Exception Handling
//         exceptions close to where they occur, usually inside the same method or class.
//      💡 Use Case:
//                  For specific logic like file reading, DB call, API response.
//                  When you want to handle differently based on location or logic.

//    🔸 2. Global Exception Handling is
//          A centralized way to handle exceptions across the entire application — especially useful
//          in Spring Boot REST APIs.
//
//      ✅ In Spring Boot:
//              You create a @ControllerAdvice class to catch exceptions globally.
//    💡 Use Case:
//          Clean code, avoid repeating try-catch everywhere.
//          Best for REST APIs to send consistent error responses.

}
