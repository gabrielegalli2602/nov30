package nov30_esercizio;

public class ContoBancario {
	
	public double saldo, versamento, prelievo, interesse;
	
	public void mostraSaldo() {
		
		System.out.println("Saldo iniziale: "+saldo+"€");
		
	}
	
	public void versamentoSaldo() {
		
		System.out.println("Versamento: "+versamento+"€");
		saldo = saldo + versamento;
		System.out.println("Saldo aggiornato: "+saldo);
		
	}
	
	public void prelievoSaldo() {
		
		System.out.println("Prelievo: "+prelievo+"€");
		saldo = saldo - prelievo;
		System.out.println("Saldo aggiornato: "+saldo);
		
		
	}
	
	public void interesseSaldo() {
		
		double saldoTasso = saldo+(saldo*interesse/100);
		System.out.println("Saldo con interesse del "+interesse+"%: "+saldoTasso);
		
	}

}
