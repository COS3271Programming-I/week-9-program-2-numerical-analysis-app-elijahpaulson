package NumericalAnalysisAPP;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.*;
import java.util.ArrayList;
import java.util.List;

public class NumericalAnalysisAPP {

	public static void main(String[] args) throws FileNotFoundException {
		// get the right file and read it
		File text=new File("/Users/bpaulson/OneDrive - Accruent LLC/Home/"
				+ "Documents/Documents/numberjava.txt");
		Scanner in=new Scanner(text);
		int avg=0;
		int total=0;
		// make a list to add the numbers in the file to
		List<Integer> number=new ArrayList<>();
		while (in.hasNextInt()) {
			int num=in.nextInt();
			number.add(num);
		}
		// calculate the total and average
		int numbers=number.size();
		for (int i=0;i<numbers;i++) {
			total=total+number.get(i);
			avg=total/numbers;
		}
		// get the max and min
		int max=Collections.max(number);
		int min=Collections.min(number);
		// display and close
		System.out.println("Amount of numbers: "+numbers+"\nAverage: "+
				avg+"\nMaximum: "+max+"\nMinimum: "+min+"\nRange: "+max+"-"+min);
		in.close();

	}

}
