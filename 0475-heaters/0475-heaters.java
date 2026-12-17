class Solution {
    public int findRadius(int[] houses, int[] heaters) {
        Arrays.sort(houses);
        Arrays.sort(heaters);
        int maxRange = 0;
        int j = 0;
        for (int o = 0; o < houses.length; o++) {
            int diff = Math.abs(houses[o] - heaters[j]);
            while (j + 1 < heaters.length && (Math.abs(heaters[j + 1] - houses[o]) <= diff)) {
                    diff = Math.abs(heaters[j + 1] - houses[o]);
                    j++;
            }
            maxRange = Math.max(maxRange, diff);
        }

        return maxRange;
    }
}