import java.util.*;

public class LongestSubstringWithoutRepeating{

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        String s=sc.next();

        HashMap<Character,Integer>mp = new HashMap<>();

        int i=0;
        int max=0;

        for(int j=0;j<s.length();j++){

            char c = s.charAt(j);

            if(mp.containsKey(c)){
                i=Math.max(i,mp.get(c)+1);
            }

            mp.put(c,j);

            max = Math.max(max,j-i+1);
        }

        System.out.println(max);
    }
}