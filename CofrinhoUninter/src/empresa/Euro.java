package empresa;

public class Euro extends Moeda {
	
	public Euro(double valorInicial) {
		this.valor = valorInicial;
	}

	@Override
	public void info() {
		// TODO Auto-generated method stub
		System.out.println("Euro: " + valor);
		
	}

	@Override
	public double converter() {
		// TODO Auto-generated method stub
		return this.valor * 6.39;
	}
	
	@Override
	public boolean equals(Object objeto) {
		if (this.getClass() != objeto.getClass()) {
			return false;
		}
		
		Euro objetoDeEuro = (Euro) objeto;
		
		if(this.valor != objetoDeEuro.valor) {
			return false;
		}
		return true;
	}
	

}
