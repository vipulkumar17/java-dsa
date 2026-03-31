public class wordorder {
    public static void main(String[] args) {
        String str="hello world";

        String [] words=str.split(" ");
        StringBuilder result=new StringBuilder();

        for(String word:words){
            StringBuilder temp=new StringBuilder(word);
            result.append(temp.reverse().append(" "));
        }
       
       System.out.println(result.toString().trim());
        }

    }


