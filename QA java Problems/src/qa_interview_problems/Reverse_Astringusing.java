package qa_interview_problems;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Reverse_Astringusing {

	public void UsingBuffer() {

		String name = "narayana";
		StringBuffer buffer = new StringBuffer();
		buffer.append(name);
		System.out.println("using buffer:" + buffer.reverse());
	}

	public void UsingOwnLogic() {

		String name = "narayana";
		char[] arr = name.toCharArray();
		String reverse = "";
		for (int i = name.length() - 1; i >= 0; i--) {
			reverse = reverse + arr[i];
		}
		System.out.println("using negative iteration:" + reverse);
	}

	public void Collections() {
		String name = "narayana";
		char[] arr = name.toCharArray();
		List<Character> list = new ArrayList<Character>();
		for (Character character : arr) {
			list.add(character);
		}
		java.util.Collections.reverse(list);
		ListIterator iterator = list.listIterator();
		while (iterator.hasNext()) {
			System.out.print(iterator.next());
		}
	}

	public static void main(String[] args) {

		Reverse_Astringusing aString = new Reverse_Astringusing();
		aString.UsingBuffer();
		aString.UsingOwnLogic();
		aString.Collections();
	}

}
