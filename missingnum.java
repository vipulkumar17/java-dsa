public class missingnum{
    public static void main(String[] args) {
        int[]arr={1,2,4,5};
        

        int n=arr.length+1;

        int total=n*(n+1)/2;

        int arrsum=0;
        for(int num:arr){
            arrsum+=num;
        }

        int missing=total-arrsum;
        System.out.println(missing);
    }
}