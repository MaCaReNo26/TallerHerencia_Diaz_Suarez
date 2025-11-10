import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("--------------------|| Registro de vehiculos ||--------------------");
        System.out.println("1. Registrar vehiculo: ");
        System.out.println("2. Registrar moto: ");
        System.out.println("3. Registrar camion: ");
        System.out.println("4. Salir: ");
        System.out.print("Ingrese su opcion: ");
        int op = sc.nextInt();
        sc.nextLine();
        while (op != 4) {
            if (op == 1) {
                System.out.println("------------|| Registrar Auto ||------------");
                System.out.println("Placa: ");
                String placaAuto = sc.next();
                System.out.println("Marca: ");
                String marcaAuto = sc.next();
                System.out.print("Año: ");
                int anioAuto = sc.nextInt();
                sc.nextLine();
                System.out.print("Propietario: ");
                String propietarioAuto = sc.nextLine();
                System.out.print("Valor comercial: ");
                double valorComercial = sc.nextDouble();
                sc.nextLine();
                Vehiculo auto = new Auto(placaAuto, marcaAuto, anioAuto, propietarioAuto, valorComercial);
                System.out.println("------------|| Valor de la Matricula ||------------");
                System.out.printf("Auto (%s): $%.2f\n", auto.getPlaca(), auto.calcularValorMatricula());
                break;
            }else if(op == 2) {
                System.out.println("\n------------|| Registrar Moto ||------------");
                System.out.println("Placa: ");
                String placaMoto = sc.next();
                System.out.println("Marca: ");
                String marcaMoto = sc.next();
                System.out.print("Año: ");
                int anioMoto = sc.nextInt();
                sc.nextLine();
                System.out.print("Propietario: ");
                String propietarioMoto = sc.next();
                System.out.print("Cilindraje: ");
                double cilindraje = sc.nextDouble();
                sc.nextLine();
                Vehiculo moto = new Moto(placaMoto, marcaMoto, anioMoto, propietarioMoto, cilindraje);
                System.out.println("------------|| Valor de la Matricula ||------------");
                System.out.printf("Moto (%s): $%.2f\n", moto.getPlaca(), moto.calcularValorMatricula());
                break;
            }else if(op == 3) {
                System.out.println("\n------------|| Registrar Camión ||------------");
                System.out.print("Placa: ");
                String placaCamion = sc.next();
                System.out.print("Marca: ");
                String marcaCamion = sc.next();
                System.out.print("Año: ");
                int anioCamion = sc.nextInt();
                sc.nextLine();
                System.out.print("Propietario: ");
                String propietarioCamion = sc.next();
                System.out.print("Peso (toneladas): ");
                double peso = sc.nextDouble();
                sc.nextLine();
                Camion camion = new Camion(placaCamion, marcaCamion, anioCamion, propietarioCamion, peso);
                System.out.println("------------|| Valor de la Matricula ||------------");
                System.out.printf("Camión (%s): $%.2f\n", camion.getPlaca(), camion.calcularValorMatricula());
                break;
            }else if(op == 4) {
                System.out.println("Gracias por usa nuestro sistema");
                break;
            }else{
                System.out.println("Error");
            }
        }
    }
}