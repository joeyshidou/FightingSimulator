public class Main {
    public static void main(String[] args) {

        int gojo_hp = 100;
        int gojo_attack = 85;
        int gojo_defense = 85;

        int sukuna_hp = 100;
        int sukuna_attack = 95;
        int sukuna_defense = 80;

        int damage_round1 = gojo_attack - sukuna_defense;
        sukuna_hp = sukuna_hp - damage_round1;

        int damage_round2 = sukuna_attack - gojo_defense;
        gojo_hp = gojo_hp - damage_round2;

        while (gojo_hp >= 1 && sukuna_hp >= 1) {
            gojo_hp = gojo_hp - damage_round2;
            System.out.println("Sukuna has attacked Gojo!!!");
            sukuna_hp = sukuna_hp - damage_round1;
            System.out.println("Gojo has attacked Sukuna!!!");
        }
        
          if (sukuna_hp <= 0) {
              System.out.println("Gojo has defeated Sukuna");
          }

          if (gojo_hp <= 0) {
                System.out.println("Sukuna has defeated Gojo");
            }

        }
    }
