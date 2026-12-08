class Solution {
    class Pair {
        int src, time;
        Pair(int src, int time) {
            this.src = src;
            this.time = time;
        }
    }
    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<Pair>> adj = new ArrayList<>();
        for(int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for(int[] edge : times) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            adj.get(u).add(new Pair(v, w));
        }

        int[] dist = new int[n + 1];
        Arrays.fill(dist, (int)1e9);

        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> a.time - b.time);
        pq.offer(new Pair(k, 0));
        dist[k] = 0;

        while(!pq.isEmpty()) {
            Pair cur = pq.poll();
            int src = cur.src;
            int time = cur.time;

            if(time > dist[src]) continue;

            for(Pair it : adj.get(src)) {
                int adjSrc = it.src;
                int adjTime = it.time;

                if(time + adjTime < dist[adjSrc]) {
                    dist[adjSrc] = time + adjTime;
                    pq.offer(new Pair(adjSrc, dist[adjSrc]));
                }
            }
        }
        int total = 0;
        for(int i = 1; i <= n; i++) {
            if(dist[i] == (int)1e9) return -1;
            total = Math.max(total, dist[i]);
        }
        return total;
    }
}
