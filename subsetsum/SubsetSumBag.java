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
        
        int[] set3 = {5, 1, 3};
        int targetSum3 = 7;
        
        System.out.println("Problem 3: Subset with sum " + targetSum3 + " exists: " + subsetSum(set3, targetSum3));

    }

  
    public static boolean subsetSum(int[] set, int targetSum) {
        return subsetSum(set, targetSum, 0);
    }

    // Returns true if set from index on allows to reach targetSum.
    private static boolean subsetSum(int[] set, int targetSum, int index) {
        // TODO: Implement
    	if (targetSum == 0) {
    		return true;
    	}
    	
    	if (index > set.length - 1) {
    		return false;
    	}
    	
    	if (set[index] > targetSum) {
    		return subsetSum(set, targetSum, index + 1);
    	}
    	else {
    		int newTargetSum = targetSum - set[index];
    		return subsetSum(set, newTargetSum, index) || subsetSum(set, targetSum, index + 1);
    	}
    }
    
}
