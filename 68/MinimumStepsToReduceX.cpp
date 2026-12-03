#include<bits/stdc++.h>
using namespace std;

int main(){

    cout<<"n: ";
    int n;
    cin>>n;
    
    vector<int>nums(n);

    int total = 0;

    for(int i=0;i<n;i++){
        cin>>nums[i];
        total+=nums[i];
    }

    cout<<"X: ";
    int x;
    cin>>x;

    int target = total-x;

    if(target < 0){
        cout<<-1;
    }

    if(target == 0){
        cout<<n;
    }

    int i=0;
    int sum=0;

    int maxLen = -1;

    for(int j=0;j<n;j++){

        sum+=nums[j];

        while(sum>target && left <= right){
            sum-=nums[i];
            i++;
        }

        if(sum==target){
            maxLen = max(maxLen,j-i+1);
        }
    }

    if(maxLen == -1){
        cout<<"-1";
    }
    else{
        cout<<n-maxLen;
    }

    return 0;
}