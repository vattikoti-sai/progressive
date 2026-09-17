package arrays;

import java.util.Scanner;

public class SmallestElement {

	static Scanner sc = new Scanner (System.in);

	static int[] input_to_array(int n) {
		
		int [] arr = new int [n]; 
		System.out.println("enter elements in arrays of size: " +n);
		for(int i=0;i<n;i++) {
			arr[i]=sc.nextInt();
			
		}
		
		
		return arr;
	}
	
	static void output(int []arr) {
		int min=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(arr[i]<min) {
				min=arr[i];
			}
		}
		System.out.println(" The min element in an array is : "+min);
	}
	
	
	
	
	
	public static void main(String[] args) {
		System.out.println("enter array size : ");
		
		int n=sc.nextInt();
		
		int [] res=input_to_array(n);
		output(res);
		
				}

}
