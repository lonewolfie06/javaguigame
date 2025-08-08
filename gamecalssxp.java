public class gamecalssxp {
    public static void main(String[] args){
    
        hero warrior=new hero();
        warrior.health=100;
        warrior.name="rishav of midgard";
        warrior.rank="d";
        warrior.weapon="old_iron_sword";
        warrior.xp=0;
        warrior.showstats();
        warrior.train();
        warrior.heal();
        warrior.showstats();
       
    }
    
}
class hero{
    String name;
    int health;
    String rank;
    String weapon;
    int xp;

    void showstats(){ System.out.println("\n===== STATS =====");
        System.out.println("🧙 Name: " + name);
        System.out.println("❤️ Health: " + health);
        System.out.println("🔰 Rank: " + rank);
        System.out.println("🗡️ Weapon: " + weapon);
        System.out.println("⭐ XP: " + xp);
        System.out.println("=================\n");}

    void train(){
        System.out.println("traning starts now");
        while (health>0) {
            System.out.println("traning.."+ health);
            health-=10;
            xp+=10;
            updaterank();

            
        }
        System.out.println("you fainted  your xp is :"+ xp );
        System.out.println("you fainted  your rank is :" +rank );
    }    
    void heal(){
        System.out.println("healing starts now");
        while(health<100){
            System.out.println("healing.."+ health);
            health+=10;
            xp+=5;
            updaterank();
        }
        System.out.println("you are rested now your final xp is  "+xp);
        System.out.println("you are rested now your final rank is  "+rank);
    }
    void updaterank(){
                if (xp >= 1000) rank = "S";
        else if (xp >= 600) rank = "A";
        else if (xp >= 400) rank = "B";
        else if (xp >= 200) rank = "C";
        else if (xp >= 100) rank = "D";
        else rank = "E";


        }
}