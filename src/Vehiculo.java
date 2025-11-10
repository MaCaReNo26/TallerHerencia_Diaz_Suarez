
abstract class Vehiculo {
    private String placa;
    private String marca;
    private int año;
    private String propietario;

    public Vehiculo(String placa, String marca, int año, String propietario) {
        this.placa = placa;
        this.marca = marca;
        this.año = año;
        this.propietario = propietario;
    }

    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public String getPropietario() {
        return propietario;
    }

    public String getPlaca() {
        return placa;
    }

    public String getMarca() {
        return marca;
    }

    public int getAño() {
        return año;
    }

    public abstract double calcularValorMatricula();

}
















