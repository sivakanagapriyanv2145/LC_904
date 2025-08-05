class Solution {
    public int totalFruit(int[] fruits) {
        int left = 0;
        int max = 0;
        HashMap<Integer, Integer> basket = new HashMap<>();

        for (int right = 0; right < fruits.length; right++) {
            int fruit = fruits[right];
            basket.put(fruit, basket.getOrDefault(fruit, 0) + 1);

            while (basket.size() > 2) {
                int leftFruit = fruits[left];
                basket.put(leftFruit, basket.get(leftFruit) - 1);
                if (basket.get(leftFruit) == 0) {
                    basket.remove(leftFruit);
                }
                left++;
            }

            max = Math.max(max, right - left + 1);
        }

        return max;
    }
}
