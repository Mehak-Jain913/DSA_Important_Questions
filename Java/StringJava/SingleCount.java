import java.util.Arrays;
public class SingleCount {

    public static int frequency(String words[],String temp,int p){
         String data=temp;
          int count = 0;
          for (int i = p; i < words.length; i++) {
            if (words[i].equals(data)) {
                count++;
            }
        }
        return count;
    }

    public static int repeatedWordTotalCount(String words[]) {
        int sum=0;
        int p=0;
        for(int i=0;i<words.length;i++){
            String temp=words[i];
            p=i;
            int n=frequency(words,temp,p);
            if(n>1){
                sum=sum+n;
            }
        }
        return sum;
    }

    public static void nonRepeatedWordsCount(String words[]){
        int n=words.length;
        System.out.println("The total words count in String is : "+n);
        int m=repeatedWordTotalCount(words);
        System.out.println("The repeated words count in String is : "+m);
        int diff=n-m;
        System.out.println("The non repeated words count in String is : "+diff);
    }

    public static void main(String[] args) {
        String s = "let's learn in dsa in simple way dsa is imp";
        System.out.println("The Given String is : "+s);
        String words[] = s.split(" ");
        System.out.println("The Array of String is :"+Arrays.toString(words));
        nonRepeatedWordsCount(words);
    }
}