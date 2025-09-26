package Controlador;

import Modelo.ConsultasVehiculo;
import Modelo.Vehiculo;
import Vista.frmVehiculo;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JOptionPane;

public class CtrlVehiculo implements ActionListener {

    private Vehiculo mod;
    private ConsultasVehiculo modC;
    private frmVehiculo frm;

    public CtrlVehiculo(Vehiculo mod, ConsultasVehiculo modC, frmVehiculo frm) {
        this.mod = mod;
        this.modC = modC;
        this.frm = frm;
        this.frm.btnGuardar.addActionListener(this);
        this.frm.btnModificar.addActionListener(this);
        this.frm.btnEliminar.addActionListener(this);
        this.frm.btnBuscar.addActionListener(this);
    }

    public void iniciar() {
        frm.setTitle("Vehiculo");
        frm.setLocationRelativeTo(null);
        
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == frm.btnGuardar) {
            mod.setId(Integer.parseInt(frm.txtId.getText()));
            mod.setVIN(frm.txtVIN.getText());
            mod.setMarca(frm.txtMarca.getText());
            mod.setModelo(frm.txtModelo.getText());
            mod.setAño_de_fabricacion(Integer.parseInt(frm.txtAño.getText()));
            mod.setKilometraje_recorrido(Integer.parseInt(frm.txtKilometraje.getText()));

            if (modC.registrar(mod)) {
                JOptionPane.showMessageDialog(null, "Vehiculo Guardado");
                limpiar();
            } else {
                JOptionPane.showMessageDialog(null, "Error al guardar");
                limpiar();
            }
        }

        
        
        
         if(e.getSource() == frm.btnModificar){
            mod.setId(Integer.parseInt(frm.txtId.getText()));
            mod.setVIN(frm.txtVIN.getText());
            mod.setMarca(frm.txtMarca.getText());
            mod.setModelo(frm.txtModelo.getText());
            mod.setAño_de_fabricacion(Integer.parseInt(frm.txtAño.getText()));
             mod.setKilometraje_recorrido(Integer.parseInt(frm.txtKilometraje.getText()));
            
            if(modC.modificar(mod)){
                 JOptionPane.showMessageDialog(null, "Registro de vehiculo modificado");
                limpiar();
            }else{
                JOptionPane.showMessageDialog(null, "Error al modificar");
                limpiar();
            
            }
        }
        if (e.getSource() == frm.btnEliminar){
            mod.setId(Integer.parseInt(frm.txtId.getText()));
            
            if(modC.eliminar(mod)){
                 JOptionPane.showMessageDialog(null, "Registro  de vehiculo eliminado");
                limpiar();
            }else{
                JOptionPane.showMessageDialog(null, "Error al eliminar");
                limpiar();
            
            
            }
        }
        
        if(e.getSource() == frm.btnBuscar){
            mod.setVIN((frm.txtVIN.getText()));
            
            if(modC.buscar(mod))
            {
                frm.txtId.setText(String.valueOf(mod.getId()));
                frm.txtVIN.setText(mod.getVIN());
                frm.txtMarca.setText(mod.getMarca());
                frm.txtModelo.setText((mod.getModelo()));
                frm.txtAño.setText(String.valueOf(mod.getAño_de_fabricacion()));
                 frm.txtKilometraje.setText(String.valueOf(mod.getKilometraje_recorrido()));
            }else{
                JOptionPane.showMessageDialog(null, "No se encontro ningun producto");
                limpiar();
            }
        }
        
        if(e.getSource() == frm.btnLimpiar){
            limpiar();
        }
        
        
      
        
    }
        public void limpiar()
{
        frm.txtId.setText(null);
        frm.txtVIN.setText(null);
        frm.txtMarca.setText(null);
        frm.txtModelo.setText(null);
        frm.txtAño.setText(null);
        frm.txtKilometraje.setText(null);
       
    }
        
}
