import java.util.Scanner;

import javax.print.DocFlavor.STRING;

public class daystosun {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        String day=input.nextLine();
        int n=input.nextInt();
        String days[]={"mon","tues","wed","thus","fri","sat","sun"};
        
        int index=0;
        for(int i=0;i<days.length;i++){
            if (days[i].equals(day)){
                index=i;
                break;

            }     
            
            
        }
        int daytosunday=(7-index)%7;
        int count=0;
        if(daytosunday<n){
            count=1+(n-daytosunday-1)/7;
        }
        System.out.println(count);
    
}
}


