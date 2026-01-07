package problem_3SUM;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TwoPointersCode {
    public List<List<Integer>> threeSum(int[] nums) {
        int size = nums.length;
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        for(int i = 0; i <size; i++){
            if(nums[i] != 0){
                break;
            }
            if(i == size-1){
                result.add(Arrays.asList(0,0,0));
                return result;
            }
        }
        int last_i = Integer.MAX_VALUE;
        int last_j = Integer.MIN_VALUE;
        for(int i = 0; i < size; i++){
             if(i-1 >= 0 && nums[i] == nums[i-1]){
                 System.out.println("Skipping i = "+i);
                 continue;
             }
            if(i >= size - 2){
                return result;
            }

            int j = i+1;
            int k = size-1;
            while(j < size && k >= 0 && j < k){
                System.out.println("i : "+i+" j : "+j+" k : "+k);
                if(nums[i] == last_i && nums[j] == last_j){
                    j++;
                }else if(nums[i]+nums[j]+nums[k] == 0){
                    System.out.println("Earlier triplet selected...");
                    List<Integer> triplet = new ArrayList<>();
                    triplet.add(nums[i]);
                    triplet.add(nums[j]);
                    triplet.add(nums[k]);
                    result.add(triplet);
                    last_i = nums[i];
                    last_j = nums[j];
                    j++;

                }else if(nums[i]+ nums[j] + nums[k] > 0){
                    k--;
                }else{
                    j++;
                }
            }
        }

        return result;

    }
    public static void printArray(int[] nums){
        Arrays.sort(nums);
        Arrays.stream(nums).forEach(a -> System.out.print(a+","));
        System.out.println();
    }
}
