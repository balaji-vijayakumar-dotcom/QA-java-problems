package qa_interview_problems;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SmallestnuminArray {

	Integer gnum[] = { 8, 2, 9, 4, 5 };

	public void findSmallest() {
		int smallest = Integer.MAX_VALUE;
		for (int i = 0; i < gnum.length; i++) {
			if (gnum[i] < smallest) {
				smallest = gnum[i];
			}
		}
		System.out.println("smallest num : " + smallest);
	}

	public void usingArray() {
		Arrays.sort(gnum);
		System.out.println(gnum[0]);
	}

	public void usingCollections() {

		List<Integer> list = Arrays.asList(gnum);
		Collections.sort(list);
		int smallest = list.get(0);
		System.out.println(smallest);
	}

	public static void main(String[] args) {

		SmallestnuminArray arr = new SmallestnuminArray();
		arr.findSmallest();
		arr.usingArray();
		arr.usingCollections();
	}

}
