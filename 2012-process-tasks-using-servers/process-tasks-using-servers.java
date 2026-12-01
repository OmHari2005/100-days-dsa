import java.util.PriorityQueue;

class Solution {
    public int[] assignTasks(int[] servers, int[] tasks) {
        int n = servers.length;
        int m = tasks.length;

        PriorityQueue<int[]> freeServers =
            new PriorityQueue<>((a, b) -> {
                if (a[0] != b[0]) return a[0] - b[0];
                return a[1] - b[1];
            });
        PriorityQueue<long[]> busyServers =
            new PriorityQueue<>((a, b) -> {
                if (a[0] != b[0]) return Long.compare(a[0], b[0]);
                if (a[1] != b[1]) return Long.compare(a[1], b[1]);
                return Long.compare(a[2], b[2]);
            });

        for (int i = 0; i < n; i++) {
            freeServers.offer(new int[]{servers[i], i});
        }

        int[] ans = new int[m];

        long time = 0;

        for (int j = 0; j < m; j++) {
            time = Math.max(time, j);

            while (!busyServers.isEmpty() && busyServers.peek()[0] <= time) {
                long[] server = busyServers.poll();
                freeServers.offer(new int[]{(int) server[1], (int) server[2]});
            }
            if (freeServers.isEmpty()) {
                time = busyServers.peek()[0];

                while (!busyServers.isEmpty() && busyServers.peek()[0] <= time) {
                    long[] server = busyServers.poll();
                    freeServers.offer(new int[]{(int) server[1], (int) server[2]});
                }
            }
            int[] server = freeServers.poll();
            int serverIndex = server[1];

            ans[j] = serverIndex;

            busyServers.offer(new long[]{
                time + tasks[j],
                servers[serverIndex],
                serverIndex
            });
        }

        return ans;
    }
}