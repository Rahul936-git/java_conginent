import java.util.*;

public class countWrappedItem{

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        String s = sc.next();

        int n=s.length();

        int count=0;

        for(int i=1;i<n-1;i++){

            char ch = s.charAt(i);

            if(Character.isDigit(s.charAt(i-1)) && Character.isDigit(s.charAt(i+1))){
                count++;
            }
        }
        System.out.println(count);
    }
}