class Solution {
    public int mySqrt(int x) {
        //used two pointers approach to solve this problem statement
        if(x<=1)
            return x;

        int low=1;
        int high=x/2;

        while(low<=high){
            long mid = low + (high-low)/2;

            if(mid*mid==x){
                return (int)mid;
            }

            else if(mid*mid > x){
                high = (int)mid-1;
            }

            else {
                low = (int)mid+1;
            }
        }
        return high;
    }
}