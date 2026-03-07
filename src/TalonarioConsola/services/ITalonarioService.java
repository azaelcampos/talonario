package TalonarioConsola.services;

import TalonarioConsola.model.Talonario;

public interface ITalonarioService {
	
	public boolean guardar(Talonario talonario); // metodo talonario
	public Talonario recuperar(Talonario talonario); //recuperar el talonario en base al objeto, dentro del objeto esta el carnet
	public Talonario modificar (Talonario talonario);
	public boolean eliminar (Talonario talonario);
	

}
