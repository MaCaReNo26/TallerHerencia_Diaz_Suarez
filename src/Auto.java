public class Auto extends Vehiculo {
    private double valorComercial;

    public Auto(String placa, String marca, int anio, String propietario, double valorComercial) {
        super(placa, marca, anio, propietario);
        this.valorComercial = valorComercial;
    }

    public double getValorComercial() {
        return valorComercial;
    }

    public void setValorComercial(double valorComercial) {
        this.valorComercial = valorComercial;
    }

    @Override
    public double calcularValorMatricula() {
        // Ejemplo: 2% del valor comercial
        return valorComercial * 0.02;
    }
}
