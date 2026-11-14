package arrays;

public class WaterContainer {
	
	
	static int MaxWater(int[] heights) {
		int max1=0;
        int max2;
		for(int i=0;i<heights.length-1;i++) {
     	   for(int j=i+1;j<heights.length;j++) {
     		  int width= j-i;
     		  int height=Math.min(heights[i],heights[j]);
     		   max2=width*height;
     		  if(max2>max1) {
     			  max1=max2;
     		  }
     	   }
        }
		return max1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] heights = {1, 8, 6, 2, 5, 4, 8, 3, 7};
            System.out.println(MaxWater(heights));
           
          
	}

}
