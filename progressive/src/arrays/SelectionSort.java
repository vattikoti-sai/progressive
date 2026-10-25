package arrays;

import java.util.Arrays;
//time complexity : o(n ^ 2)
// space complexity : o(1)
public class SelectionSort {

	public static void main(String[] args) {

		int [] arr= {10,9,8,5};
		for(int i=0;i<arr.length-1;i++) {
			int minindex=i;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[j]<arr[minindex]) {
					minindex=j;
				}
			}
			int temp=arr[i];
			arr[i]=arr[minindex];
			arr[minindex]=temp;
		}
		System.out.println(Arrays.toString(arr));
		
		
	}

}
