import java.util.Random;
import java.util.ArrayList;
public class Compu{
    private Player self;
    private Player player;
    

    Random asatpramad = new Random();
    int atk = asatpramad.nextInt(100) + 1;
    int def = asatpramad.nextInt(100) + 1;
    private ArrayList<Item> iList = new ArrayList<Item>();
    int dmg = asatpramad.nextInt(150) + 1;
    

    Compu(){
        iList.add(new Item("Claw", "+Atk", 10, 50));
        iList.add(new Item("Shell", "+Def", 10, 50));
        iList.add(new Item("Spike", "Dmg", dmg, 85));
        iList.add(new Item("Fairy", "-Atk", -10, 70));
        iList.add(new Item("Chain", "-Def", -10, 60));
        iList.add(new Item("Potion", "+Def", 5, 100));
        iList.add(new Item("Death", "Dmg", 1000, 1));
        iList.add(new Item("Luck", "+Def", 1000, 1));
        iList.add(new Item("Rain Hat", "+Def", 15, 40));
        iList.add(new Item("Leaf", "+Atk", 18, 35));
        self = new Player();
        self.setUser("GLaDOS");
        self.getPoke1().setName("Morality");
        self.getPoke1().setType("Electric");
        self.getPoke1().setAtk(atk);
        self.getPoke1().setDef(def);
        self.getPoke1().setItem(iList.get(asatpramad.nextInt(iList.size())));
        self.getPoke2().setName("Curiosity");
        self.getPoke2().setType("Fire");
        self.getPoke2().setAtk(atk);
        self.getPoke2().setDef(def);
        self.getPoke2().setItem(iList.get(asatpramad.nextInt(iList.size())));
        self.getPoke3().setName("Intelligence");
        self.getPoke3().setType("Water");
        self.getPoke3().setAtk(atk);
        self.getPoke3().setDef(def);
        self.getPoke3().setItem(iList.get(asatpramad.nextInt(iList.size())));
        player = new Player();
    }
    
    public void setPlayer(Player player) {
        this.player = player;
    }
    public Player getPlayer() {
        return player;
    }

    public void setSelf(Player self) {
        this.self = self;
    }
    public Player getSelf() {
        return self;
    }
    public ArrayList<Item> getIList() {
        return iList;
    }

}

