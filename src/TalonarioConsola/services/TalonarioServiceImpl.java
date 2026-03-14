package TalonarioConsola.services;

import java.util.LinkedList;
import java.util.List;

import TalonarioConsola.model.Talonario;

public class TalonarioServiceImpl implements ITalonarioService{
	
	//creacion lista
	List<Talonario> talonarios = null;//creacion de lista
	
	
	

	public TalonarioServiceImpl() {
		talonarios = new LinkedList<>(); 
	}

	@Override
	public boolean guardar(Talonario talonario) {
		
		talonarios.add(talonario);
		
		
		return true;
	}
	

	@Override
	public Talonario recuperar(Talonario talonario) {
		
		return talonarios.get(0);
	}
	
	@Override
	public List<Talonario> recuperarTalonario() {
		// TODO Auto-generated method stub
		return talonarios;
	}

	@Override
	public Talonario modificar(Talonario talonario) {
		// TODO Auto-generated method stub
		return null;//null
	}

	@Override
	public boolean eliminar(Talonario talonario) {
		// TODO Auto-generated method stub
		return false;
	}

	
	
	

}
