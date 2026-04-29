package hoc.git.thucte;

import java.util.Scanner;

public class HocGit {
	public static void main(String[] args) throws InterruptedException {
		Scanner scanner = new Scanner(System.in);

		System.out.println(" how nany second to countdown from :");
		int start = scanner.nextInt();
		for (int i = start; i > 0; i--) {
			System.out.println(i);
			Thread.sleep(1000);
		}
		System.out.println("123123");

		scanner.close();
	}
}
