public class StringDemo {

    public static void printVowels(String str){
        char ch;
        for(int i = 0; i < str.length(); i++){
            ch = str.charAt(i);
            if(ch == 'a' || ch == 'e'||ch == 'i' || ch == 'o'|| ch == 'u'){
                System.out.print(ch+" ");
            }
        }
    }

    public static void totalWords(String str){
        char ch;
        int count = 1;
        int upperCount = 0;
        for(int i = 0; i < str.length(); i++){
            ch = str.charAt(i);
            if(ch == ' '){
                count++;
            }
            if(ch >= 'A' && ch <= 'Z'){
                upperCount++;
            }
        }
        System.out.println(str + " has " + count + " words");
        System.out.println(str + " has " + upperCount + " uppercase letters");
    }

    public static void main(String[] args) {

        String str = "Let's Learn Dsa";
        totalWords(str);
        printVowels(str);
    }
}

/*
 * A -> 65, Z - 90
 * a -> 97, z - 122
 * 0 -> 48, 9 -> 57
 * whitespace = 32
 * lowercase to uppercase ->subtract 32
 */