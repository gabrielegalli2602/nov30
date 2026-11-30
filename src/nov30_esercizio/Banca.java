package nov30_esercizio;

public class Banca {

	public static void main(String[] args) {
		
		System.out.println("Primo correntista");
		System.out.println();
		ContoBancario correntista1 = new ContoBancario();
		
		correntista1.saldo = 1000;
		correntista1.versamento = 500;
		correntista1.prelievo = 200;
		correntista1.interesse = 3;
		
		correntista1.mostraSaldo();
		correntista1.versamentoSaldo();
		correntista1.prelievoSaldo();
		correntista1.interesseSaldo();
		
		System.out.println();
		
		System.out.println("Secondo correntista");
		System.out.println();
		ContoBancario correntista2 = new ContoBancario();
		
		correntista2.saldo = 1492.35;
		correntista2.prelievo = 123.70;
		correntista2.versamento = 500;
		correntista2.interesse = 5;
		
		correntista2.mostraSaldo();
		correntista2.prelievoSaldo();
		correntista2.interesseSaldo();
		correntista2.versamentoSaldo();
		correntista2.interesseSaldo();

	}

}
