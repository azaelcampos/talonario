package TalonarioConsola;

import TalonarioConsola.model.Talonario;
import TalonarioConsola.services.TalonarioServiceImpl;

public class TalonarioConsola {

    public static void main(String[] args) {
        
        //guardar(); 
        modificar(); 
    }

    private static void guardar() {
        TalonarioServiceImpl servicio = new TalonarioServiceImpl();
        Talonario talonario = new Talonario();
        
        talonario.setCarnet("CL100223");
        talonario.setDescripcion("Matricula, Cuota2");
        talonario.setFecha("12-01-2026");
        talonario.setEstado("B");
        
        boolean r = servicio.guardar(talonario);
        
        if (r) {
            System.out.println("Registro GUARDADO correctamente");
        } else {
            System.out.println("Error al guardar en MySQL");
        }
    }

    private static void modificar() {
        TalonarioServiceImpl servicio = new TalonarioServiceImpl();
        Talonario talonario = new Talonario();
        
        // Asegúrate de que este carnet exista en tu tabla de MySQL Workbench
        talonario.setCarnet("CL100223"); 
        talonario.setDescripcion("Matricula, Cuota3 - ACTUALIZADA");
        talonario.setFecha("13-01-2026");
        talonario.setEstado("C");
        
        // CORRECCIÓN AQUÍ: Ahora recibimos un boolean 'r'
        boolean r = servicio.modificar(talonario);
        
        if (r) {
            System.out.println("Registro MODIFICADO correctamente en MySQL");
        } else {
            System.out.println("Error al modificar el registro (Verifica el carnet)");
        }
    }
}