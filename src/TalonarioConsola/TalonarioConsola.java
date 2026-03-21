package TalonarioConsola;

import TalonarioConsola.model.Talonario;

public class TalonarioConsola {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Hola");
		
		Talonario talonario = new Talonario();
		talonario.setId(1);
		talonario.setCarnet("CL100224");
		talonario.setDescripcion("Matricula, Cuota1");
		talonario.setFecha("10-01-2026");
		talonario.setEstado("A");
		
		talonario.guardar(talonario);
	}

}
