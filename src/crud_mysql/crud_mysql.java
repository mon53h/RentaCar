
package crud_mysql;

import Controlador.CtrlVehiculo;
import Modelo.ConsultasVehiculo;
import Modelo.Vehiculo;
import Vista.frmVehiculo;

public class crud_mysql {

    public static void main(String[] args) {
         Vehiculo mod = new  Vehiculo ();
        ConsultasVehiculo  modC = new ConsultasVehiculo ();
        frmVehiculo  frm = new frmVehiculo();
        
        CtrlVehiculo ctrl = new CtrlVehiculo(mod, modC, frm);
        ctrl.iniciar();
        frm.setVisible(true);
    }
    
}
