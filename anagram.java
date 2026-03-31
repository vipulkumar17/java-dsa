import java.util.*;
public class anagram{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        String string1=input.nextLine();
        String string2=input.nextLine();

        if (string1.length()!=string2.length()){
            System.out.println("not anagram");
            return;

        }

        char a[]=string1.toCharArray();
        char b[]=string2.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        if(Arrays.equals(a,b)){
            System.out.println("anagram");
        }
        else{
            System.out.println("not anagram");
        }

        
    }
}