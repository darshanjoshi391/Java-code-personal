package loopings;

public class While_loops {

	public static void main(String[] args) {
		// Example print 1 to 10

		int i = 1; // Initialization or starting point

		while (i <= 10) {
			System.out.println(i);
			i++;
		}

		// example 2 print hello message 10 times

		int i2 = 1;

		while (i2 <= 10) {
			System.out.println("Hello");
			i2++;
		}

		// Example 3 print even number 1 to 10

		int a = 2;

		while (a <= 10) {
			System.out.println(a);
			a += 2;
		}

		// example print odd number 1 to 10

		int b = 1;

		while (b <= 10) {
			System.out.println(b);
			b += 2;
		}

		// Example print odd number 1 to 10

		int c = 1;

		while (c <= 10) {
			if (c % 2 == 1) {
				System.out.println(c);
				c += 2;
			}
		}

		// Example print 10 to 1

		int d = 10;
		while (d >= 1) {
			System.out.println(d);
			d--;
		}

	}

}
