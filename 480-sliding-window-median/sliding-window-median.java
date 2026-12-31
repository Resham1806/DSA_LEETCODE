
class Solution {

    PriorityQueue<Integer> maxHeap =
        new PriorityQueue<>((a, b) -> Integer.compare(b, a));

    PriorityQueue<Integer> minHeap =
        new PriorityQueue<>();

    HashMap<Integer, Integer> map = new HashMap<>();

    int maxSize = 0;
    int minSize = 0;

    public double[] medianSlidingWindow(int[] nums, int k) {

        double[] ans = new double[nums.length - k + 1];

        for (int i = 0; i < k; i++) {
            add(nums[i]);
        }

        ans[0] = findMedian(k);

        for (int i = k; i < nums.length; i++) {

            remove(nums[i - k]);

            add(nums[i]);

            ans[i - k + 1] = findMedian(k);
        }

        return ans;
    }

    public void add(int num) {

        if (maxHeap.isEmpty() || num <= maxHeap.peek()) {
            maxHeap.offer(num);
            maxSize++;
        } else {
            minHeap.offer(num);
            minSize++;
        }

        balance();
    }

    public void remove(int num) {

        map.put(num, map.getOrDefault(num, 0) + 1);

        if (num <= maxHeap.peek()) {
            maxSize--;

            if (num == maxHeap.peek()) {
                prune(maxHeap);
            }
        } else {
            minSize--;

            if (!minHeap.isEmpty() && num == minHeap.peek()) {
                prune(minHeap);
            }
        }

        balance();
    }

    public void balance() {

        if (maxSize > minSize + 1) {
            minHeap.offer(maxHeap.poll());
            maxSize--;
            minSize++;
            prune(maxHeap);
        } else if (maxSize < minSize) {
            maxHeap.offer(minHeap.poll());
            maxSize++;
            minSize--;
            prune(minHeap);
        }

        prune(maxHeap);
        prune(minHeap);
    }

    public void prune(PriorityQueue<Integer> heap) {

        while (!heap.isEmpty() && map.containsKey(heap.peek())) {

            int num = heap.peek();

            map.put(num, map.get(num) - 1);

            if (map.get(num) == 0) {
                map.remove(num);
            }

            heap.poll();
        }
    }

    public double findMedian(int k) {

        if (k % 2 == 1) {
            return maxHeap.peek();
        }

        return ((double) maxHeap.peek() + minHeap.peek()) / 2;
    }
}
