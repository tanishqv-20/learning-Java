public class Strings {
   public static void main(String args[]) {
    StringBuilder sb = new StringBuilder("Tanishq");
    System.out.println(sb);

    //char at index 0
    System.out.println(sb.charAt(0));

    // set char at index 0
    sb.setCharAt(6 , 'k');
    System.out.println(sb);
   }
}

