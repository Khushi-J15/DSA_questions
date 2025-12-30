import java.util.HashMap;
    // O(n)
class A{ // majority elements [HashMap]
    // (key,value) => (number, frequency)
    public static void majorityElements(int nums[]){
        HashMap<Integer,Integer> map = new HashMap<>(); 
        int n = nums.length;
        for(int i=0; i<n; i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i],map.get(nums[i])+1);
            }
            else{
                map.put(nums[i],1);
            }
        } 

        for(int key: map.keySet()){
            if(map.get(key) > n/3){ // if(frequency > n/3)
                System.out.println(key);
            }
        }
    }

    public static void main(String[] args){
        // int[] nums = {1,3,2,5,1,3,1,5,1}; // 1
        int[] nums = {1,2,1,}; // n/3 => 2/3 => 0[frequency]
        majorityElements(nums);
    }
}

//1
//2