import java.util.*;
public class gym{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int  n=input.nextInt();

        int count=(n/6)*10000;
        int rem=n%6;

        if(rem<=3){
            count+=Math.min(5500,rem*2000);
        }
        else{
            count+=Math.min(10000,5500+(rem-3)*2000);
        }
        System.out.println(count);




    }
}
