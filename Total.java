package aula3;

import java.util.Scanner;

public class Total {

	public static void main(String[] args) {
		int KM, custo, litrodagasolina, total;

		Scanner ler = new Scanner(System.in);

		System.out.println("KM");
		KM = ler.nextInt();

		System.out.println("litro da gasolina");
		litrodagasolina = ler.nextInt();

		System.out.println("custo");
		custo = ler.nextInt();

		total = ((KM - 0) * 1) / litrodagasolina * custo;
		System.out.println(total);

	}

}
