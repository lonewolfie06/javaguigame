public class gameloops {
    public static void main(String[]args){
       /*  System.out.println("training begings");
        for (int i=10; i>=0; i--){
            System.out.println("traning.."+i);
        }
        System.out.println("traning complete");*/

        int health = 100;
       
        for (;health>0; health -=10){
            System.out.println("You are traning, your health is: "+ health );
        }
        System.out.println("you fainted "+ health);
       
        for (;health <100; health +=5){
            System.out.println("you are healing, your health is: "+ health);
        }
    }
}
