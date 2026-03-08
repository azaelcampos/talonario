package TalonarioConsola.services;

import java.util.List;

import TalonarioConsola.model.Talonario;

public interface ITalonarioService {
	
	public boolean guardar(Talonario talonario); // metodo talonario
	public Talonario recuperar(Talonario talonario); //recuperar el talonario en base al objeto, dentro del objeto esta el carnet
	public List<Talonario> recuperarTalonario();
	public Talonario modificar (Talonario talonario); //modificar
	public boolean eliminar (Talonario talonario); //eliminar
	

}
