import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Solution_217 {
// Bir tam sayı dizisi olan nums verildiğinde,
// dizide herhangi bir değer en az iki kez geçiyorsa true,
// her bir eleman birbirinden farklıysa false döndürün.
    //Brute Froce O(n^2) Alanda Ayni sekilde n^2
    public boolean containsDuplicate2(int[] nums) {
        int counter = 0;
        int num;
        for (int i = 0; i < nums.length; i++){
            num = nums[i];
            for (int j = i + 1; j < nums.length - 1; j++){
                if (num == nums[j]){
                    counter++;
                }
            }
            if (counter >= 1){
                return true;
            }
        }
         return false;
    }
    // Zaman ve Alan O(n)
    // HashSetin contains metodunun tum listeyi gezmemesi avantajini kullanarak zamani kisaltiyoruz.
    public boolean containsDuplicate1(int[] nums) {
        Set<Integer> sayilar = new HashSet<>();//bos olusturuyorum

        for (int i = 0; i < nums.length; i++){
            // Mevcut mu kontrol ardindan ekleme islemi
            if (sayilar.contains(nums[i])){
                return true;
            }
            else {
                sayilar.add(nums[i]);
            }
        }
        return false;
    }
    // Zaman ve Memory = O(n) cozumunun en sade hali
    // HashSetin add metodunun var olani tekrar almayip false dondurme avantajini kullandim. En kotu senaryoda n uzunlugundaki diziyi bir kez gezer.
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> sayilar = new HashSet<>();

        for (int i = 0; i < nums.length; i++){
            if (!sayilar.add(nums[i])){
                return true;
            }
        }
        return false;
    }
    // Dusuk Memory kullanan ancak buyume hizi O(n^2)'den az olan.
    // Zaman: O(n log n), Alan: O(1)
    public boolean containsDuplicate3(int[] nums) {
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 1; i++){
            if (nums[i]==nums[i+1]){
                return true;
            }
        }
        return false;
    }
}
