import java.util.*;

public class modifyString_using_StringBuilder{

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        String s = sc.next();

        StringBuilder sb = new StringBuilder(s);

        for(int i=0;i<s.length();i++){

            int pos = s.charAt(i)-'a'+1;

            int k = (int)Math.sqrt(pos);

            if(k*k == pos){

                char newChar = (char)('a'+k-1);

                boolean found = false;

                if(i>0){

                    int leftPos = s.charAt(i-1)-'a'+1;

                    if(leftPos==k){
                        found=true;
                    }
                }

                if(i<s.length()-1){

                    int rightPos = s.charAt(i+1)-'a'+1;

                    if(rightPos==k){
                        found=true;
                    }
                }
                if(!found){
                    sb.setCharAt(i, newChar);
                }
            }
        }
        System.out.println(sb);
    }
}