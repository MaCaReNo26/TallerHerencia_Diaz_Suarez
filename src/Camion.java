public class Camion extends Vehiculo {
    private double peso;

    public Camion(String placa, String marca, int anio, String propietario, double peso) {
        super(placa, marca, anio, propietario);
        this.peso = peso;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    @Override
    public double calcularValorMatricula() {
        return 500 + (peso * 10);
    }
}
