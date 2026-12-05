package Dsa;

public class Stocks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] prices = {7, 1, 5, 3, 6, 4};
		
		int max_big=0;
		int buy_day=0;
		int sell_day=0;
		for(int i=0;i<prices.length;i++) {
			for(int j=i+1;j<prices.length;j++) {
				int max=prices[j]-prices[i];
				if(max>max_big) {
					max_big=max;
					buy_day=prices[i];
					sell_day=prices[j];
				}
				
			}
		}
		System.out.println("most profit is : "+max_big+", buy day is "+buy_day+",sell day is : "+sell_day);
	}

}
