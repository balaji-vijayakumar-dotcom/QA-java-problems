package qa_interview_problems;

import java.util.Scanner;

public class Reverse_Astring {

	public void Reverse() {
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter The Name : ");
		String in = scan.nextLine();
		char ch;
		String rev = "";
		for (int i = 0; i < in.length(); i++) {
			ch = in.charAt(i);
			rev = ch + rev;
		}
		System.out.println(rev);
	}

	public void ReverseEachWord(String inString) {
		String[] words = inString.split(" ");
		String revString = "";
		for (int i = 0; i < words.length; i++) {
			String word = words[i];
			String revs = "";
			char cr;
			for (int j = 0; j < word.length(); j++) {
				cr = word.charAt(j);
				revs = cr + revs;
			}
			revString = revString + revs + " ";
		}
		System.out.println(inString);
		System.out.println(revString);
	}

	public static void main(String[] args) {

		Reverse_Astring rs = new Reverse_Astring();
		rs.Reverse();
		rs.ReverseEachWord("Java Is Good Programming Language");

	}

}
