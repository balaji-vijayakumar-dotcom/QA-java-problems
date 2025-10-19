package qa_interview_problems;

public class count_integer {
	public static void main(String[]args) {
		
		int num = 1234;
		int a = 0;
		int b = 1;
		for(int i = 0;i < num;i++) {
			a = num % 10;
			b = b+a;
			num = num/10;
		}
		System.out.println(b);
	}

}
