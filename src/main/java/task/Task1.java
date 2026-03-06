package task;

import java.util.Arrays;

public class Task1 {
    public static void solve(int n) {
        var randomNumbers = getRandomNumbers(n, -100, 100);
        System.out.println(Arrays.toString(randomNumbers));
        System.out.println(getMaxAbs(randomNumbers));
    }

    private static int[] getRandomNumbers(int n, int min, int max) {
        var randomNumbers = new int[n];
        for (var i = 0; i < randomNumbers.length; i++) {
            randomNumbers[i] = (int)(Math.random() * (max - min + 1) + min);
        }
        return randomNumbers;
    }

    private static int getMaxAbs(int[] numbers) {
        int maxAbs = 0;
        for (var number : numbers) {
            int abs = Math.abs(number);
            if (abs > maxAbs) {
                maxAbs = abs;
            }
        }
        return maxAbs;
    }
}