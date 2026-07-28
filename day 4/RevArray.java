import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RevArray {
    public static void main(String[] args) {
          List<String> list = new ArrayList<>(
            Arrays.asList("A", "B", "C", "D")
        );
         int left = 0;
        int right = list.size() - 1;

        while (left < right) {
            String temp = list.get(left);
            list.set(left, list.get(right));
            list.set(right, temp);

            left++;
            right--;
        }

        System.out.println(list);
    }
}
    
