import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

public class GameGUI {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GameWindow());
    }
}
class GameWindow extends JFrame {
    hero warrior = new hero();

    JTextArea log = new JTextArea();
    JLabel nameLabel, healthLabel, rankLabel, weaponLabel, xpLabel;

    public GameWindow() {
        setTitle("🛡️ Hero RPG Game");
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // North: Stats
        JPanel statsPanel = new JPanel(new GridLayout(5, 1));
        nameLabel = new JLabel();
        healthLabel = new JLabel();
        rankLabel = new JLabel();
        weaponLabel = new JLabel();
        xpLabel = new JLabel();
        statsPanel.add(nameLabel);
        statsPanel.add(healthLabel);
        statsPanel.add(rankLabel);
        statsPanel.add(weaponLabel);
        statsPanel.add(xpLabel);
        add(statsPanel, BorderLayout.NORTH);

        // Center: Log
        log.setEditable(false);
        JScrollPane scroll = new JScrollPane(log);
        add(scroll, BorderLayout.CENTER);

        // South: Buttons
        JPanel buttonPanel = new JPanel();
        String[] buttons = {"Train", "Heal", "Battle", "Inventory", "Save", "Load"};
        for (String b : buttons) {
            JButton btn = new JButton(b);
            btn.addActionListener(e -> handleAction(b));
            buttonPanel.add(btn);
        }
        add(buttonPanel, BorderLayout.SOUTH);

        // Ask to load game
        int choice = JOptionPane.showConfirmDialog(this, "Load previous game?", "Load", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            warrior.loadGame(log);
        } else {
            warrior.name = "Rishav of Midgard";
            warrior.health = 100;
            warrior.rank = "d";
            warrior.weapon = "Old Iron Sword";
            warrior.xp = 0;
        }

        updateStats();
        setVisible(true);
    }

    void handleAction(String action) {
        switch (action) {
            case "Train" -> warrior.train(log, this::updateStats);
            case "Heal" -> warrior.heal(log, this::updateStats);
            case "Battle" -> {
                String enemy = JOptionPane.showInputDialog(this, "Enter enemy name:");
                warrior.battle(enemy, 75, 16, log, this::updateStats);
            }
            case "Inventory" -> warrior.showInventory(log);
            case "Save" -> warrior.savegame(log);
            case "Load" -> {
                warrior.loadGame(log);
                updateStats();
            }
        }
    }

    void updateStats() {
        nameLabel.setText("🧙 Name: " + warrior.name);
        healthLabel.setText("❤️ Health: " + warrior.health);
        rankLabel.setText("🎖️ Rank: " + warrior.rank);
        weaponLabel.setText("⚔️ Weapon: " + warrior.weapon);
        xpLabel.setText("⭐ XP: " + warrior.xp);
    }
}
class hero {
    int health;
    String name;
    String rank;
    String weapon;
    int xp;
    Random rand = new Random();
    ArrayList<String> inventory = new ArrayList<>();

    void updaterank() {
        if (xp > 1200) rank = "s";
        else if (xp > 1000) rank = "a";
        else if (xp > 800) rank = "b";
        else if (xp > 600) rank = "c";
        else if (xp > 400) rank = "d";
        else if (xp > 200) rank = "e";
        else rank = "f";
    }

    void train(JTextArea log, Runnable update) {
        log.append("⚒️ Training begins...\n");
        while (health > 0) {
            health -= 10;
            xp += 10;
            updaterank();
            update.run();
        }
        log.append("💀 You fainted! XP: " + xp + ", Rank: " + rank + "\n");
    }

    void heal(JTextArea log, Runnable update) {
        log.append("💊 Healing begins...\n");
        while (health < 100) {
            health += 10;
            xp += 5;
            updaterank();
            update.run();
        }
        log.append("✅ Fully healed!\n");
    }

    void battle(String enemyname, int enemyhealth, int enemyattack, JTextArea log, Runnable update) {
        log.append("⚔️ Battling " + enemyname + "!\n");
        int myattack = rand.nextInt(20) + 10;

        while (health > 0 && enemyhealth > 0) {
            log.append("🗡️ You hit " + enemyname + " for " + myattack + " dmg.\n");
            enemyhealth -= myattack;
            if (enemyhealth <= 0) break;

            log.append("☠️ " + enemyname + " hits you for " + enemyattack + "\n");
            health -= enemyattack;
            update.run();
        }

        if (health <= 0) {
            log.append("😵 You were defeated!\n");
        } else {
            int rewardxp = rand.nextInt(50) + 25;
            xp += rewardxp;
            updaterank();
            log.append("🏆 Victory! +"+rewardxp+" XP\n");
            if (rand.nextInt(100) < 30) dropweapon(log);
        }
        update.run();
    }

    void dropweapon(JTextArea log) {
        String[] droptable = {"Steel Longsword", "Elven Blade", "Dragon Fang", "Shadow Reaver", "Godslayer Katana"};
        String newweapon = droptable[rand.nextInt(droptable.length)];
        log.append("💎 Drop: " + newweapon + "\n");
        inventory.add(newweapon);
        if (weaponStrength(newweapon) > weaponStrength(this.weapon)) {
            log.append("⚡ Equipped: " + newweapon + "\n");
            weapon = newweapon;
        } else {
            log.append("🗑️ Discarded.\n");
        }
    }

    int weaponStrength(String w) {
        return switch (w) {
            case "Old Iron Sword" -> 1;
            case "Steel Longsword" -> 2;
            case "Elven Blade" -> 3;
            case "Dragon Fang" -> 4;
            case "Shadow Reaver" -> 5;
            case "Godslayer Katana" -> 6;
            default -> 0;
        };
    }

    void savegame(JTextArea log) {
        try {
            FileWriter fw = new FileWriter("save.txt");
            fw.write(name + "\n");
            fw.write(health + "\n");
            fw.write(rank + "\n");
            fw.write(weapon + "\n");
            fw.write(xp + "\n");
            for (String item : inventory) fw.write(item + "\n");
            fw.write("END_INVENTORY\n");
            fw.close();
            log.append("💾 Game saved!\n");
        } catch (IOException e) {
            log.append("❌ Save error: " + e.getMessage() + "\n");
        }
    }

    void loadGame(JTextArea log) {
        try {
            File file = new File("save.txt");
            Scanner sc = new Scanner(file);
            name = sc.nextLine();
            health = Integer.parseInt(sc.nextLine());
            rank = sc.nextLine();
            weapon = sc.nextLine();
            xp = Integer.parseInt(sc.nextLine());
            inventory.clear();
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                if (line.equals("END_INVENTORY")) break;
                inventory.add(line);
            }
            sc.close();
            updaterank();
            log.append("📂 Game loaded!\n");
        } catch (Exception e) {
            log.append("❌ Load error: " + e.getMessage() + "\n");
        }
    }

    void showInventory(JTextArea log) {
        log.append("🎒 Inventory:\n");
        if (inventory.isEmpty()) log.append("🪹 Empty\n");
        else inventory.forEach(item -> log.append("- " + item + "\n"));
    }
}

