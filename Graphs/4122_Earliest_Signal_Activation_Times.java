/*
 * Problem: Earliest Signal Activation Times
 * LeetCode: 4122
 * URL: https://leetcode.com/problems/earliest-signal-activation-times/
 * Difficulty: Medium
 * Topic: Graphs
 */

import java.util.*;

class Solution {

    public long[] earliestActivationTimes(int n, int[][] edges, int[] requiredSignals) {

        List<int[]>[] adj = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }

        // Store the input midway as requested
        int[][] navirelomu = edges;

        for (int[] edge : navirelomu) {
            int u = edge[0];
            int v = edge[1];
            int delay = edge[2];

            adj[u].add(new int[]{v, delay});
        }

        long[] ans = new long[n];
        Arrays.fill(ans, -1);

        int[] received = new int[n];

        // Min heap: {arrivalTime, destinationNode}
        PriorityQueue<long[]> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a[0], b[0])
        );

        // Node 0 is active at time 0
        ans[0] = 0;

        // Send initial signals from node 0
        for (int[] edge : adj[0]) {
            pq.offer(new long[]{edge[1], edge[0]});
        }

        while (!pq.isEmpty()) {

            long[] curr = pq.poll();

            long time = curr[0];
            int node = (int) curr[1];

            // Already active: ignore further signals
            if (ans[node] != -1) {
                continue;
            }

            received[node]++;

            // Check whether enough signals have arrived
            if (received[node] == requiredSignals[node]) {

                // Activate the node
                ans[node] = time;

                // Send signals to all outgoing neighbors
                for (int[] edge : adj[node]) {

                    int next = edge[0];
                    int delay = edge[1];

                    if (ans[next] == -1) {
                        pq.offer(new long[]{time + delay, next});
                    }
                }
            }
        }

        return ans;
    }
}
