class Solution {
    public int mostBooked(int n, int[][] meetings) {
        Arrays.sort(meetings, (a,b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<Integer> availableRooms = new PriorityQueue<>();
        PriorityQueue<long[]> busyRooms = new PriorityQueue<>(
                                            (a,b) -> a[0] != b[0] ? Long.compare(a[0],b[0]) : 
                                                                    Long.compare(a[1],b[1]));
        int[] meetingsCount = new int[n];
        
        for (int i=0; i<n; i++) {
            availableRooms.offer(i);
        }

        for (int i=0; i<meetings.length; i++) {
            int start = meetings[i][0];
            int end = meetings[i][1];
            int duration = end-start;

            while (!busyRooms.isEmpty() && busyRooms.peek()[0] <= start) {
                availableRooms.offer((int) busyRooms.poll()[1]);
            }

            if (!availableRooms.isEmpty()) {
                int room = availableRooms.poll();
                busyRooms.offer(new long[]{end, room});
                meetingsCount[room]++;
            }
            else {
                long[] leastAvailable = busyRooms.poll();
                int room = (int) leastAvailable[1];
                busyRooms.offer(new long[]{leastAvailable[0] + duration, room});
                meetingsCount[room]++;
            }
        }
        int busyRoom = 0;
        for (int i=1; i<n; i++) {
            if (meetingsCount[i] > meetingsCount[busyRoom]) {
                busyRoom = i;
            }
        }
        return busyRoom;
    }
}