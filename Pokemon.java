public class Pokemon{
    private String name;
    private String type;
    private int atk;
    private int def;
    private Item item;
    private int effectDmg;
    private int effectDef;
    private boolean hasFaught;

    Pokemon(){
        name = "";
        type = "";
        atk = 0;
        def = 0;
        item = new Item();
        effectDmg = 0;
        effectDef = 0;
        hasFaught = false;
    }

    public void setAtk(int atk) {
        this.atk = atk;
    }
    public int getAtk() {
        return atk;
    }
    public void setDef(int def) {
        this.def = def;
    }
    public int getDef() {
        return def;
    }
    public void setEffectDef(int effectDef) {
        this.effectDef = effectDef;
    }
    public int getEffectDef() {
        return effectDef;
    }
    public void setEffectDmg(int effectDmg) {
        this.effectDmg = effectDmg;
    }
    public int getEffectDmg() {
        return effectDmg;
    }
    public void setHasFaught(boolean hasFaught) {
        this.hasFaught = hasFaught;
    }
    public boolean getHasFaught(){
        return hasFaught;
    }
    public void setItem(Item item) {
        this.item = item;
    }
    public Item getItem() {
        return item;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setType(String type) {
        this.type = type;
    }
    public String getType() {
        return type;
    }
    
}

