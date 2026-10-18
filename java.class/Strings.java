import java.util.*;

public class Strings {

  public static void main(String [] args) {
  // Compare
  String name1 = "Tony";
  String name2 = "Tony";
   
  // s1 > s2 : +ve
  // s1 = s2 : 0
  // s1 < s2 : -ve

  if(name1.compareTo(name2) == 0) {
  System.out.println("Strings are equal");
  } else {
    System.out.println("Strings are not equal");
  }

  }
}