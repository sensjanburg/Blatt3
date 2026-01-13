package h1;

public class Hi_main {
	public static void main(String[] args) {
		double guthaben = -1000, monEingang = 999;
		int rating = 0;
		boolean warnhinweis = false, negativ = false;
		if (guthaben < 0) {
			negativ = true;
		} else {
			negativ = false;
		}
		if (guthaben > 0) {
			rating += 3;
		}
		if (guthaben == 0) {
			rating += 2;
		}
		if (guthaben < 0) {
			if (monEingang >= Math.abs(guthaben)) {
				rating += 1;
			} else {
				rating -= 1;
				if (rating < 0) {
					warnhinweis = true;
				} else {
					warnhinweis = false;
				}
			}
		}
		System.out.println(rating);
		if (warnhinweis == true) {
			System.out.println("Warnhinweis");
		}
	}
}
