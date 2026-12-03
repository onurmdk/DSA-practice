public class Solution_121 {
    public int maxProfit2(int[] prices) { // O(n^2)
        int maxKar=0;
        int sayi;
        int value_i=0, value_j=0;
        for(int i = 0; i <prices.length;i++){
            sayi = prices[i];
            for(int j=i+1; j < prices.length; j++){
                if(sayi < prices[j]){
                    if(maxKar < prices[j] - sayi){
                        maxKar = prices[j] - sayi;
                        value_i = i;
                        value_j = j;
                    }
                }
                else{
                    break;
                }
            }
        }
        if(maxKar == 0){
            System.out.println("In this case, no transactions are done and the max profit = 0.");
        }
        else{
            System.out.println("Buy day =>" + (value_i+1) +" sell day =>" + (value_j+1) +" Max profit = "+maxKar);
        }
        return maxKar;
    }
    // Zaman O(n) Alan O(1) Her zaman sadece 4 degisken olusturuyoruz.
    // Bu problemde max kari hesapladik. Dizide gezip o ana kadarki en ucuz fiyat mi diye kontrol ediyoruz ardindan kari hesaplayip maxKar ile kiyasliyoruz.
    public int maxProfit(int[] prices){
        int maxKar = 0;
        int kar = 0;
        int enUcuz = prices[0];
        for (int i = 0 ; i < prices.length ; i++){
            if (enUcuz > prices[i]){
                enUcuz = prices[i];
            }
            kar = prices[i] - enUcuz;
            if (maxKar < kar){
                maxKar = kar;
            }
        }
        return maxKar;
    }


}
