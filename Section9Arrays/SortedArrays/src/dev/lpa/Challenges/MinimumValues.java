package dev.lpa.Challenges;

import java.util.Arrays;
import java.util.Scanner;

public class MinimumValues {
    public static void main(String[] args) {
        int[] MyArray = UserArray();
        System.out.println(Arrays.toString(MyArray));
        System.out.println(findMin(MyArray));

    }
    private static int[] UserArray() {
        Scanner input = new Scanner(System.in);
//        int[] myArray = new int[ArraySize];
//        for(int i = 0; i < ArraySize; i++){
//            System.out.print("--> ");
//            String SInt =  input.nextLine();
//            int userValue = Integer.parseInt(SInt);
//            myArray[i] = userValue;
//        }
        System.out.println("Enter the elements of the array and separate it by a comma: ");
        String SArray = input.nextLine();

        String[] MySArray = SArray.split(",");
        int[] myArray = new int[MySArray.length];
        for (int i = 0; i < MySArray.length; i++) {
            myArray[i] = Integer.parseInt(MySArray[i].trim());
        }

        return myArray;
    }

    private static int findMin(int[] userArray){
        int min = userArray[0];
        for(int userMin:  userArray){
            if(userMin < min){
                min = userMin;
            }
        }
        return min;
    }
}
