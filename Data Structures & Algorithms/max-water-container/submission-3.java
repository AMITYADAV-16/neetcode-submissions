class Solution {
    public int maxArea(int[] height) {
        int l = 0 ;
        int r = height.length -1;
        int Area = 0;
        int MaxArea = 0;
        while(l<r){
            Area = Math.min(height[l] , height[r]) * (r - l);
            MaxArea = Math.max(MaxArea , Area);
            if(height[l] < height[r]){
                l++;
            }else{
                r--;
            }
        }
        return MaxArea;
    }
}
