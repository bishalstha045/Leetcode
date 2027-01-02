class Solution {
    public int secondHighest(String s) {
        int n= s.length();
        int max=-1;
        int smax=-1;
        for(int i=0;i<n;i++){
            if(isnum(s.charAt(i))){
                int num=s.charAt(i) -'0';
               if(num>max){
                smax=max;
                max=num;
               }
               else if (num<max && num>smax){
                smax=num;
               }
            }
        }
        return smax;
    }
    public boolean isnum(char c){
        if((c-'a')<0 )return true;
        return false;
    }
}