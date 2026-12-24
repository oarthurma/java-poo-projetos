public class Ternario {
	public static void main (String[] args) {
		double preco = 34.5;
		double desconto;
//		if (preco < 20.0) {
//			desconto = preco * 0.1;
//		}
//		else {
//			desconto = preco * 0.05;
//		}
		
		// Operador ternário
		desconto = (preco < 20.0) ? desconto = preco * 0.1 : preco * 0.05;
		
		System.out.printf("O desconto é de R$%.2f.%n", desconto);
	}
}
