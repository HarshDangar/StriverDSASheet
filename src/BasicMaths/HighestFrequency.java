package BasicMaths;

import java.util.HashMap;

public class HighestFrequency {
    public static void main(String[] args) {
        int[] array = {10, 5, 10, 15, 15, 5};
        frequency(array);
    }

    private static void frequency(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int maxFreq = 0;
        int maxEle = 0;

        for (int num: nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);

            if (map.get(num) > maxFreq) {
                maxFreq = map.get(num);
                maxEle = num;
            }
        }

        System.out.println("The highest frequency element is: " + maxEle);
    }
}
