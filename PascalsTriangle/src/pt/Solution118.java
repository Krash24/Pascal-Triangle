package pt;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Solution118 { 
	
	public static void main(String[]args) {
		Scanner scan = new Scanner(System.in); 
		int numRows = scan.nextInt();
		System.out.println(generate(numRows));
		
	}
	
	public static List<List<Integer>> generate(int numRows) {
		List<List<Integer>> result = new ArrayList<>(); // create a list that takes count of no of rows
		if(numRows == 0) {
			return result; // if there is no rows, return the result list
		} 
		
		List<Integer> firstRow = new ArrayList<>(); // create the first row
		firstRow.add(1); //add 1 as the initial element of the row.
		result.add(firstRow); // add the first row to the result list.
		
		if(numRows == 1) {
			return result;
		} 
		
		for(int i = 1; i < numRows; i++) {
			List<Integer> prevRow = result.get(i - 1); // retrieve the element from the previous row.
			
			// Start the next row 
			ArrayList<Integer> row = new ArrayList<>(); 
			row.add(1); 
			for(int j = 0; j < i - 1; j++) {
				row.add(prevRow.get(j) + prevRow.get(j + 1)); // add the elements from the previous row together to produce the sum in the current row.
			} 
			row.add(1); // add 1 in the last element of the current row.
			
			// Add this new row to the final result
			result.add(row);
		
		}
		 
		return result;
		
	}
}