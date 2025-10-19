package qa_interview_problems;

public class Stringmethods {

	public static void main(String[] args) {
	
		String str = "hello im java";
		String[] sp = str.split(" ");
		for (String stng : sp) {
			
			System.out.println("split method : "+stng);
			
		}
		
		int num = 100;
		System.out.println("int to String : "+String.valueOf(num));
		
		String place = "annanagar";
		System.out.println("last index value : "+place.lastIndexOf("a"));
		System.out.println("end with value : "+place.endsWith("a"));
		
		String sg = "annatower";
		System.out.println("starts with value : "+sg.startsWith("a"));
		
		String c1 = "sweet";
		String c2 = "home";
		System.out.println("joind : "+c1.contains(c2));
		
		String name = " helloworld ";
		System.out.println("trim the space : "+name.trim());

	}

}
