import java.util.Scanner;
public class vowels {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the string");
        String str=input.nextLine();

        int count=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);

            if(ch=='a'||ch=='e'||ch=='i'){
                count++;
            }
        }
        System.out.println(count);
        
    }
    
}
