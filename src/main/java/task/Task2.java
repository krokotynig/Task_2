package task;

import java.util.ArrayList;

public class Task2 {
    public static void solve(int n) {
        var randomNumbers = getRandomNumbers(n);
        System.out.println(randomNumbers);
        quickSort(randomNumbers, 0, n - 1);
        System.out.println(randomNumbers);
    }

    private static ArrayList<Double> getRandomNumbers(int n) {
        var randomNumbers = new ArrayList<Double>(n);
        for (var i = 0; i < n; i++) {
            randomNumbers.add(Math.random());
        }
        return randomNumbers;
    }

    private static void quickSort(ArrayList<Double> numbers, int low, int high) {
        if (low < high) {
            int pi = partition(numbers, low, high);
            quickSort(numbers, low, pi - 1);
            quickSort(numbers, pi + 1, high);
        }
    }

    private static int partition(ArrayList<Double> numbers, int low, int high) {
        double pivot = numbers.get(high);
        int i = (low - 1);
        
        for (int j = low; j < high; j++) {
            if (numbers.get(j) < pivot) {
                i++;
  
                double temp = numbers.get(i);
                numbers.set(i, numbers.get(j));
                numbers.set(j, temp);
            }
        }
        
        double temp = numbers.get(i + 1);
        numbers.set(i + 1, numbers.get(high));
        numbers.set(high, temp);
        
        return i + 1;
    }
}