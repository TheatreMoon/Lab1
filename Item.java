
public class Item{
    private String name;
    private String typeff;
    private int effect;
    private int prob;

    public Item(){
        name = "";
        typeff = "";
        effect = 0;
        prob = 0;
    }

    public Item(String name, String typeff, int effect, int prob) {
        this.name = name;
        this.typeff = typeff;
        this.effect = effect;
        this.prob = prob;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }
    public String getTypeff(){
        return typeff;
    }
    public void setTypeff(String typeff){
        this.typeff = typeff;
    }
    public void setEffect(int effect){
        this.effect = effect;
    }
    public int getEffect(){
        return effect;
    }
    public int getProb(){
        return prob;
    }
    public void setProb(int prob){
        this.prob = prob;
    }



}