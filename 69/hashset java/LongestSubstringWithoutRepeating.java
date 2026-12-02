import java.util.*;

public class LongestSubstringWithoutRepeating{

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        String s = sc.next();

        HashSet<Character>set = new HashSet<>();

        int i=0;

        int maxLen = 0;

        for(int j=0;j<s.length();j++){

            char c = s.charAt(j);

            while(set.contains(c)){
                set.remove(s.charAt(i));
                i++;
            }

            set.add(c);

            maxLen = Math.max(maxLen, j-i+1);
        }
        System.out.println(maxLen);
    }
}