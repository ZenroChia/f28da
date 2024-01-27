package hashcode;

import java.util.*;

public class HashCode {
	
    public static void main(String[] args) {
        // Create some objects
        String str1 = "Hello";
        String str2 = "World";
        Integer intObj = 123;
        Double doubleObj = 3.14;
        List<String> listObj = Arrays.asList("Apple", "Banana", "Orange");

        // Hash Code of Objects
        System.out.println("Hash code of \"" + str1 + "\": " + str1.hashCode());
        System.out.println("Hash code of \"" + str2 + "\": " + str2.hashCode());
        System.out.println("Hash code of " + intObj + ": " + intObj.hashCode());
        System.out.println("Hash code of " + doubleObj + ": " + doubleObj.hashCode());
        System.out.println("Hash code of " + listObj + ": " + listObj.hashCode());
        
        // Demonstrating the contract for hashCode and equals
        String s1 = new String("test");
        String s2 = new String("test");
        System.out.println("s1.equals(s2): " + s1.equals(s2)); // Should print true
        System.out.println("s1.hashCode() == s2.hashCode(): " + (s1.hashCode() == s2.hashCode())); // Should print true
        
        // Different strings can have the same hash code
        String str3 = "FB"; // Hash code collision with "Ea"
        String str4 = "Ea"; // Hash code collision with "FB"
        System.out.println("Hash code of \"" + str3 + "\": " + str3.hashCode());
        System.out.println("Hash code of \"" + str4 + "\": " + str4.hashCode());
    }
    
}

