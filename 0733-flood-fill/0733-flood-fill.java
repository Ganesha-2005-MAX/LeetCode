class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int or = image[sr][sc] ;
        if(or ==color) return image;
        dfs(image,sr,sc,or,color);
        return image;     
    }
    public void dfs(int[][] image, int r, int c, int or,int color){
        int m = image.length;
        int n = image[0].length;

        if(r<0 || c<0 || r>=m ||c>=n || image[r][c]!=or){
            return;
        }
        image[r][c] = color;
        dfs(image,r-1,c,or,color);
        dfs(image,r+1,c,or,color);
        dfs(image,r,c+1,or,color);
        dfs(image,r,c-1,or,color);
    }
}