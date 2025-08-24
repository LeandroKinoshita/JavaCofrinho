package empresa;

public class Real extends Moeda {
	
	public Real(double valorinicial) {
		this.valor = valorinicial;
	}

	@Override
	public void info() {
		// TODO Auto-generated method stub
		System.out.println("Real: " + valor);
		
	}

	@Override
	public double converter() {
		// TODO Auto-generated method stub
		return this.valor;
		
	}
	
	@Override
	public boolean equals(Object objeto) {
		if (this.getClass() != objeto.getClass()) {
			return false;
		}
		
		Real objetoDeReal = (Real) objeto;
		
		if(this.valor != objetoDeReal.valor) {
			return false;
		}
		return true;
	}
	
	

}
