public class gameclass {
    static int health =100;
    static String name= "rishav of midgard";
    static String rank = "A";



    public static void main( String[] args){
        showstats();
        train();
        heal();
        

    }
    static void train(){
        while(health > 0){
            System.out.println("your are traning, your health is :"+ health);
            health-=10;
        }
        System.out.println("you fainted, your health is : "+ health);
    }

    static void heal(){
        while (health<100){
            System.out.println("you are healing , your health is :"+ health);
            health +=10;}
        System.out.println("you are fully healed, your health is : "+ health);    
    }
    static void showstats(){
        System.out.println("your name is:"+ name);
        System.out.println("your health is :"+ health);
        System.out.println("your rank is :"+ rank);
    }

}
