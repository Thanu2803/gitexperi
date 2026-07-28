import java.util.*;

public class Main {

    public static List<String> convertAndSort(String[] arr) {
       
        List<String> list = new ArrayList<>(Arrays.asList(arr));

       
        Collections.sort(list);

        return list;
    }

    public static void main(String[] args) {
        String[] arr = {"Banana", "Apple", "Mango", "Orange"};

        List<String> result = convertAndSort(arr);

        System.out.println(result);
    }
}
