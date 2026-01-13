package p3;

public class P3_main {
	public static void main(String[] args) {
		int b= -11;
		if (b<0) b = -b;
				System.out.println(b);
		System.out.println(b*b);
		if (b%2 > 0) System.out.println("Ungerade");
		else System.out.print("Gerade");
	}
}
