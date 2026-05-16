package utils;

import java.util.Random;
import entities.enums.SoilType;


public class SoilGenerator {

    private static Random random = new Random();

        public static SoilType generate() {

        int chance = random.nextInt(10) + 1;

        if(chance <= 3) {
            SoilType[] hard = {SoilType.ROCKY, SoilType.CRATER};
            return hard[random.nextInt(2)];
        } else {
            SoilType[] common = {SoilType.STANDARD, SoilType.SAND};
            return common[random.nextInt(2)];
         }

}
}
