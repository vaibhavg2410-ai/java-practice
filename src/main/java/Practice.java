import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Practice {

    public static void reverseArray(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            // Swap
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }

    public static List<Integer> reverseList(List<Integer> list){

        Collections.reverse(list);

        return list;
    }

    public static void main(String[] args){
        int[] arr = {1, 2, 3, 4, 5, 6};
        reverseArray(arr);
        System.out.println(Arrays.toString(arr));

        List<Integer> list = Arrays.asList(1,2,3,4,5,6);
        System.out.println(reverseList(list).toString());
    }
}
