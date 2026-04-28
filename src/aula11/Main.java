package aula11;

public class Main {
	public static void main(String[] args) {
		Carro carro = new Carro();
		Moto moto = new Moto();
		
		carro.setPlaca("DWM9A90");
		carro.setCor("Vinho");
		carro.setModelo("Ram");
		carro.setQtdPortas(4);
		carro.setHorarioEntrada("19:00");
		//Ficou estacionado 3 horas
		carro.calcularPreco(3);
		
		moto.setPlaca("MFM17A1");
		moto.setCor("Preta");
		moto.setModelo("CB300");
		moto.setHorarioEntrada("10:00");
		//Ficou estacionado 3 horas
		moto.calcularPreco(3);
		
}
	

}
