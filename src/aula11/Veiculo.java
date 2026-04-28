package aula11;

public class Veiculo {
	/* private String placa, modelo, cor, horarioEntrada; */
	/* protected String placa, modelo, cor, horarioEntrada; */
	
	public String placa, modelo, cor, horarioEntrada;

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public String getHorarioEntrada() {
		return horarioEntrada;
	}

	public void setHorarioEntrada(String horarioEntrada) {
		this.horarioEntrada = horarioEntrada;
	}
	
	public void calcularPreco(int qtdHoras) {
		//15 é o valor da hora
		int calc = qtdHoras * 15;
		
		System.out.println("O valor a pagar é: R$" + calc);
	
	}
		

}
