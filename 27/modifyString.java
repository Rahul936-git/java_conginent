import java.util.*;

public class modifyString{

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        String s=sc.next();

        char arr[]= s.toCharArray();    // toCharArray() = String → character array.

        for(int i=0;i<s.length();i++){

            int pos = s.charAt(i)-'a'+1;

            int k = (int)Math.sqrt(pos);

            if(k*k == pos){

                char newChar = (char)('a'+k-1);

                boolean found = false;

                if(i>0 && s.charAt(i-1)==newChar){
                    found = true;
                }

                if(i<s.length()-1 && s.charAt(i+1)==newChar){
                    found = true;
                }

                if(!found){
                    arr[i]=newChar;
                }
            }
        }
        System.out.println(new String(arr));
    }
}