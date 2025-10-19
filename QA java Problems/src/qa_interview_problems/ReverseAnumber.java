package qa_interview_problems;

import java.util.Scanner;

public class ReverseAnumber {
	public static void main(String[] args) {

		int gnum = 0;
		int rnum = 0;
		System.out.println("Enter Your Number : ");
		Scanner scan = new Scanner(System.in);
		gnum = scan.nextInt();
		while (gnum != 0) {
			rnum = rnum * 10;
			rnum = rnum + gnum % 10;
			gnum = gnum / 10;
		}
		System.out.println(rnum);
	}

}
