public class bitreverse {
    public static void main(String[] args) {
        int num=10;

        int bits=(int)(Math.log(num)/Math.log(2))+1;
        int mask=(1<<bits)-1;

        int resul=num^mask;
        System.out.println(resul);
    }
    
}
