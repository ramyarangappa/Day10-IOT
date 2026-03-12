package SubsetRecursion;
import java.util.*;
public class Subset {

        public static void generateSubsets(int[] arr, int index, List<Integer> current) {

            // Base condition: if index reaches array length
            if (index == arr.length) {
                System.out.println(current);
                return;
            }

            // Include the current element
            current.add(arr[index]);
            generateSubsets(arr, index + 1, current);

            // Exclude the current element (backtrack)
            current.remove(current.size() - 1);
            generateSubsets(arr, index + 1, current);
        }

        public static void main(String[] args) {
            int[] arr = {1, 2, 3};
            List<Integer> current = new ArrayList<>();

            System.out.println("Subsets are:");
            generateSubsets(arr, 0, current);
        }
    }
