import java.util.ArrayList;
import java.util.Arrays;

public class examples {

    public static int findSmallest(ArrayList<Integer> arr){

        int smallest = arr.get(0);
        int smallest_index = 0;

        for(int i=0;i<arr.size();i++){
            if(arr.get(i)<smallest){
                smallest = arr.get(i);
                smallest_index = i;
            }
        }

        return smallest_index;

    }

    public static ArrayList<Integer> selectionSort(ArrayList<Integer> arr){
        ArrayList<Integer> list = new ArrayList<>();
        int size = arr.size();

        for(int i=0;i< size ;i++){

            int smallestIndex = findSmallest(arr);
           list.add(arr.remove(smallestIndex));

        }

        return list;
    }

    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(5, 3, 6, 2, 10));
        System.out.println("Listas Ordenadas: " + selectionSort(numbers));


    }
}