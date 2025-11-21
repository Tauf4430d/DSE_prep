public class buySell {
  public static void func(int[] price) {
    int maxProfit = 0;
    int buyPrice = price[0];

    for(int i=1; i<price.length; i++) {
      if(buyPrice < price[i]) {
        maxProfit = Math.max(price[i] - buyPrice, maxProfit);
      }else {
        buyPrice = price[i];
      }
    }
    System.out.println("The Maximum Profit would be: "+maxProfit);
  }
  public static void main(String[] args) {
    int price[] = {6,5,2,5};
    func(price);
  }
}
