import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        int[] data = {1, 2, 3, 4, 5, 6};
        int n = data.length;

        System.out.print("Masukkan jumlah langkah rotasi (k): ");
        int k = input.nextInt();

        k = k % n;

        reverse(data, 0, n - 1);      
        reverse(data, 0, k - 1);  
        reverse(data, k, n - 1);
    
        System.out.print("Array setelah rotasi: ");
        for (int num : data) {
            System.out.print(num + " ");
        }
        System.out.println();

        input.close();
    }

    private static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
}

