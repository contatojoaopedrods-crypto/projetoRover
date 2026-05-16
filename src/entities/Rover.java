package entities;

import entities.enums.SoilType;

public class Rover {
    private int roverY;
    private int roverX;
    private int life;
    private int energy;
    private final int BASE_MOVEMENT_COST = 7;


    public void move(String resp){
        switch (resp) {

            case "w":
                
                roverY += 1;

                break;

            case "s":

                roverY -= 1;

                break;
            
            case "a":

                roverX  -= 1;

            break;

            case "d":

                roverX += 1;;

            break;

            default:

                    System.out.println("Resposta inválida.");
                
                break;

        }
        
    }

    public void consumeEnergy(SoilType soil){

        this.energy -= soil.getEnergyExpenditure() + BASE_MOVEMENT_COST;

    }


    public double calculateDistance(Base base){

        double distance = Math.sqrt(Math.pow(this.roverX - base.getBaseX(), 2) + Math.pow(this.roverY - base.getBaseY(), 2));
        return distance;
        
    }
    
    public boolean hasReachedBase(Base base) {

        double distance = calculateDistance(base);
        return distance <= 0;
        
    }


    public int getLife() {
        return life;
    }


    public void setLife(int life) {
        this.life = life;
    }


    public int getEnergy() {
        return energy;
    }


    public void setEnergy(int energy) {
        this.energy = energy;
    }


    public int getRoverY() {
        return roverY;
    }


    public int getRoverX() {
        return roverX;
    }

    

}
