package StringProgram;

public class Palindrome {
    public static void main(String[] args) {
        String str="madam";
//        String reversed=new StringBuilder(str).reverse().toString();
//        System.out.println(str.equals(reversed));
        String rev="";
        for(int i=str.length()-1;i>=0;i--) {
            rev = rev + str.charAt(i);


        }
        if(str.equals(rev)){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not a palindrome");
        }
    }
}
