public class game {
    public static void main(String[] args){
      /*   int strength = 50;
        double health =99.9;
        String name = "rishav of midgard";
        char rank = 'A';
        boolean isAlive = true;

        System.out.println("Strength: " + strength);
        System.out.println("health:"+ health);
        System.out.println("name:"+ name);
        System.out.println("rank:"+ rank);
        System.out.println("isAline:"+ isAlive);*/


        int health = 91;
        boolean enemyisnear = true;
        String weapon="bow";
        if(enemyisnear){
          if (health > 70){
            System.out.println("you are ready for the battle");
        }
          else if (health > 30 && health <= 70){
            System.out.println("use a health potion");
        }
          else {
            System.out.println("you are not ready for battle, Run away");
        } if (weapon.equals ("dagger")){
            System.out.println("you slash fiercely");

        }
          else if (weapon.equals("sword")){
            System.out.println("you thrust with sword");
          }
          else if (weapon.equals("bow")){
            System.out.println("you shoot an arrow");
        
          }
          else{
            System.out.println("you punch");
          }


    }   else{
        System.out.println("you are safe");
    }


}

    
}
