class Solution {
    public int happyno(int n){
        int sum=0;
        while(n!=0){
            int digit=n%10;
            n=n/10;
            sum=sum+(digit*digit);
    }
    return sum;
    }
    public boolean isHappy(int n) {
        // approch 1
        // Set<Integer> set=new HashSet<>();
        // while(n!=1){
        //     if(set.contains(n)){
        //     return false;
 
        // }
        // set.add(n);
        // n=happyno(n);
 
        // }
 
        // return true;

        //approch 2
        int fast=n;int slow=n;
        while(n != 1){
            slow=happyno(slow);
            fast=happyno(happyno(fast));

            if(fast == 1){
                return true;
            }
            if(slow == fast){
                return false;
            }

        }
        return true;
    }
}

