package Arrays;
	import java.util.HashMap;

	public class TwoSum {
	    public static void main(String[] args) {
	        int[] nums = {2, 7, 11, 13};
	        int target = 9;

	        // Call the function
	        twoSum(nums, target);
	    }

	    public static void twoSum(int[] nums, int target) {
	        // HashMap to store number and its index
	        HashMap<Integer, Integer> map = new HashMap<>();

	        for (int i = 0; i < nums.length; i++) {
	            int complement = target - nums[i];

	            // If complement exists in map, print result
	            if (map.containsKey(complement)) {
	                System.out.println("Indices: [" + map.get(complement) + ", " + i + "]");
	                System.out.println("Numbers: [" + nums[map.get(complement)] + ", " + nums[i] + "]");
	                return;
	            }

	            // Store current number and index
	            map.put(nums[i], i);
	        }

	        System.out.println("No two numbers add up to the target.");
	    }
	}



