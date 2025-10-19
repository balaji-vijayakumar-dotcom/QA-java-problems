package qa_interview_problems;

import java.util.Scanner;

public class Patten {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the Number Of Lines : ");
		int numofline = scan.nextInt();
		int row, clm = 0;

		for (row = 0; row < numofline; row++) {
			for (clm = 0; clm <= row; clm++) {
				System.out.print("* ");
			}
			System.out.println();
		}

		Scanner scn = new Scanner(System.in);
		System.out.println("Enter The Number : ");
		int limit;
		limit = scn.nextInt();
		int snum = 1;
		int rw, cm;
		for (rw = 0; rw < limit; rw++) {
			for (cm = 0; cm <= rw; cm++) {
				System.out.print(snum + " ");
				snum = snum + 1;
			}
			System.out.println();
		}

	}

}
