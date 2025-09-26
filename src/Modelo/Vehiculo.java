
package Modelo;


public class Vehiculo {
    private int id;
    private String VIN;
    private String Marca;
    private String Modelo;
    private int Año_de_fabricacion;
    private int Kilometraje_recorrido;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getVIN() {
        return VIN;
    }

    public void setVIN(String VIN) {
        this.VIN = VIN;
    }

    public String getMarca() {
        return Marca;
    }

    public void setMarca(String Marca) {
        this.Marca = Marca;
    }

    public String getModelo() {
        return Modelo;
    }

    public void setModelo(String Modelo) {
        this.Modelo = Modelo;
    }

    public int getAño_de_fabricacion() {
        return Año_de_fabricacion;
    }

    public void setAño_de_fabricacion(int Año_de_fabricacion) {
        this.Año_de_fabricacion = Año_de_fabricacion;
    }

    public int getKilometraje_recorrido() {
        return Kilometraje_recorrido;
    }

    public void setKilometraje_recorrido(int Kilometraje_recorrido) {
        this.Kilometraje_recorrido = Kilometraje_recorrido;
    }

    public Vehiculo(int id, String VIN, String Marca, String Modelo, int Año_de_fabricacion, int Kilometraje_recorrido) {
        this.id = id;
        this.VIN = VIN;
        this.Marca = Marca;
        this.Modelo = Modelo;
        this.Año_de_fabricacion = Año_de_fabricacion;
        this.Kilometraje_recorrido = Kilometraje_recorrido;
    }

    public Vehiculo() {
    }
    
    
}
