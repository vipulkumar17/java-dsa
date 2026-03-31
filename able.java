import java.util.Scanner;
public class able{
    public static void main(String[] args) {
        table(5);
    }
    public static void table( int n){
        Scanner input=new Scanner(System.in);
        n = input.nextInt();
        int i=1;
        while(i<=10){
        System.out.println(n + "*" + i +"="+ n*i);
        i++;
    }
}
}    