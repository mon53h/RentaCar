package Modelo;

import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ConsultasVehiculo extends Conexion {

    public boolean registrar(Vehiculo carro) {
        PreparedStatement ps = null;
        Connection con = getConexion();

        String sql = "INSERT INTO VEHICULO(id , VIN, Marca, Modelo, Año_de_fabricacion, Kilometraje_recorrido)"
                + "values(?,?,?,?,?,?)";

        try {
            ps = con.prepareStatement(sql);
            ps.setInt(1, carro.getId());
            ps.setString(2, carro.getVIN());
            ps.setString(3, carro.getMarca());
            ps.setString(4, carro.getModelo());
            ps.setInt(5, carro.getAño_de_fabricacion());
            ps.setInt(6, carro.getKilometraje_recorrido());
            ps.execute();
            return true;
        } catch (SQLException e) {
            System.err.println(e);
            return false;
        }
    }
    
    
     public boolean modificar(Vehiculo carro){
        PreparedStatement ps = null;
        Connection con = getConexion();
        
        String sql = "UPDATE VEHICULO SET  id=? , VIN=?, Marca=?, Modelo=?, Año_de_fabricacion=?, Kilometraje_recorrido=?";
        
        try{
            ps = con.prepareStatement(sql);
            ps.setInt(1, carro.getId());
            ps.setString(2, carro.getVIN());
            ps.setString(3, carro.getMarca());
            ps.setString(4, carro.getModelo());
              ps.setInt(5, carro.getAño_de_fabricacion());
                ps.setInt(6, carro.getKilometraje_recorrido());
            //ps.setInt(5, prod.getId());
            ps.execute();
            return true;
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }//fin del catch
        finally{
            try{
                con.close();
        }catch (SQLException e){
            System.err.println(e);
        }
    }
        
    }

     
     
     public boolean eliminar(Vehiculo carro){
    PreparedStatement ps = null;
        Connection con = getConexion();
        
        String sql = "DELETE From VEHICULO WHERE VIN=?";
        
        try{
            ps = con.prepareStatement(sql);
            ps.setString(1, carro.getVIN());
            ps.execute();
            return true;
        }catch(SQLException e){
            System.err.println(e);
            return false;
        }finally{
            try{
                con.close();
            }catch (SQLException e){
                System.err.println(e);
            }
        }
}
     
   
     
     public boolean buscar(Vehiculo carro){
        PreparedStatement ps = null;
        ResultSet rs = null;
        Connection con = getConexion();
        
        String sql = "SELECT * FROM VEHICULO WHERE VIN=?";
        
        try{
            ps = con.prepareStatement(sql);
            ps.setString(1, carro.getVIN());
            rs = ps.executeQuery();
            
            if(rs.next())
            {
                carro.setId(Integer.parseInt(rs.getString("id")));
               carro.setVIN(rs.getString("VIN"));
                carro.setMarca(rs.getString("Marca"));
                carro.setModelo(rs.getString("Modelo"));
               carro.setAño_de_fabricacion(Integer.parseInt(rs.getString("Año_de_fabricacion")));
                carro.setKilometraje_recorrido(Integer.parseInt(rs.getString("Kilometraje_recorrido")));
                return true;
            }
            return false;
            }catch(SQLException e){
                System.err.println(e);
                return false;
            }finally{
            try{
                con.close();
            }catch(SQLException e){
                System.err.println(e);
            }
        }
       
    } 
    
}
