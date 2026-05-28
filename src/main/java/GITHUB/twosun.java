package GITHUB;

import java.util.HashMap;
import java.util.Map;

public class twosun {
public static int[] twoSum(int[] nums, int target) {
    Map<Integer,Integer> map= new HashMap<>();
    for(int i=0;i< nums.length;i++)
    {
        int c= target - nums[i];
        if(map.containsKey(c))
        {
          return  new int []{map.get(c),i};
        }
        map.put(nums[i],i);
    }

    return new int[]{};
}

public static void main(String[] args)
{
	int [] nums = { 2, 5, 7,15};
	int target =9;
	int[] result = null; 
	try {
	result = twoSum(nums, target);
	} catch (Exception e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	//String[] result;
	System.out.println("Output: " + result[0]+ ","+ result[1]);
	}
	
	
}

