package codilityUtils.arrayProblems;

public class TwoSumProblem {



    public int[] twoSum(int[] nums, int target) {
            for (int i = 0; i < nums.length; i++) {
                for (int j = i + 1; j < nums.length; j++) {
                    if (nums[i] + nums[j] == target) {
                        return new int[]{i, j};
                    }
                }
            }
            return new int[]{};
        }


    public static void main(String[] args) {
        TwoSumProblem twoSumProblem = new TwoSumProblem();
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        int[] result = twoSumProblem.twoSum(nums, target);
        System.out.println("Indices: " + result[0] + ", " + result[1]);
    }
}
