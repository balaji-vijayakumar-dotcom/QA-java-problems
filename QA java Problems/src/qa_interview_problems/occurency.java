package qa_interview_problems;

public class occurency {
	public static void main(String[]args) {
		
		String name = "narayana";
		int count = 0;
		char scarch = 'a';
		for(int i = 0;i < name.length();i++) {
			if(name.charAt(i) == scarch) {
				count = count+1;
			}
		}
		System.out.println(count);
	}

}
