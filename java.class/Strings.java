import java.util.*;

public class Strings {

  public static void main(String [] args) {
    // Concatenation
   String firstName = "Tanishq";
   String lastName = "Vishwakarma";
   String fullName = firstName + " " + lastName;
   // Tanishq Vishwakarma
   System.out.println(fullName.length());
   // charAt
   for(int i = 0; i<fullName.length(); i++) {
    System.out.println(fullName.charAt(i));
   }
  }
}