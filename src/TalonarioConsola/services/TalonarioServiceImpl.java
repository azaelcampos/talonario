package TalonarioConsola.services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import TalonarioConsola.conexion.ConexionMySQL;
import TalonarioConsola.model.Talonario;

public class TalonarioServiceImpl implements ITalonarioService{
	
	

	@Override
	public boolean guardar(Talonario talonario) {
	    boolean hecho = false;
	    ConexionMySQL conexion = new ConexionMySQL();
	    Connection con = null;
	    PreparedStatement ps = null; 
	    
	   
	    String sql = "INSERT INTO Talonario (carnet, descripcion, fecha, estado) VALUES (?, ?, ?, ?)"; 
	    
	    try {
	        con = conexion.getConexion();
	        
	        
	        if (con != null) {
	            ps = con.prepareStatement(sql);
	            ps.setString(1, talonario.getCarnet());
	            ps.setString(2, talonario.getDescripcion());
	            ps.setString(3, talonario.getFecha());
	            ps.setString(4, talonario.getEstado());
	            
	            ps.execute();
	            hecho = true;
	            System.out.println("✅ Registro guardado exitosamente.");
	        } else {
	            System.out.println("❌ No se pudo guardar porque la conexión es nula.");
	        }
	        
	    } catch (SQLException e) {
	        System.err.println("❌ Error al guardar en la base de datos: " + e.getMessage());
	    } finally {
	        
	        try {
	            if (ps != null) ps.close(); 
	            if (con != null) {
	                con.close();
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	    return hecho;
	}
	

	@Override
	public Talonario recuperar(Talonario talonario) {
		
		return null;
	}
	
	@Override
	public List<Talonario> recuperarTalonario() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean modificar(Talonario talonario) {
	    boolean hecho = false; 
	    ConexionMySQL conexion = new ConexionMySQL();
	    Connection con = null;
	    PreparedStatement ps = null;
	    
	    String sql = "UPDATE Talonario SET descripcion = ?, fecha = ?, estado = ? WHERE carnet = ?"; 
	    
	    try {
	        con = conexion.getConexion();
	        if (con != null) {
	            ps = con.prepareStatement(sql);
	            ps.setString(1, talonario.getDescripcion());
	            ps.setString(2, talonario.getFecha());
	            ps.setString(3, talonario.getEstado());
	            ps.setString(4, talonario.getCarnet());
	            
	            int filas = ps.executeUpdate();
	            if (filas > 0) {
	                hecho = true; 
	                System.out.println("✅ Registro modificado correctamente.");
	            }
	        }
	    } catch (SQLException e) {
	        System.err.println("❌ Error al modificar: " + e.getMessage());
	    } finally {
	        try {
	            if (ps != null) ps.close();
	            if (con != null) con.close();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	    return hecho; 
	}
	

	@Override
	public boolean eliminar(Talonario talonario) {
		// TODO Auto-generated method stub
		return false;
	}

	
	
	

}
