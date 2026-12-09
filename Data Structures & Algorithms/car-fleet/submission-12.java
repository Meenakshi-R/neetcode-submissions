class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        TreeMap<Integer, Double> fleets = new TreeMap<>(Collections.reverseOrder());
        int n = position.length;

        for (int i=0; i<n; i++) {
            fleets.put(position[i], (double) (target-position[i])/speed[i]);
        }
        int result = 0;
        double time = 0;
        for (double currentTime : fleets.values()) {
            if (currentTime > time) {
                time = currentTime;
                result++;
            }
        }
        return result;
    }
}