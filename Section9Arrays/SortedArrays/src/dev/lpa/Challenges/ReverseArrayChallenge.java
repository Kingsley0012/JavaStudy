package dev.lpa.Challenges;

import java.util.Arrays;

public class ReverseArrayChallenge {
    static void main() {
        int[] myArray = {1,2,3,4,5};
        System.out.println(Arrays.toString(myArray));
        reverse(myArray);
        System.out.println(Arrays.toString(myArray));
    }
    private static void reverse(int[] array) {
//        int[] reversedArray = new int[array.length];
//        for(int i = 0; i < reversedArray.length; i++){
//            reversedArray[i] = array[array.length - i - 1];
//        }
//        array = reversedArray;
//        System.out.println(Arrays.toString(reversedArray));
        int cloneInt = 0;
        for (int i = 0; i < array.length/2; i++) {
            cloneInt = array[i];
            array[i] = array[array.length - i - 1];
            array[array.length - i - 1] = cloneInt;
        }
    }
}
