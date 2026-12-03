import java.util.*;

public class MinimumStepsToReduceX{

    public static void main(String[] args){

        System.out.print("n: ");

        Scanner sc = new Scanner(System.in);

        int n=sc.nextInt();

        int[] nums = new int[n];

        int total=0;

        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
            total+=nums[i];
        }

        int x = sc.nextInt();

        int target=total-x;

        if(target < 0){
            System.out.println(-1);
            return;
        }

        if(target == 0){
            System.out.println(n);
            return;
        }

        int i=0;
        int sum=0;
        int maxLen = -1;

        for(int j=0;j<n;j++){
            sum+=nums[j];

            while(sum>target && i<=j){
                sum-=nums[i];
                i++;
            }

            if(sum==target){
                maxLen = Math.max(maxLen,j-i+1);
            }
        }

        if(maxLen==-1){
            System.out.println(-1);
        }
        else{
            System.out.println(n-maxLen);
        }
        sc.close();
    }
}