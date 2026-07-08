public class Main{
    public static void main(String [] args){
        // Creación de 3 objetos de la clase Vehiculo
        Vehiculos v1 = new Vehiculos ("P-123ABC", "Toyota", "Hilux", "Blanco", 2022);
        Vehiculos v2 = new Vehiculos ("P-456DEF", "Honda", "Civic", "Negro", 2020);
        Vehiculos v3 = new Vehiculos ("P-789GHI", "Ford", "Mustang", "Rojo", 2024);

        // Datos del Vehículo 1
        System.out.println("--- VEHÍCULO 1 ---");
        System.out.println("Placa: " + v1.getPlaca());
        System.out.println("Marca: " + v1.getMarca());
        System.out.println("Modelo: " + v1.getModelo());
        System.out.println("Color: " + v1.getColor());
        System.out.println("Año: " + v1.getAnio());
        System.out.println();

        // Datos del Vehículo 2
        System.out.println("--- VEHÍCULO 2 ---");
        System.out.println("Placa: " + v2.getPlaca());
        System.out.println("Marca: " + v2.getMarca());
        System.out.println("Modelo: " + v2.getModelo());
        System.out.println("Color: " + v2.getColor());
        System.out.println("Año: " + v2.getAnio());
        System.out.println();

        // Datos del Vehículo 3
        System.out.println("--- VEHÍCULO 3 ---");
        System.out.println("Placa: " + v3.getPlaca());
        System.out.println("Marca: " + v3.getMarca());
        System.out.println("Modelo: " + v3.getModelo());
        System.out.println("Color: " + v3.getColor());
        System.out.println("Año: " + v3.getAnio());
    }
}