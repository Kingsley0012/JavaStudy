import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int[] myArray = RandomArray(10);
        System.out.println(Arrays.toString(myArray));
        Arrays.sort(myArray);
        System.out.println(Arrays.toString(myArray));


        int[] sortedArray = new int[myArray.length];
        int num = 0;
        for(int i = myArray.length - 1; i >= 0; i--){
            sortedArray[num] = myArray[i];
            num++;
        }
        System.out.println(Arrays.toString(sortedArray));
    }
    public static int[] RandomArray(int arrayLength){
        Random random = new Random();
        int[] newArray = new int[arrayLength];
        for (int i = 0; i < arrayLength; i++) {
            newArray[i] = random.nextInt(100);
        }
        return newArray;
    }
}
