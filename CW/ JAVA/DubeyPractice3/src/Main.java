CO6 - IMP QUESTION ANSWER JAVA

03 December 2025
        20:30

// File: ArithmeticExceptionDemo.java
        package co6.exceptions;

/** Handling an unchecked ArithmeticException. */
public class ArithmeticExceptionDemo {

    public static void main(String[] args) {
        try {
            int numerator = 10;
            int denominator = 0;
            // Intentionally throw an unchecked exception
            int result = numerator / denominator;
            System.out.println("Result: " + result); // This line is skipped
        } catch (ArithmeticException e) {
            // Exception is caught and handled here
            System.out.println("Caught Exception: Cannot perform division by zero.");
            System.out.println("Error details: " + e.getMessage());
        }
        System.out.println("Program continues execution after handling the exception.");
    }
}



// File: ExceptionHierarchy.java
package co6.exceptions;

/** Catching a parent exception (RuntimeException) to handle multiple unchecked child exceptions. */
public class ExceptionHierarchy {

    public static void main(String[] args) {
        try {
            int scenario = 1;
            if (scenario == 1) {
                String s = null;
                s.length(); // Throws NullPointerException (Child of RuntimeException)
            } else if (scenario == 2) {
                int[] arr = new int[5];
                arr[10] = 1; // Throws ArrayIndexOutOfBoundsException (Child of RuntimeException)
            }
        } catch (RuntimeException e) {
            // Catching the parent class handles both NullPointerException and AIOOBE
            System.out.println("Caught a RuntimeException (Parent): " + e.getClass().getName());
        }
    }
}




// File: CheckedVsUnchecked.java
package co6.exceptions;
import java.io.FileReader;
import java.io.FileNotFoundException;

/** Demonstrating the difference between Checked (must handle) and Unchecked (optional handle) exceptions. */
public class CheckedVsUnchecked {

    // Checked Exception: Throws FileNotFoundException (must be handled or declared)
    public static void checkedMethod() throws FileNotFoundException {
        System.out.println("--- DEMO CHECKED ---");
        // Compiler forces us to handle this!
        new FileReader("non_existent_file.txt");
        System.out.println("File loaded successfully.");
    }

    // Unchecked Exception: Throws NumberFormatException (does not require handling/declaration)
    public static void uncheckedMethod() {
        System.out.println("--- DEMO UNCHECKED ---");
        // This is not handled, but the compiler doesn't complain
        int x = Integer.parseInt("abc");
        System.out.println("Parsed number: " + x);
    }

    public static void main(String[] args) {
        // 1. Handling the CHECKED Exception
        try {
            checkedMethod();
        } catch (FileNotFoundException e) {
            System.out.println("CHECKED Exception Caught: " + e.getMessage());
        }

        // 2. Handling the UNCHECKED Exception
        try {
            uncheckedMethod();
        } catch (NumberFormatException e) {
            System.out.println("UNCHECKED Exception Caught: " + e.getMessage());
        }
    }
}




// File: FinallyDemo.java
package co6.exceptions;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/** Using the finally block for crucial cleanup operations like closing resources. */
public class FinallyDemo {

    public static void main(String[] args) {
        BufferedReader reader = null; // Resource declared outside try so finally can access it

        try {
            System.out.println("Entering try block...");
            reader = new BufferedReader(new FileReader("dummy_file.txt"));
            // Simulate an exception occurring mid-process
            int result = 10 / 0;
            System.out.println("This line is skipped.");
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
            // Even if we put 'return' here, finally will still execute!
        } catch (IOException e) {
            System.out.println("Caught IOException: " + e.getMessage());
        } finally {
            // The finally block is GUARANTEED to execute, regardless of whether an exception occurred
            System.out.println("Entering finally block (Cleanup)...");
            if (reader != null) {
                try {
                    reader.close(); // Crucial resource cleanup
                    System.out.println("Resource (BufferedReader) closed successfully.");
                } catch (IOException e) {
                    System.err.println("Error closing resource: " + e.getMessage());
                }
            }
        }
        System.out.println("Program completed.");
    }
}




// File: ThrowsDemo.java
package co6.exceptions;
import java.io.IOException;

/** Method declares a checked exception using 'throws', and the caller handles it. */
public class ThrowsDemo {

    // Declares that this method might throw a checked exception (IOException)
    public static void riskyFileOperation(int status) throws IOException {
        System.out.println("Attempting risky operation...");
        if (status != 200) {
            // Throw the checked exception
            throw new IOException("File system is busy (Status: " + status + ")");
        }
        System.out.println("Risky operation successful.");
    }

    public static void main(String[] args) {
        try {
            riskyFileOperation(503); // Fails
            riskyFileOperation(200); // Succeeds
        } catch (IOException e) {
            // The calling method handles the exception declared by 'throws'
            System.out.println("Caller Handled Exception: " + e.getMessage());
        }
    }
}





// File: ThrowDemo.java
package co6.exceptions;

/** Using the 'throw' keyword to manually create and throw an exception. */
public class ThrowDemo {

    public static void validateAge(int age) {
        if (age < 18) {
            // Manually create and throw an unchecked exception
            throw new IllegalArgumentException("Age must be 18 or older to proceed. Given: " + age);
        }
        System.out.println("Age validated successfully.");
    }

    public static void main(String[] args) {
        try {
            validateAge(20);
            validateAge(16); // Will throw the exception
        } catch (IllegalArgumentException e) {
            // Unchecked exception is caught and the program continues
            System.out.println("Caught Manual Exception: " + e.getMessage());
        }
    }
}





// File: MultipleCatch.java
package co6.exceptions;
import java.util.Random;

/** Demonstrating multiple catch blocks for specific error handling. */
public class MultipleCatch {

    public static void main(String[] args) {
        try {
            int scenario = new Random().nextInt(3); // 0, 1, or 2
            System.out.println("Executing scenario " + scenario);

            if (scenario == 0) {
                int result = 10 / 0; // ArithmeticException
            } else if (scenario == 1) {
                int[] arr = new int[5];
                arr[10] = 1; // ArrayIndexOutOfBoundsException
            } else {
                String s = null;
                s.length(); // NullPointerException
            }
        } catch (ArithmeticException e) {
            // Handle division by zero specifically
            System.err.println("Caught Arithmetic Error: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            // Handle array errors specifically
            System.err.println("Caught Array Index Error: " + e.getMessage());
        } catch (RuntimeException e) {
            // Catch any other RuntimeException (like NullPointerException)
            System.err.println("Caught General Runtime Error: " + e.getClass().getName());
        }
    }
}




Q76: Use a finally block to close resources used inside the try block.
This question is addressed in Q72 (FinallyDemo.java), showing the proper pattern for resource cleanup using a finally block when using pre-Java 7 I/O.



// File: NegativeAmountException.java
package co6.custom_exceptions;

/** Custom Checked Exception for financial validation. */
public class NegativeAmountException extends Exception {
    public NegativeAmountException(String message) {
        super(message);
    }
}

// File: CustomExceptionDemo.java
package co6.custom_exceptions;

/** Using the custom exception in a method. */
public class CustomExceptionDemo {

    public static void deposit(double amount) throws NegativeAmountException {
        if (amount < 0) {
            // Throw the custom checked exception
            throw new NegativeAmountException("Deposit amount cannot be negative: " + amount);
        }
        System.out.println("Deposit of " + amount + " successful.");
    }

    public static void main(String[] args) {
        try {
            deposit(100.0);
            deposit(-50.0); // Throws exception, jumps to catch
        } catch (NegativeAmountException e) {
            System.out.println("Custom Error Caught: " + e.getMessage());
        }
    }
}




// File: InvalidPasswordException.java
package co6.custom_exceptions;

/** Custom Checked Exception for login failure. */
public class InvalidPasswordException extends Exception {
    public InvalidPasswordException(String message) {
        super(message);
    }
}

// File: LoginCustomException.java
package co6.custom_exceptions;

/** Implementing a login method that throws the custom exception. */
public class LoginCustomException {

    public static void login(String username, String password) throws InvalidPasswordException {
        // Simple validation logic
        if (!username.equals("admin") || !password.equals("secure_123")) {
            throw new InvalidPasswordException("Invalid username or password.");
        }
        System.out.println("Login successful for " + username);
    }

    public static void main(String[] args) {
        try {
            login("admin", "wrong_pass");
        } catch (InvalidPasswordException e) {
            System.out.println("Login Failed: " + e.getMessage());
        }
    }
}




Q79: Convert a procedural validation program into one that uses custom exceptions.
This question is essentially answered by Q77 (NegativeAmountException.java) and Q78 (InvalidPasswordException.java), where the procedural validation logic (if (condition) return false;) is replaced by the OOP pattern (if (condition) throw new CustomException();).



// File: ExceptionHierarchyCustom.java
        package co6.custom_exceptions;

/** Custom exception hierarchy using inheritance. */
public class ExceptionHierarchyCustom {

    // Base Exception for all application errors
    public static class AppException extends Exception {
        public AppException(String message) { super(message); }
    }

    // Intermediate Exception for input issues
    public static class InputException extends AppException {
        public InputException(String message) { super(message); }
    }

    // Specific Exception for age validation
    public static class AgeException extends InputException {
        public AgeException(String message) { super(message); }
    }

    public static void processUser(int age) throws AppException {
        if (age < 0 || age > 120) {
            throw new AgeException("Invalid age value: " + age);
        }
        System.out.println("User age processed.");
    }

    public static void main(String[] args) {
        try {
            processUser(-5);
        } catch (AgeException e) {
            System.out.println("Caught Specific (AgeException): " + e.getMessage());
        } catch (AppException e) {
            System.out.println("Caught General (AppException): " + e.getMessage());
        }
    }
}




// File: FileByteRead.java
package co6.file_io;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/** Reading a file using byte stream (FileInputStream). */
public class FileByteRead {

    public static void main(String[] args) {
        String fileName = "byte_stream.txt";
        // Setup: Write some data first
        try (FileOutputStream fos = new FileOutputStream(fileName)) {
            fos.write("Byte stream test data.".getBytes());
        } catch (IOException e) { /* ignore setup error */ }

        // Reading using FileInputStream
        try (FileInputStream fis = new FileInputStream(fileName)) {
            int byteData;
            System.out.print("File Content (Byte Stream): ");
            while ((byteData = fis.read()) != -1) { // Reads one byte at a time
                System.out.print((char) byteData);
            }
            System.out.println();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}





// File: FileByteWrite.java
package co6.file_io;
import java.io.FileOutputStream;
import java.io.IOException;

/** Writing raw data to a file using byte stream (FileOutputStream). */
public class FileByteWrite {

    public static void main(String[] args) {
        String fileName = "raw_output.dat";
        String data = "Writing raw data for byte stream demonstration.";

        // Writing using FileOutputStream
        try (FileOutputStream fos = new FileOutputStream(fileName)) {
            // Writes the byte representation of the string
            fos.write(data.getBytes());
            System.out.println("Data successfully written to " + fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}




// File: FileCopyChar.java
package co6.file_io;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/** Copying text using character streams (FileReader and FileWriter). */
public class FileCopyChar {

    public static void main(String[] args) {
        String sourceFile = "source_char.txt";
        String destFile = "destination_char.txt";

        // Setup: Create source file
        try (FileWriter fw = new FileWriter(sourceFile)) {
            fw.write("This text will be copied using character streams.");
        } catch (IOException e) { /* ignore setup error */ }

        // Copy using FileReader and FileWriter
        try (FileReader fr = new FileReader(sourceFile);
             FileWriter fw = new FileWriter(destFile)) {

            int charData;
            while ((charData = fr.read()) != -1) { // Reads one character at a time
                fw.write(charData);
            }
            System.out.println("Text copied from " + sourceFile + " to " + destFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}





// File: FileBuffering.java
package co6.file_io;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/** Using BufferedReader and BufferedWriter for efficient I/O operations. */
public class FileBuffering {

    public static void main(String[] args) {
        String fileName = "buffered_data.txt";

        // Writing with BufferedWriter
        try (FileWriter fw = new FileWriter(fileName);
             BufferedWriter bw = new BufferedWriter(fw)) { // Wraps FileWriter
            bw.write("Line 1: High-performance I/O.");
            bw.newLine();
            bw.write("Line 2: Using buffering.");
            System.out.println("Data written using BufferedWriter.");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Reading with BufferedReader
        try (FileReader fr = new FileReader(fileName);
             BufferedReader br = new BufferedReader(fr)) { // Wraps FileReader
            String line;
            System.out.println("\nReading with BufferedReader (line by line):");
            while ((line = br.readLine()) != null) { // Efficiently reads an entire line
                System.out.println("-> " + line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


Q85: Create a program to copy a text file using FileReader & FileWriter.
This question is addressed in Q83 (FileCopyChar.java).



// File: FileCopyByte.java
        package co6.file_io;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.FileNotFoundException;

/** Copying a binary file (like an image) using byte streams. */
public class FileCopyByte {

    public static void main(String[] args) {
        String sourceFile = "dummy_input.bin"; // Placeholder file
        String destFile = "copied_output.bin";

        // Setup a dummy file
        try (FileOutputStream fos = new FileOutputStream(sourceFile)) {
            fos.write(new byte[]{1, 2, 3, 4, 5});
        } catch (IOException e) { /* ignore setup error */ }


        try (FileInputStream fis = new FileInputStream(sourceFile);
             FileOutputStream fos = new FileOutputStream(destFile)) {

            byte[] buffer = new byte[1024]; // Use a buffer for faster reading
            int bytesRead;

            // Read bytes into buffer and write buffer out
            while ((bytesRead = fis.read(buffer)) > 0) {
                fos.write(buffer, 0, bytesRead);
            }
            System.out.println("Binary file copied from " + sourceFile + " to " + destFile);
        } catch (FileNotFoundException e) {
            System.out.println("Error: Source file not found. " + e.getMessage());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}




Q87: Apply buffering to speed up reading a large file.
This question is addressed in Q84 (FileBuffering.java).



// File: MenuFileOps.java
        package co6.file_io;
import java.io.*;
        import java.util.Scanner;

/** Menu-driven application for file operations. */
public class MenuFileOps {

    private static final String FILE_NAME = "menu_file.txt";

    public static void appendToFile(Scanner scanner) throws IOException {
        System.out.print("Enter text to append: ");
        String text = scanner.nextLine();
        // FileWriter with 'true' appends instead of overwriting
        try (FileWriter fw = new FileWriter(FILE_NAME, true);
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write(text);
            bw.newLine();
            System.out.println("Text appended successfully.");
        }
    }

    public static void readFromFile() throws IOException {
        try (FileReader fr = new FileReader(FILE_NAME);
             BufferedReader br = new BufferedReader(fr)) {
            System.out.println("\n--- File Content ---");
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            System.out.println("--------------------");
        }
    }

    public static void deleteFile() {
        File file = new File(FILE_NAME);
        if (file.delete()) {
            System.out.println("File deleted successfully.");
        } else {
            System.out.println("File not found or failed to delete.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = -1;
        try {
            while (choice != 0) {
                System.out.println("\n1. Append | 2. Read | 3. Delete | 0. Exit");
                System.out.print("Choose operation: ");
                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1: appendToFile(scanner); break;
                    case 2: readFromFile(); break;
                    case 3: deleteFile(); break;
                    case 0: System.out.println("Exiting."); break;
                    default: System.out.println("Invalid choice.");
                }
            }
        } catch (Exception e) {
            System.err.println("An error occurred: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}





// File: SerializableStudent.java
package co6.serialization;
import java.io.Serializable;

/** Student class implementing Serializable. */
public class SerializableStudent implements Serializable {
    // Recommended practice: version ID for compatibility checks
    private static final long serialVersionUID = 1L;

    public String name;
    public int rollNo;
    // transient keyword ensures this field is NOT saved during serialization
    transient int secretPin = 999;

    public SerializableStudent(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    @Override
    public String toString() {
        return "Student [Name=" + name + ", Roll=" + rollNo + ", SecretPin (transient)=" + secretPin + "]";
    }
}

// File: SerializationDemo.java
package co6.serialization;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

/** Serialization: Saving the object state to a file. */
public class SerializationDemo {

    public static final String FILE_NAME = "student.ser";

    public static void main(String[] args) {
        SerializableStudent s = new SerializableStudent("Aarav", 42);

        try (FileOutputStream fileOut = new FileOutputStream(FILE_NAME);
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {

            out.writeObject(s);
            System.out.println("Object serialized and saved to " + FILE_NAME);
            System.out.println("Original object state: " + s);
        } catch (IOException i) {
            i.printStackTrace();
        }
    }
}





// File: DeserializationDemo.java
package co6.serialization;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.IOException;

/** Deserialization: Reading the object state back from a file. */
public class DeserializationDemo {

    public static void main(String[] args) {
        SerializableStudent s = null;

        try (FileInputStream fileIn = new FileInputStream(SerializationDemo.FILE_NAME);
             ObjectInputStream in = new ObjectInputStream(fileIn)) {

            // Read object and cast it back to the original class type
            s = (SerializableStudent) in.readObject();
            System.out.println("Object deserialized successfully.");

            // Display details (Note: transient field will be default value, e.g., 0)
            System.out.println("Deserialized object state: " + s);
        } catch (IOException i) {
            System.out.println("Error: Run SerializationDemo first to create " + SerializationDemo.FILE_NAME);
            return;
        } catch (ClassNotFoundException c) {
            System.out.println("SerializableStudent class not found.");
            return;
        }
    }
}





Q91: Modify fields and observe which values are not serialized using transient.
This is demonstrated within Q89 (SerializableStudent.java) where secretPin is marked as transient. When running Q90 (DeserializationDemo.java), the output confirms secretPin is reset to 0 (default value for int), proving it was not serialized.



// File: SerializeList.java
package co6.serialization;
import java.io.*;
        import java.util.ArrayList;
import java.util.List;

/** Serializing a List of objects. */
public class SerializeList {

    public static final String LIST_FILE_NAME = "students_list.ser";

    public static void main(String[] args) {
        // Create a list of SerializableStudent objects (assuming SerializableStudent is available)
        List<SerializableStudent> students = new ArrayList<>();
        students.add(new SerializableStudent("Bhavna", 1));
        students.add(new SerializableStudent("Chirag", 2));

        // 1. Serialization
        try (FileOutputStream fileOut = new FileOutputStream(LIST_FILE_NAME);
             ObjectOutputStream out = new ObjectOutputStream(fileOut)) {

            out.writeObject(students); // Write the entire List object
            System.out.println("List of objects serialized to " + LIST_FILE_NAME);
        } catch (IOException i) {
            i.printStackTrace();
        }

        // 2. Deserialization
        try (FileInputStream fileIn = new FileInputStream(LIST_FILE_NAME);
             ObjectInputStream in = new ObjectInputStream(fileIn)) {

            // Read object and cast it back to List<SerializableStudent>
            @SuppressWarnings("unchecked")
            List<SerializableStudent> deserializedStudents = (List<SerializableStudent>) in.readObject();

            System.out.println("\nDeserialized List:");
            deserializedStudents.forEach(System.out::println);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}





// File: GenericBox.java
package co6.generics;

/** Generic Class Box<T> to store any type of object (T). */
public class GenericBox<T> { // T is the Type parameter

    private T item;

    public void setItem(T item) {
        this.item = item;
    }

    public T getItem() {
        return item;
    }

    public static void main(String[] args) {
        // Store a String (T is String)
        GenericBox<String> stringBox = new GenericBox<>();
        stringBox.setItem("Hello Generics");
        String s = stringBox.getItem();
        System.out.println("String Box: " + s);

        // Store an Integer (T is Integer)
        GenericBox<Integer> intBox = new GenericBox<>();
        intBox.setItem(12345);
        int i = intBox.getItem();
        System.out.println("Integer Box: " + i);
    }
}





// File: GenericMaxMethod.java
package co6.generics;

/** Generic Method using bounds (<T extends Comparable<T>>) for type safety and comparison. */
public class GenericMaxMethod {

    // Generic method: T must implement Comparable so we can use compareTo()
    public static <T extends Comparable<T>> T findMax(T a, T b, T c) {
        T max = a;
        if (b.compareTo(max) > 0) max = b;
        if (c.compareTo(max) > 0) max = c;
        return max;
    }

    public static void main(String[] args) {
        System.out.println("Max Integer: " + findMax(50, 20, 80));
        System.out.println("Max String: " + findMax("Apple", "Banana", "Cherry"));
        System.out.println("Max Double: " + findMax(10.5, 20.3, 15.1));
    }
}




// File: GenericCollections.java
package co6.generics;
import java.util.ArrayList;
import java.util.List;

/** Using generic collections to enforce type safety and eliminate runtime casting. */
public class GenericCollections {

    public static void main(String[] args) {
        // Without generics (Pre-Java 5):
        // List rawList = new ArrayList();
        // rawList.add("item");
        // String s1 = (String) rawList.get(0); // Requires casting, risks ClassCastException

        // With generics:
        List<String> names = new ArrayList<String>();
        names.add("Alice");
        names.add("Bob");
        // names.add(123); // COMPILE ERROR: Type safety enforced at compile time

        String name = names.get(0); // NO CASTING required
        System.out.println("Name retrieved without casting: " + name);
    }
}




Q96: Convert a non-generic class into a generic class and show the improvement.
This is answered by Q93 (GenericBox.java). The improvement is the compiler-enforced type safety and the elimination of runtime ClassCastException risk.


// File: ArrayListDemo.java
        package co6.collections;
import java.util.ArrayList;
import java.util.List;

/** Using ArrayList for dynamic, index-based storage and iterating with forEach. */
public class ArrayListDemo {

    public static void main(String[] args) {
        List<String> studentNames = new ArrayList<>();
        studentNames.add("Sunil");
        studentNames.add("Geeta");
        studentNames.add("Nikhil");

        System.out.println("Students using traditional loop:");
        for (String name : studentNames) {
            System.out.println("- " + name);
        }

        System.out.println("\nStudents using forEach method (Lambda):");
        // Java 8 forEach method with a method reference
        studentNames.forEach(System.out::println);
    }
}




// File: LinkedListDemo.java
package co6.collections;
import java.util.LinkedList;

/** Demonstrating fast insertion/deletion at endpoints of a LinkedList. */
public class LinkedListDemo {

    public static void main(String[] args) {
        LinkedList<String> taskQueue = new LinkedList<>();
        taskQueue.add("Task 1");
        taskQueue.add("Task 2");
        taskQueue.add("Task 3");

        System.out.println("Initial Queue: " + taskQueue);

        // Fast insertion at the front (O(1) complexity)
        taskQueue.addFirst("PRIORITY TASK");
        System.out.println("After addFirst: " + taskQueue);

        // Fast deletion from the front (O(1) complexity)
        taskQueue.removeFirst();
        System.out.println("After removeFirst: " + taskQueue);
    }
}




// File: HashSetDemo.java
package co6.collections;
import java.util.HashSet;
import java.util.Set;

/** Using HashSet to store unique elements and automatically remove duplicates. */
public class HashSetDemo {

    public static void main(String[] args) {
        Set<String> uniqueItems = new HashSet<>();
        uniqueItems.add("Pen");
        uniqueItems.add("Book");
        uniqueItems.add("Eraser");

        // This is a duplicate, HashSet will ignore it
        uniqueItems.add("Pen");

        System.out.println("Set Size: " + uniqueItems.size()); // Size is 3, not 4
        System.out.println("Unique Items (Order not guaranteed): " + uniqueItems);

        // Attempting to add a duplicate returns false
        boolean addedDuplicate = uniqueItems.add("Book");
        System.out.println("\nAttempt to add 'Book' again: " + addedDuplicate);
    }
}




// File: TreeSetDemo.java
package co6.collections;
import java.util.Set;
import java.util.TreeSet;

/** Using TreeSet to maintain elements in a sorted order (natural ordering). */
public class TreeSetDemo {

    public static void main(String[] args) {
        Set<String> sortedNames = new TreeSet<>();
        sortedNames.add("Zoe");
        sortedNames.add("Charlie");
        sortedNames.add("Alice"); // Added out of order

        System.out.println("Names in TreeSet (Automatically Sorted):");
        // Output will be in alphabetical order (natural ordering)
        System.out.println(sortedNames); // [Alice, Charlie, Zoe]

        Set<Integer> sortedNumbers = new TreeSet<>();
        sortedNumbers.add(50);
        sortedNumbers.add(10);
        sortedNumbers.add(30);

        System.out.println("Numbers in TreeSet: " + sortedNumbers); // [10, 30, 50]
    }
}




// File: HashMapDemo.java
package co6.collections;
import java.util.HashMap;
import java.util.Map;

/** Using HashMap to store key-value pairs (Roll Number -> Student Name). */
public class HashMapDemo {

    public static void main(String[] args) {
        // Key: Integer (Roll No), Value: String (Name)
        Map<Integer, String> studentMap = new HashMap<>();

        studentMap.put(101, "Asha");
        studentMap.put(102, "Babu");
        studentMap.put(103, "Chhaya");

        // Retrieve value by key
        System.out.println("Student at Roll 102: " + studentMap.get(102));

        System.out.println("\nAll Students:");
        // Iterate through the map
        for (Map.Entry<Integer, String> entry : studentMap.entrySet()) {
            System.out.println("Roll " + entry.getKey() + ": " + entry.getValue());
        }
    }
}




// File: WordFrequencyCounter.java
package co6.collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.io.File;
import java.io.IOException;

/** Using HashMap to count word occurrences. */
public class WordFrequencyCounter {

    public static void main(String[] args) {
        // Create a dummy file for the example
        try (FileWriter fw = new FileWriter("words.txt")) {
            fw.write("Java is fun. Java is powerful. fun.");
        } catch (IOException e) { /* ignore setup error */ }

        Map<String, Integer> wordFrequencies = new HashMap<>();

        try (Scanner fileScanner = new Scanner(new File("words.txt"))) {
            fileScanner.useDelimiter("[^a-zA-Z]+"); // Delimit by anything that is not a letter

            while (fileScanner.hasNext()) {
                String word = fileScanner.next().toLowerCase();

                // HashMap logic: get current count, or 0 if not present, then increment and put back
                wordFrequencies.put(word, wordFrequencies.getOrDefault(word, 0) + 1);
            }
        } catch (FileNotFoundException e) {
            System.err.println("File not found.");
            return;
        }

        System.out.println("Word Frequencies: " + wordFrequencies);
    }
}




// File: PriorityQueueDemo.java
package co6.collections;
import java.util.PriorityQueue;

/** Using PriorityQueue to retrieve elements in priority order (natural order by default). */
public class PriorityQueueDemo {

    public static void main(String[] args) {
        // PriorityQueue orders based on natural order (lower number = higher priority)
        PriorityQueue<Integer> taskPriorities = new PriorityQueue<>();
        taskPriorities.offer(5);  // Medium priority
        taskPriorities.offer(1);  // Highest priority
        taskPriorities.offer(10); // Lowest priority

        System.out.println("Processing tasks in priority order:");
        while (!taskPriorities.isEmpty()) {
            // poll() retrieves and removes the highest priority element
            System.out.println("Processing Priority: " + taskPriorities.poll());
        }
    }
}




// File: QueueTicketing.java
package co6.collections;
import java.util.LinkedList;
import java.util.Queue;

/** Queue operations in a ticketing system (FIFO - First-In, First-Out). */
public class QueueTicketing {

    public static void main(String[] args) {
        // LinkedList implements the Queue interface
        Queue<String> customerQueue = new LinkedList<>();

        // 1. offer: Adds an element to the rear of the queue
        customerQueue.offer("Customer A");
        customerQueue.offer("Customer B");
        customerQueue.offer("Customer C");
        System.out.println("Initial Queue: " + customerQueue);

        // 2. peek: Retrieves, but does NOT remove, the head of the queue
        System.out.println("Next customer to serve (peek): " + customerQueue.peek());

        // 3. poll: Retrieves AND removes the head of the queue
        String servedCustomer = customerQueue.poll();
        System.out.println("Served customer (poll): " + servedCustomer);

        System.out.println("Final Queue: " + customerQueue);
    }
}




// File: LambdaComparator.java
package co6.functional;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Comparator;

/** Using a lambda expression to define sorting logic. */
public class LambdaComparator {

    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Charlie");
        names.add("Bob");
        names.add("Alice");

        // Traditional way: new Comparator<String>() { ... }

        // Lambda way: (o1, o2) -> o1.compareTo(o2)
        Comparator<String> alphabeticalComparator = (name1, name2) -> name1.compareTo(name2);

        // Sort using the lambda-defined comparator
        names.sort(alphabeticalComparator);

        System.out.println("Sorted Names: " + names);
    }
}




// File: StreamFilter.java
package co6.functional;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/** Using Stream API filter() operation. */
public class StreamFilter {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);

        // Stream Pipeline: Source -> Intermediate Operation (filter) -> Terminal Operation (collect)
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0) // Intermediate operation using a lambda predicate
                .collect(Collectors.toList()); // Terminal operation

        System.out.println("Original Numbers: " + numbers);
        System.out.println("Even Numbers (Stream Filter): " + evenNumbers);
    }
}




// File: StreamReduce.java
package co6.functional;
import java.util.Arrays;
import java.util.List;

/** Using the Stream API reduce() terminal operation for aggregation. */
public class StreamReduce {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        // reduce(identity, accumulator)
        int sum = numbers.stream()
                .reduce(0, (accumulator, element) -> accumulator + element);
        // 0 is the identity (initial value)
        // (accumulator, element) is the lambda function (BinaryOperator)

        System.out.println("Numbers: " + numbers);
        System.out.println("Sum using Stream reduce(): " + sum);
    }
}



// File: StreamConversion.java
package co6.functional;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/** Converting traditional looping to a modern Stream API solution. */
public class StreamConversion {

    public static void main(String[] args) {
        List<String> words = Arrays.asList("apple", "banana", "cat", "dog", "elephant");
        List<String> filteredWords = new ArrayList<>();

        // --- 1. Traditional Loop-based solution ---
        for (String word : words) {
            if (word.length() > 3) {
                filteredWords.add(word.toUpperCase());
            }
        }
        System.out.println("1. Loop Result: " + filteredWords);

        // --- 2. Lambda + Stream solution (Functional) ---
        List<String> streamFiltered = words.stream()
                .filter(word -> word.length() > 3) // Filter words > 3 chars
                .map(String::toUpperCase)          // Map to uppercase
                .collect(Collectors.toList());

        System.out.println("2. Stream Result: " + streamFiltered);
    }
}