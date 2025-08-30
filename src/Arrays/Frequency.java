package Arrays;

public class Frequency {
    public static void main(String[] args) {
        int[] arr = {10, 10, 21, 10, 3, 10, 45, 25, 45, 3, 25};
        System.out.println("Array:");
        for(int num : arr){
            System.out.print(num+",");
        }
        System.out.printf("");
        // Frequency array
        int[] freq = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            freq[i] = -1; // mark unprocessed
        }
        // Count frequency
        for (int i = 0; i < arr.length; i++) {
            if (freq[i] != -1) {
                continue; // already counted
            }
            int count = 1;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                    freq[j] = 0; // mark as counted
                }
            }
            freq[i] = count;
        }
        // Display frequencies
        System.out.println("Frequencies of elements:");
        for (int i = 0; i < arr.length; i++) {
            if (freq[i] != 0) {
                System.out.println(arr[i] + " occurs " + freq[i] + " time(s)");
            }
        }
    }
}
