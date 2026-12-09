class Solution {
    public int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE, max = 0;
        for (int price : prices) {
            minPrice = Math.min(minPrice, price);
            max = Math.max(max, price-minPrice);
        }
        return max;
    }
}
