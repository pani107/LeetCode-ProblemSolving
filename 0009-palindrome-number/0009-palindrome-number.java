class Solution {
    public boolean isPalindrome(int x) {
        int ori = x;
        int newnum = 0;
        while(x > 0){
            int latDig = x%10;
            newnum = newnum * 10 + latDig ;
            x/=10;
        }
        return ori == newnum;
    }
}