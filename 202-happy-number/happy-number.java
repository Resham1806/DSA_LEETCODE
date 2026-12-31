class Solution {
    public int happy(int n){
        int sum=0;
        while(n!=0){
            int digit=n%10;
            n=n/10;
            sum=sum+(digit*digit);
        }
        return sum;
    }
    public boolean isHappy(int n) {
        int slow=n,fast=n;
        while(n!=1){
            slow=happy(slow);
            fast=happy(happy(fast));
                if(fast==1){
                    return true;
                }
                if(slow==fast){
                    return false;
                }
            
        }
        return true;
    }
}