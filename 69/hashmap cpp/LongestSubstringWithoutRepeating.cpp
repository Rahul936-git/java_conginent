#include <bits/stdc++.h>
using namespace std;

int main(){

    string s;
    cin>>s;

    unordered_map<char,int>mp;

    int i=0;
    int maxLen=0;

    for(int j=0;j<s.length();j++){

        char c = s[j];

        if(mp.find(c) != mp.end()){
            i = max(i,mp[c]+1);
        }

        mp[c]=j;

        maxLen = max(maxLen,j-i+1);
    }

    cout<<maxLen<<endl;

    return 0;
}