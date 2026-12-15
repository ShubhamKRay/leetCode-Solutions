class Solution {
    public int kthFactor(int n, int k) {
        int count=0; int i=1;
        while(i<=n/2){
            if(n%i==0){
                count++;
                if(k==count)
                return i;
            }
            i++;
        }
        return count+1==k?n:-1;
    }
}