/**
 * 
 */
package subsetsum;

public class SubsetSumBag {
	
    public static void main(String[] args) {
        int[] set = {3, 34,  12, 5, 2};
        int targetSum = 11;

        System.out.println("Problem 1: Subset with sum " + targetSum + " exists: " + subsetSum(set, targetSum));

        
        int[] set2 = {34, 4, 12, 6};
        int targetSum2 = 9;

        System.out.println("Problem 2: Subset with sum " + targetSum2 + " exists: " + subsetSum(set2, targetSum2));

    }

  
    public static boolean subsetSum(int[] set, int targetSum) {
        return subsetSum(set, targetSum, 0);
    }

    // Returns true if set from index on allows to reach targetSum.
    private static boolean subsetSum(int[] set, int targetSum, int index) {
        // TODO: Implement
    }
}
