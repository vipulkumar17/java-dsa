import java.util.*;

public class prime{
    public static void main(String[]args){
        Scanner input=new Scanner(System.in);
        int n=input.nextInt();

        boolean is_prime=true;

        if(n<=1){
            is_prime=false;
        }
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                is_prime=false;
                break;
            }
        }
        if(is_prime){
            System.out.println("prime");
        }
        else{
            System.out.println("not prime");
        }
    } 
}