package p2;

public class P2_main {
	public static void main(String[] args) {
		int a = 1, b = 2, c = 4, d = 0;
		if (a == b)
			d += 2;
		else if (a == c)
			d += 1;
		if (a + b >= c)
			d += 1;
		if (a + b + c >= 100)
			d += 1;
		System.out.println(d);
	}
}
