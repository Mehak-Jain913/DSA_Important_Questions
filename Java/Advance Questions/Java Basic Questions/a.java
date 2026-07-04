public class a {
    public static int romanToInt(String s) {
        int sum=0;
        int i=0;
        for(i=0;i<s.length();i++){
            char ch=s.charAt(i);
            char curr=s.charAt(0);
            if(i<s.length()-1){
                curr=s.charAt(i+1);
            }
            if(!(ch=='I'&& curr=='V' || ch=='I'&& curr=='X'|| ch=='X'&& curr=='L'|| ch=='X'&&   curr=='C'|| ch=='C'&& curr=='D'|| ch=='C'&& curr=='M')){
                switch(ch){
                case 'I' :sum=sum+1;
                          break;
                case 'V' :sum=sum+5;
                          break;
                case 'X' :sum=sum+10;
                          break;
                case 'L' :sum=sum+50;
                          break;
                case 'C' :sum=sum+100;
                          break;
                case 'D' :sum=sum+500;
                          break;
                case 'M' :sum=sum+1000;
                          break;
            }
            }else if(ch=='I'&& curr=='V' || ch=='I'&& curr=='X'|| ch=='X'&& curr=='L'|| ch=='X'&&   curr=='C'|| ch=='C'&& curr=='D'|| ch=='C'&& curr=='M'){
                    if(ch=='I'&& curr=='V'){
                        sum=sum+4;
                        i=i+1;
                        if(i==s.length()){
                           i=i+1;
                        }
                    }if(ch=='I'&& curr=='X'){
                        sum=sum+9;
                        i=i+1;
                        if(i==s.length()){
                           i=i+1;
                        }
                    }if(ch=='X'&& curr=='L'){
                        sum=sum+40;
                        i=i+1;
                        if(i==s.length()){
                          i=i+1;
                        }
                        }
                    if(ch=='X'&& curr=='C'){
                        sum=sum+90;
                        i=i+1;
                        if(i==s.length()){
                           i=i+1;
                        }
                        }
                    if(ch=='C'&& curr=='D'){
                        sum=sum+400;
                        i=i+1;
                        if(i==s.length()){
                            i=i+1;
                        }
                        }
                    if( ch=='C'&& curr=='M'){
                        sum=sum+900;
                        i=i+1;
                        if(i==s.length()){
                           i=i+1;
                        }
                        }
                    }
        }
        return sum;
    }

    public static void main(String[] args) {
        String s="  XCII";
        int result=romanToInt(s);
        System.out.println(result);
    }
}