// Fruits into Baskets 
// longest common subarray
// sliding window 
// k = number of baskets

import java.util.*;

class Fruits{

    public static int solve(int[] arr, int k){
        int left = 0, right = 0, maxLen = 0;

        Map<Integer, Integer> map = new HashMap<>();

        while(right < arr.length){
            map.put(arr[right], map.getOrDefault(arr[right], 0) + 1);

            if(map.size() > k){
                while(map.size() > k){
                    map.put(arr[left], map.get(arr[left]) - 1);
                    if(map.get(arr[left]) == 0){
                        map.remove(arr[left]);
                    }
                    
                    left++;
                }
            }

            if(map.size() <= k){
                maxLen = Math.max(maxLen, right - left + 1);
            }

            right++;
        }

        return maxLen;
    }

    public static void main(String[] args){
        int[] arr = {3,3,3,1,2,1,1,2,3,3,4};

        System.out.println(solve(arr, 2));
    }
}