import java.util.HashMap;
import java.util.Map;

public class Solution_1 {
    // Zaman O(n^2) Alan O(n^2)
    public int[] twoSumBruteForce(int[] nums, int target) {
        int[] valueIndex,notFound = new int[0];
        for (int i = 0; i < nums.length - 1; i++){
            for (int j = i + 1; j < nums.length; j++){
                if (nums[i] + nums[j] == target){
                    valueIndex = new int[]{i, j};
                    return valueIndex;
                }
            }
        }
        return notFound;
    }
    // Zaman O(n) Alan O(n)
    // Dizide gezerek her biri icin aranan degeri hesaplayip mapte var mi bakiyoruz ardindan yoksa mevcut sayi ve indexi mape yolluyoruz boylece eslesmeyi bulana kadar surec suruyor
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> map = new HashMap<>();
        int aranan;
        int[] valueIndex = new int[2];
        for (int i = 0; i<nums.length; i++){
            aranan = target - nums[i];
            if(map.containsKey(aranan)){
                valueIndex[0] = i;
                valueIndex[1] = map.get(aranan);
                return valueIndex;
            }
            map.put(nums[i],i);
        }
        return valueIndex;
    }
}
