import java.io.File;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;
public class gameenenmy {
    public static void main(String[] args) {
        hero warrior=new hero();
        Scanner input = new Scanner(System.in);
    System.out.print("▶️ Load previous game? (yes/no): ");
    String response = input.nextLine();

    if (response.equalsIgnoreCase("yes")) {
        warrior.loadGame();
    } else {



        warrior.health=100;
        warrior.name="rishav of midgard";
        warrior.rank="d";
        warrior.weapon="old_iron_sword";
        warrior.xp=0;}

        warrior.showstats();
        warrior.train();
        warrior.heal();
        warrior.showstats();
        warrior.battle("orc",75,16);
        warrior.savegame();
        warrior.showstats();
        warrior.showInventory();

        



    }

    
}
class hero{
    int health;
    String name;
    String rank;
    String weapon;
    int xp;
    Random rand= new Random();
    ArrayList<String>inventory=new ArrayList<>();
    void showstats(){
        System.out.println("Name: "+name);
        System.out.println("health: "+health);
        System.out.println("rank: "+rank);
        System.out.println("weapon : "+ weapon);
        System.out.print("xp: " +xp);
    }
    void train(){
        System.out.println("traning begins");
        while (health>0) {
           // System.out.println("training continues"+health);
            health-=10;
            xp+=10;
            updaterank();
            
        }
        System.out.println("💀 You fainted! XP: " + xp + ", Rank: " + rank);
    
    }
    void heal(){
        System.out.println("healing begins");
        while (health<100) {
           // System.out.println("healing continues"+health);
            health+=10;
            xp+=5;
            updaterank();
            
        }
        System.out.println("You are healed! XP: " + xp + ", Rank: " + rank);
    }
    void updaterank(){
        if (xp>1200)rank="s";
        else if (xp>1000)rank="a";
        else if (xp>800)rank="b";
        else if (xp>600)rank="c";
        else if (xp>400)rank="d";
        else if (xp>200)rank="e";
        else rank="f";

        //updateweapon();

    }
    void updateweapon() {
    switch(rank) {
        case "S": weapon = "Godslayer Katana"; break;
        case "A": weapon = "Shadow Reaver"; break;
        case "B": weapon = "Dragon Fang"; break;
        case "C": weapon = "Elven Blade"; break;
        case "D": weapon = "Steel Longsword"; break;
        default: weapon = "Old Iron Sword";
    }}

    void battle(String enemyname, int enemyhealth, int enemyattack) {
        System.out.println("you are battling"+enemyname+"!");
        int myattack=rand.nextInt(20)+10;
        while (health>0 && enemyhealth>0) {
            System.out.println("your attack the "+enemyname+" with your "+weapon+" for "+myattack+" damage");
            enemyhealth-=myattack;
            System.out.println("enemy health is  "+enemyhealth);

            if (enemyhealth<=0) break;

            System.out.println( enemyname+" attacks you for "+enemyattack);
            health-=enemyattack;
            System.out.println("your health is "+health);
        }

        if (health<=0){
            System.out.println("you were defeted by "+enemyname+"!");
        }
        else{
            System.out.println("you defeated "+enemyname+"!");
            int rewardxp=rand.nextInt(50)+25;
            xp+=rewardxp;
            System.err.println("you got "+rewardxp+" xp!");

            if (rand.nextInt(100)<30){
                dropweapon();
            }
            updaterank();

        }   
            
    }
    void dropweapon() {
        String[] droptable={"Steel Longsword", "Elven Blade", "Dragon Fang", "Shadow Reaver", "Godslayer Katana"};
        String newweapon=droptable[rand.nextInt(droptable.length)];
        System.out.println("💎 The enemy dropped: " + newweapon);
        inventory.add(newweapon);

        if (weaponStrength(newweapon) > weaponStrength(this.weapon)) {
            System.out.println("⚡ You equip the new weapon: " + newweapon);
            weapon = newweapon;
        } else {
            System.out.println("🗑️ Not stronger than your current weapon. Discarded.");
        }
    }

    int weaponStrength(String w) {
        switch(w) {
            case "Old Iron Sword": return 1;
            case "Steel Longsword": return 2;
            case "Elven Blade": return 3;
            case "Dragon Fang": return 4;
            case "Shadow Reaver": return 5;
            case "Godslayer Katana": return 6;
            default: return 0;
        }
    }

    void savegame(){
        try{
            FileWriter fw= new FileWriter("save.txt");
            fw.write(name + "\n");
        
    
        fw.write(health + "\n");
        fw.write(rank + "\n");
        fw.write(weapon + "\n");
        fw.write(xp + "\n");
        for (String item : inventory) {
           fw.write(item + "\n");}          
           fw.write("END_INVENTORY\n"); // End marker
        fw.close();
        System.out.println("💾 Game saved!");}
        catch (IOException e) {
        System.out.println("❌ Failed to save game: " + e.getMessage());
    }}

    void loadGame() {
    try {
        File file = new File("save.txt");
        Scanner sc = new Scanner(file);
        name = sc.nextLine();
        health = Integer.parseInt(sc.nextLine());
        rank = sc.nextLine();
        weapon = sc.nextLine();
        xp = Integer.parseInt(sc.nextLine());
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.equals("END_INVENTORY")) break;
            inventory.add(line);}

        sc.close();
        System.out.println("📂 Game loaded!");
        updaterank(); // Recheck weapon after load
    } catch (Exception e) {
        System.out.println("❌ Failed to load game: " + e.getMessage());
    }
    }
    void showInventory() {
    System.out.println("\n🎒 Inventory:");
    if (inventory.isEmpty()) {
        System.out.println("🪹 Empty");
    } else {
        for (int i = 0; i < inventory.size(); i++) {
            System.out.println("- " + inventory.get(i));
        }
    }}


}





    

