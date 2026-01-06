
import java.util.Scanner;

public class RotateArrayLeftKPosition {
    public static void reverse(int[] nums, int i, int j) {
        while (i < j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }
    }

    public static void reverseleft(int[] nums, int k) {
        int n = nums.length;
        k = k % n;
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
        reverse(nums, 0, n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size");

        int n = sc.nextInt();

        int[] nums = new int[n];
        System.out.println("enter the number");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        System.out.println("enter the K element");
        int k = sc.nextInt();

        reverseleft(nums, k);

        for (int x : nums) {
            System.out.println(x + " ");
        }

    }

}
