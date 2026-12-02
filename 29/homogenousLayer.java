import java.util.*;

public class homogenousLayer{

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        String s = sc.next();

        int n=s.length();

        int count=0;
        int layer=1;
        int start=0;

        while(start+layer <= n){

            StringBuilder sb = new StringBuilder();

            for(int i=start;i<start+layer;i++){

                sb.append(s.charAt(i));
            }

            boolean same = true;

            for(int i=1;i<sb.length();i++){

                if(sb.charAt(i) != sb.charAt(0)){
                    same = false;
                    break;
                }
            }

            if(same){
                count++;
            }

            start+=layer;

            layer++;
        }
        System.out.println(count);
    }
}