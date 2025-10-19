package qa_interview_problems;

public class Regex {
	public static void main(String[]args) {
		
		String word = "we/you/me";
		String[] word1 = word.split("/");
		for (String word2 : word1) {
			System.out.println(word2);
		}
	}

}
