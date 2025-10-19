package qa_interview_problems;

public class LengthofString {
	public static void main(String[] args) {

		String gnum = "Laxminarayana";
		System.out.println(gnum.length());
		char[] chr = gnum.toCharArray();
		int length = 0;
		for (char c : chr) {
			length++;
		}
		System.out.println(length);
	}

}
