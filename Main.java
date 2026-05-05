package kot;

public class Main {
	public static void main(String[] args) {

		Monstro m1 = new Monstro("OI");
		Monstro m2 = new Monstro("BOI");

		m1.setVida(18);
		m1.setEnergia(2);
		m1.setSucesso(1);

		System.out.println(m1.exibeMonstro());
		System.out.println();
		System.out.println(m2.exibeMonstro());
		}

}
