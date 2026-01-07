import problem_3SUM.TwoPointersCode;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        //3SUM problem
        TwoPointersCode twoPointersCode = new TwoPointersCode();
        System.out.println("Sorted Array ::: ");
        TwoPointersCode.printArray(new int[]{
                0,-4,-5,3,1,3,4,2,-5,2,4,2,-5});

        //method call
        List<List<Integer>> result = twoPointersCode.threeSum(new int[]{
                0,-4,-5,3,1,3,4,2,-5,2,4,2,-5});
        System.out.println("Result Triplets : "+result);


        }
}