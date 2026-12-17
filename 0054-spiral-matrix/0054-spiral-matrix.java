class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int top=0;
        int but=matrix.length-1;
        int left=0;
        int rig=matrix[0].length-1;
        int k=0;
        List<Integer> ans=new ArrayList<>();

        while(top<=but && left<=rig){
            for(int i=left;i<=rig;i++){
                ans.add(matrix[top][i]);
            }
            top++;

            for(int i=top;i<=but;i++){
                ans.add(matrix[i][rig]);
            }
            rig--;

            if(top<=but){
                for(int i=rig;i>=left;i--){
                    ans.add(matrix[but][i]);
                }
                but--;
            }

            if(left<=rig){
                for(int i=but;i>=top;i--){
                    ans.add(matrix[i][left]);
                }
                left++;
            }
        }
        return ans;
    }
}