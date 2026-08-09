public class Player{
    private String user;
    private Pokemon poke1;
    private Pokemon poke2;
    private Pokemon poke3;

    Player(){
        user = "";
        poke1 = new Pokemon();
        poke2 = new Pokemon();
        poke3 = new Pokemon();
    }
    public void setPoke1(Pokemon poke1) {
        this.poke1 = poke1;
    }
    public Pokemon getPoke1() {
        return poke1;
    }
    public void setPoke2(Pokemon poke2) {
        this.poke2 = poke2;
    }
    public Pokemon getPoke2() {
        return poke2;
    }
    public void setPoke3(Pokemon poke3) {
        this.poke3 = poke3;
    }
    public Pokemon getPoke3() {
        return poke3;
    }
    public void setUser(String user) {
        this.user = user;
    }
    public String getUser() {
        return user;
    }
}