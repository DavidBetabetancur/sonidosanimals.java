 import java.util.Scanner;


class Animal {
    public void hacerSonido() {
        System.out.println("El animal hace un sonido.");
    }
}


class Gato extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("Miau");
    }
}


class Perro extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("Guau");
    }
}


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Elige un animal:");
        System.out.println("1. Gato");
        System.out.println("2. Perro");
        System.out.print("Opción: ");
        
        int opcion = scanner.nextInt();

        Animal animal; 

        if (opcion == 1) {
            animal = new Gato();
        } else if (opcion == 2) {
            animal = new Perro();
        } else {
            System.out.println("Opción no válida.");
            scanner.close();
            return;
        }

        animal.hacerSonido(); 
        scanner.close();
    }
}