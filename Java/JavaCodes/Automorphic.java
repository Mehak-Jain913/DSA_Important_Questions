public class Automorphic {
    public static int getcount(int n){
        int count=0;
        while (n>0) {
            count++;
            n/=10;
            
        }
        return count;
    }
    public static void isAuto(int n){
        int count=getcount(n);
        int sqr=n*n;
        int ans=sqr%(int)Math.pow(10, count);
        if(n==ans){
            System.out.println("number: "+n);
        }
        }

    public static void main(String[] args) {
         for(int i=1;i<1000;i++){
        isAuto(i);
        }
    }
    
}

