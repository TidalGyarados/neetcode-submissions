class Solution {
    public int[][] kClosest(int[][] points, int k) {
        if (k < 1) {
            return new int[0][0];
        }

        PriorityQueue<long[]> maxHeap = new PriorityQueue<>((a, b) -> Long.compare(b[0], a[0]));
        int[][] result = new int[k][2];

        for (int i = 0; i < points.length; i++) {
            int x = points[i][0];
            int y = points[i][1];
            long distance = getDistance(x, y);
            maxHeap.offer(new long[] {distance, x, y});
            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }
        int size = maxHeap.size();
        for (int i = 0 ; i < size; i++) {
            long[] popValue = maxHeap.poll();
            result[i][0] = (int)popValue[1];
            result[i][1] = (int)popValue[2];
        }

        return result;

    }
    private long getDistance(int x, int y) {
        return (long)x*x + (long)y*y;
    }
}
