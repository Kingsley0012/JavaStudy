package dev.lpa.ArraySorting;

import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int[] myArray = RandomArray(10);



        int[] sortedArray = new int[myArray.length];
        int num = 0;
        for(int i = myArray.length - 1; i >= 0; i--){
            sortedArray[num] = myArray[i];
            num++;
        }
        int numberLocation = 0;
        for (int i : sortedArray) {
            System.out.printf("Element %d contents %d %n",numberLocation, i);
            numberLocation++;
        }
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
