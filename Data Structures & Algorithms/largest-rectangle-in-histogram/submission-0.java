class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> st=new Stack<>();

        int n=heights.length;
        int max=0;

        for(int i=0;i<n;i++){
            while(!st.isEmpty()&&heights[i]<heights[st.peek()]){
                int curInd=st.pop();
                int nse=i;
                int pre=st.isEmpty()?-1:st.peek();
                int cur=heights[curInd];
                max=Math.max(max,cur*(nse-pre-1));
            }
            st.push(i);
        }

         while(!st.isEmpty()){
                int curInd=st.pop();
                int nse=n;
                int pre=st.isEmpty()?-1:st.peek();
                int cur=heights[curInd];
                max=Math.max(max,cur*(nse-pre-1));
            }
            
        return max;
    }
}
