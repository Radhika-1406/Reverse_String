import java.util.*;
class Rev_str {
    static String revStr(String s) {
        // Using StringBuilder's reverse() method
        return new StringBuilder(s).reverse().toString();
    }
    public static void main (String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        revStr(s);
    }
}