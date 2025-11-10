public class Moto extends Vehiculo {
    private double cilindraje;

    public Moto(String placa, String marca, int anio, String propietario, double cilindraje) {
        super(placa, marca, anio, propietario);
        this.cilindraje = cilindraje;
    }

    public double getCilindraje() {
        return cilindraje;
    }

    public void setCilindraje(double cilindraje) {
        this.cilindraje = cilindraje;
    }

    @Override
    public double calcularValorMatricula() {
        return 100 + (cilindraje * 0.5);
    }
}
