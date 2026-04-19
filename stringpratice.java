public class StringPractice {
    public static void main(String[] args) {

        // Step 1: Declare and initialize String variables
        String str1 = "Hello";
        String str2 = "World";

        // Step 2: Demonstrate different String methods

        // 1. length()
        System.out.println("Length of str1: " + str1.length());

        // 2. concat() (joining two strings)
        System.out.println("Concatenation using concat(): " + str1.concat(" " + str2));

        // 3. toUpperCase() and toLowerCase()
        System.out.println("str1 in uppercase: " + str1.toUpperCase());
        System.out.println("str2 in lowercase: " + str2.toLowerCase());

        // 4. substring()
        System.out.println("Substring of str1 (0 to 3): " + str1.substring(0, 3));

        // 5. equals()
        System.out.println("Does str1 equal str2? " + str1.equals(str2));

        // 6. replace()
        System.out.println("Replace 'l' with 'x' in str1: " + str1.replace('l', 'x'));

        // 7. charAt()
        System.out.println("Character at index 1 in str1: " + str1.charAt(1));
    }
}
