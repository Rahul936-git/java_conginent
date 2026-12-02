import java.util.*;

public class vowel{

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        String s1 = sc.next().toLowerCase();
        String s2 = sc.next().toLowerCase();

        String a = "";
        String b = "";

        for(int i=0;i<s1.length();i++){

            char c = s1.charAt(i);

            if("aeiou".indexOf(c) != -1){

                a+=c;
            }
        }

        for(int j=0;j<s2.length();j++){

            char c = s2.charAt(j);

            if("aeiou".indexOf(c)!= -1){
                b+=c;
            }
        }

        int count=0;
        int k=0;

        for(int i=0;i<a.length();i++){
            for(int j=k;j<b.length();j++){

                if(a.charAt(i)==b.charAt(j)){

                    count++;

                    k=j+1;

                    break;
                }
            }
        }
        System.out.println(count);
    }
}