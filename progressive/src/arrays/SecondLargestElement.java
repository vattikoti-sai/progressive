package arrays;

public class SecondLargestElement {

	public static void main(String args[]) {
		int [] arr = {40, 50, 55, 70};
		
		int second_max=0;
		int max=arr[0];
		for(int i=0;i<arr.length-1;i++) {
			if(max<arr[i+1]) {
				second_max=max;
				max=arr[i+1];
			}else if (arr[i+1] > second_max && arr[i+1] < max) {
                second_max = arr[i+1];
            }
		}
		System.out.println(second_max);
		
	}

}
