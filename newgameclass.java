public class newgameclass {
    public static void main(String[] args){
        hero warrior= new hero();
        warrior.name="Rishav of Midgard";
        warrior.health=100;
        warrior.rank="d";
        warrior.weapon="old_iron_sword";
        warrior.showstats();
        warrior.train();
        warrior.heal();
        warrior.showstats();
        hero mage= new hero();
        mage.name="fuddu";
        mage.health=70;
        mage.rank="d";
        mage.weapon="staff";
        mage.showstats();
        mage.train();
        mage.heal();
        mage.showstats();


    }
    
    }
class hero{
        String name;
        int health;
        String rank;
        String weapon;
        
        void showstats(){
            System.out.println("name:"+ name);
            System.out.println("health:"+ health);
            System.out.println("rank:"+ rank);
            System.out.println("weapon:"+ weapon);
        }

        void train(){
            System.out.println("traning starts now");
            while(health>0){
               // System.out.println("traning..." + health);
                health-=10;
            }
            System.out.println("traning ends");
        }
        void heal(){
            System.out.println("healing starts now");
            while(health<100){
                //System.out.println("healing..." + health);
                health+=10;
            }
        }    
            
        }
