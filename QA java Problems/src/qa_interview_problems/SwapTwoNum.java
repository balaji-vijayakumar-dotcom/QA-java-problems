package qa_interview_problems;

public class SwapTwoNum {

	public void withthirdvariable() {

		int mySalary = 20;
		int superierSalary = 50;

		System.out.println("Before Swapping" + " Mine : " + mySalary + " Superior : " + superierSalary);

		int temp = mySalary;
		mySalary = superierSalary;
		superierSalary = temp;

		System.out.println("After Swapping" + " Mine : " + mySalary + " Superior : " + superierSalary);
	}

	public void withoutThirdVariable() {

		int first = 20;
		int second = 50;
		System.out.println("Before Swapping" + " first : " + first + " second : " + second);
		first = first - second;
		second = first + second;
		first = second - first;
		System.out.println("After Swapping" + " first : " + first + " second : " + second);
	}

	public static void main(String[] args) {

		SwapTwoNum num = new SwapTwoNum();
		num.withthirdvariable();
		num.withoutThirdVariable();

	}

}
