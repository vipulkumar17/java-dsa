import java.util.Scanner;
public class palindrome{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enetr the string");
        String str=input.nextLine();

        String rev="";

        for(int i=str.length()-1;i>=0;i--){
        rev=rev+str.charAt(i);
        }
        System.out.println(rev);

        if(str.equals(rev)){
            System.out.println("ispalindrome");
        }
        
        else{
            System.out.println("not palindrome");
            }
        }
        
    }
