package Practice_Tasks;

public class ForLoopTask {

	public static void main(String[] args) {

		int a = 3;
		int b = 5;

		for (int i = 1; i <= 50; i++) {

			System.out.println(i);

			if (i % a == 0 && i % b == 0) {
				System.out.println("FIZZ AND BUZZ");
			} else if (i % a == 0) {
				System.out.println("FIZZ");
			} else if (i % b == 0) {
				System.out.println("BUZZ");
			} else {
				System.out.println("Not divisible by 3 and 5");
			}
		}
	}

}
