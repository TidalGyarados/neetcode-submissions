class MedianFinder {
    private PriorityQueue<Integer> lower;
    private PriorityQueue<Integer> higher;

    public MedianFinder() {
        lower = new PriorityQueue<Integer>((a,b) -> Integer.compare(b,a));
        higher = new PriorityQueue<Integer>();
    }
    
    public void addNum(int num) {
        if (lower.isEmpty() || num <= lower.peek()) {
            lower.offer(num);
        } else {
            higher.offer(num);
        }

        if (lower.size() > higher.size() + 1) {
            higher.offer(lower.poll());
        } else if (lower.size() < higher.size()) {
            lower.offer(higher.poll());
        }
    }
    
    public double findMedian() {
        if (lower.size() == higher.size()) {
            return ((double) lower.peek() + higher.peek())/2.0;
        } else {
            return (double) lower.peek();
        }
    }
}
