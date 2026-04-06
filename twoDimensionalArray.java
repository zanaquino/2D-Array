package aquino;

public class twoDimensionalArray {
	public static void main(String[]args) {
	
	int numbers[][] = {{100,200,300,300},{10,20,30,40},{1,2,3,4},{5,15,30,90}};
	System.out.println("2D Array");
	for (int x = 0; x < numbers.length; x++) {
		for(int y = 0; y < numbers[x].length; y++) {
		System.out.print(numbers[x][y] + " ");
			} System.out.println("");
			
		}
	numbers [3][1] = 99;
	System.out.println(numbers[3][1]);
	
	for (int x = 0; x < numbers.length; x++) {
		for (int y = 0; y < numbers[x].length; y++) {
	    System.out.print(numbers[x][y] + " ");
	} System.out.println(" ");
	}
	}
}
