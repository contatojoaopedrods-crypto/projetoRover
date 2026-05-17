import entities.*;
import entities.enums.*;
import utils.*;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        
        Base base = new Base(10, 10);
        Rover rover = new Rover(0, 0, 100, 100);
        Scanner sc = new Scanner(System.in);

        System.out.println("========ROVER MISSION ON MARS========");

        while(!rover.hasReachedBase(base) && !rover.isDead()){
            System.out.println("___________________");
            System.out.println("Posição: x: " + rover.getRoverX() + " y: " + rover.getRoverY());
            System.out.printf("Distancia: %.2f   -    ", rover.calculateDistance(base));
            System.out.println("Vida: " + rover.getLife() + " Energia: " + rover.getEnergy());

                
                SoilType soil = SoilGenerator.generate();
                System.out.println("Use as teclas W, S, A, e D pra mover seu Rover uma posição: ");
                String resp = sc.next();
                rover.move(resp);
                System.out.println("Solo atual: " + soil);
                rover.consumeEnergy(soil);
                rover.takeDemage(soil);


            System.out.println("___________________");
        }

        if (rover.isDead()) {
            System.out.println("Você morreu. tente novamente");
        }


        if (rover.hasReachedBase(base)){
            System.out.println("Parabéns você chegou a base!");
        }
        sc.close();
    }
}
