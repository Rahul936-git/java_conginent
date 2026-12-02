#include<bits/stdc++.h>
using namespace std;

int main(){

    string s;
    cin>>s;

    unordered_set<char>st;

    int i=0;
    int maxLen = 0;

    for(int j=0;j<s.length();j++){

        char ch = s[j];

        while(st.find(ch)!=st.end()){
            st.erase(s[i]);
            i++;
        }

        st.insert(ch);

        maxLen = max(maxLen, j-i+1);
    }

    cout<<maxLen<<endl;

    return 0;
}