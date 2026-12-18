class Solution {
    public boolean isRectangleCover(int[][] rectangles) {
        long area=0;
        int minX=Integer.MAX_VALUE,minY=Integer.MAX_VALUE;
        int maxX=Integer.MIN_VALUE,maxY=Integer.MIN_VALUE;
        Set<Long> corners = new HashSet<>();
        for(int[] r:rectangles){
            int x1=r[0],y1=r[1],x2=r[2],y2=r[3];
            minX=Math.min(minX,x1);minY=Math.min(minY,y1);
            maxX=Math.max(maxX,x2);maxY=Math.max(maxY,y2);
            area+=(long)(x2-x1)*(y2-y1);
            long[] pts={
                pack(x1,y1),pack(x1,y2),pack(x2,y1),pack(x2,y2)
            };
            for(long p:pts){
                if(!corners.add(p)) corners.remove(p);
            }
        }
        long expectedArea=(long)(maxX-minX)*(maxY - minY);
        if(area!=expectedArea || corners.size()!=4)return false;
        return corners.contains(pack(minX, minY))&& corners.contains(pack(minX, maxY))&& corners.contains(pack(maxX, minY))&& corners.contains(pack(maxX, maxY));
    }
    private long pack(int x, int y){
        return ((long)x<<32) | (y&0xffffffffL);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna