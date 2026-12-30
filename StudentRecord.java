/**
 * Demonstrates Java primitive and reference types, null references,
 * widening and narrowing conversions, wrapper classes with autoboxing
 * and unboxing, and stack vs. heap memory behavior.
 */
public class StudentRecord {

    // Simple object representing an address (reference type)
    static class Address {
        String city;

        Address(String city) {
            this.city = city;
        }

        @Override
        public String toString() {
            return city;
        }
    }

    public static void main(String[] args) {
        // Primitive types (stored directly on the stack)
        int studentId = 101;
        double gpa = 3.85;
        boolean isEnrolled = true;
        char grade = 'A';

        // Reference types (reference on the stack, object on the heap)
        String name = "Aarav Sharma";
        Address address = new Address("Bengaluru");

        // Null reference (reference variable pointing to no object on the heap)
        Address secondaryAddress = null;

        // Display student record values
        System.out.println("=== Student Record ===");
        System.out.println("ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("GPA: " + gpa);
        System.out.println("Enrolled: " + isEnrolled);
        System.out.println("Grade: " + grade);
        System.out.println("Primary Address (object): " + address);
        System.out.println("Secondary Address (null reference): " + secondaryAddress);

        // Safe null check before using a reference that may be null
        if (secondaryAddress == null) {
            System.out.println("Secondary Address status: Not provided");
        }

        // Type conversion: Widening (implicit, smaller -> larger) and Narrowing (explicit, larger -> smaller)
        double widenedId = studentId;   // int -> double (automatic widening)
        int narrowedGpa = (int) gpa;    // double -> int (explicit narrowing; truncates decimal part)

        System.out.println("\n=== Type Conversions ===");
        System.out.println("Widening (int to double): " + studentId + " -> " + widenedId);
        System.out.println("Narrowing (double to int): " + gpa + " -> " + narrowedGpa);

        // Wrapper class with autoboxing and unboxing
        Integer boxedId = studentId;    // Autoboxing: primitive int -> Integer object
        int unboxedId = boxedId;        // Unboxing: Integer object -> primitive int

        System.out.println("\n=== Wrapper Class (Autoboxing & Unboxing) ===");
        System.out.println("Autoboxed Integer: " + boxedId);
        System.out.println("Unboxed int: " + unboxedId);

        /*
         * Primitive vs. Reference Types and Stack vs. Heap:
         * - Primitive types (int, double, boolean, char) store their actual values directly
         *   in stack memory (when declared as local variables). They cannot hold null.
         * - Reference types (String, Address, Integer) store a memory address (reference) on
         *   the stack that points to the actual object allocated on the heap.
         * - If a reference variable does not point to any object, its value is null.
         */
    }
}
