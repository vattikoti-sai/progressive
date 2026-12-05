package patterns;

public class Pattern2 {
	
	public static void pattern(int n) {
	
	for(int i=n;i>0;i--) {
		for(int j=i;j>0;j--) {
			System.out.print("*");
		}System.out.println();
	}
	
	}
	

void main(String[] args) {
		// TODO Auto-generated method stub
	pattern( 5);
	}

}
