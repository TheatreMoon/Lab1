import java.util.Random;
import java.util.Scanner; 
public class Main {
    public static void main(String[] args){
        System.out.println("Welcome");
        Scanner keyboard = new Scanner(System.in);
        Compu game = new Compu();
        String option = "0";
        while(!option.equals("6")){
        System.out.println("What action do you wish to perform?" + "\n");
        System.out.println("1 - Set User Info"+ "\n");
        System.out.println("2 - Create Pokemon"+ "\n");
        System.out.println("3 - Begin Battle"+ "\n");
        System.out.println("4 - Modify Pokemon"+ "\n");
        System.out.println("5 - Create item"+ "\n");
        System.out.println("6 - Leave"+ "\n");
        option = keyboard.nextLine();
        Random asatpramad = new Random();


        switch(option){
            case "1":
                System.out.println("What name do you wish to be called?");
                String name1 = keyboard.nextLine();
                game.getPlayer().setUser(name1);
                break;
            case "2":
                for (int i = 1; i < 4; i+=1){
                    System.out.println("What is the name of your Pokemon number " + i + "?");
                    String pokeName = keyboard.nextLine();
                    System.out.println("What is the type of your Pokemon number " + i + "?");
                    System.out.println("1 - Electric" + "\n" + "2 - Fire" + "\n" + "3 - Water" + "\n" + "4 - Grass");
                    String pokeType = keyboard.nextLine();
                    if (!pokeType.equals("1") && !pokeType.equals("2") && !pokeType.equals("3") && !pokeType.equals("4")) {
                        System.out.println("Invalid input");
                        i-=1;
                    }
                    else{
                    switch(i){
                        case 1:
                            game.getPlayer().getPoke1().setName(pokeName);
                            if (pokeType.equals("1")){
                                game.getPlayer().getPoke1().setType("Electric");
                            }
                            else if (pokeType.equals("2")){
                                game.getPlayer().getPoke1().setType("Fire");
                            }
                            else if (pokeType.equals("3")){
                                game.getPlayer().getPoke1().setType("Water");
                            }
                            else if (pokeType.equals("4")){
                                game.getPlayer().getPoke1().setType("Grass");
                            }
                            game.getPlayer().getPoke1().setAtk(asatpramad.nextInt(100) + 1);
                            game.getPlayer().getPoke1().setDef(asatpramad.nextInt(100) + 1);
                            game.getPlayer().getPoke1().setItem(game.getIList().get(asatpramad.nextInt(game.getIList().size())));
                            break;
                        case 2:
                            game.getPlayer().getPoke2().setName(pokeName);
                            if (pokeType.equals("1")){
                                game.getPlayer().getPoke2().setType("Electric");
                            }
                            else if (pokeType.equals("2")){
                                game.getPlayer().getPoke2().setType("Fire");
                            }
                            else if (pokeType.equals("3")){
                                game.getPlayer().getPoke2().setType("Water");
                            }
                            else if (pokeType.equals("4")){
                                game.getPlayer().getPoke2().setType("Grass");
                            }
                            game.getPlayer().getPoke2().setAtk(asatpramad.nextInt(100) + 1);
                            game.getPlayer().getPoke2().setDef(asatpramad.nextInt(100) + 1);
                            game.getPlayer().getPoke2().setItem(game.getIList().get(asatpramad.nextInt(game.getIList().size())));
                            break;
                        case 3:
                            game.getPlayer().getPoke3().setName(pokeName);  
                            if (pokeType.equals("1")){
                                    game.getPlayer().getPoke3().setType("Electric");
                                }
                                else if (pokeType.equals("2")){
                                    game.getPlayer().getPoke3().setType("Fire");
                                }
                                else if (pokeType.equals("3")){
                                    game.getPlayer().getPoke3().setType("Water");
                                }
                                else if (pokeType.equals("4")){
                                    game.getPlayer().getPoke3().setType("Grass");
                                }
                            game.getPlayer().getPoke3().setAtk(asatpramad.nextInt(100) + 1);
                            game.getPlayer().getPoke3().setDef(asatpramad.nextInt(100) + 1);
                            game.getPlayer().getPoke3().setItem(game.getIList().get(asatpramad.nextInt(game.getIList().size())));

                            break;
                            }}}
            break;
            case "3":
                    System.out.println("Battle has begun");
                    int i = 1;
                    while(i <= 4){
                    System.out.println("Choose your Pokemon to fight with");
                    System.out.println("1 - " + game.getPlayer().getPoke1().getName());
                    System.out.println("2 - " + game.getPlayer().getPoke2().getName());
                    System.out.println("3 - " + game.getPlayer().getPoke3().getName());
                    String PokeOption = keyboard.nextLine();
                    int turn1atkdmg = 0;
                    int turn1dmg = 0;
                    int turn2atkdmg = 0;
                    int turn2dmg = 0;
                    int turn3atkdmg = 0;
                    int turn3dmg = 0;
                    int turn4atkdmg = 0;
                    int turn4dmg = 0;
                    
                    if (i == 4) {
                            game.getSelf().getPoke1().setHasFaught(false);
                            game.getSelf().getPoke2().setHasFaught(false);  
                            game.getSelf().getPoke3().setHasFaught(false);
                            game.getPlayer().getPoke1().setHasFaught(false);
                            game.getPlayer().getPoke2().setHasFaught(false);
                            game.getPlayer().getPoke3().setHasFaught(false);
                            } 
                    if (!PokeOption.equals("1") && !PokeOption.equals("2") && !PokeOption.equals("3") || (PokeOption.equals("1") && game.getPlayer().getPoke1().getHasFaught() == true) || (PokeOption.equals("2") && game.getPlayer().getPoke2().getHasFaught() == true) || (PokeOption.equals("3") && game.getPlayer().getPoke3().getHasFaught() == true)){
                        System.out.println("Invalid input");
                    }
                    else{
                        switch(PokeOption){
                            case "1":
                                game.getPlayer().getPoke1().setHasFaught(true);
                                break;
                            case "2":
                                game.getPlayer().getPoke2().setHasFaught(true);
                                break;
                            case "3":
                                game.getPlayer().getPoke3().setHasFaught(true);
                                break;
                        }
                        
                        
                        
                        int compuOption = asatpramad.nextInt(3) + 1;
                        switch(i){
                            case 1:
                                game.getSelf().getPoke1().setHasFaught(true);
                                break;
                            case 2:
                                game.getSelf().getPoke2().setHasFaught(true);
                                break;
                            case 3:
                                game.getSelf().getPoke3().setHasFaught(true);
                                break;
                            case 4:
                                switch(compuOption){
                                    case 1:
                                        game.getSelf().getPoke1().setHasFaught(true);
                                        break;
                                    case 2:
                                        game.getSelf().getPoke2().setHasFaught(true);
                                        break;
                                    case 3:
                                        game.getSelf().getPoke3().setHasFaught(true);
                                        break;
                                }
                                break;
                                   
                            
                            }

                            System.out.println("Beginning battle round " + i);
                            System.out.println("What do you wish to do?" + "\n");
                            System.out.println("1 - Attack" + "\n");
                            System.out.println("2 - Use Item" + "\n");
                            String battleOption = keyboard.nextLine();
                            if (!battleOption.equals("1") && !battleOption.equals("2")){
                                System.out.println("Invalid input");
                            }
                            else{
                                switch(battleOption){
                                    case "1":
                                        System.out.println("You have chosen to attack");
                                        switch(PokeOption){
                                            case "1":
                                                switch(i){
                                                    case 1:
                                                        if(game.getSelf().getPoke1().getType().equals("Electric") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Water") && game.getPlayer().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Fire") && game.getPlayer().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Grass") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke1().getType().equals("Electric") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Water") && game.getSelf().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Fire") && game.getSelf().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Grass") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        turn1atkdmg = game.getPlayer().getPoke1().getAtk() + game.getPlayer().getPoke1().getEffectDmg() - game.getSelf().getPoke1().getDef() - game.getSelf().getPoke1().getEffectDef();
                                                        turn1dmg = game.getSelf().getPoke1().getAtk() + game.getSelf().getPoke1().getEffectDmg() - game.getPlayer().getPoke1().getDef() - game.getPlayer().getPoke1().getEffectDef();
                                                        break;
                                                    case 2:
                                                        if(game.getSelf().getPoke2().getType().equals("Electric") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Water") && game.getPlayer().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Fire") && game.getPlayer().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Grass") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke1().getType().equals("Electric") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Water") && game.getSelf().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Fire") && game.getSelf().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Grass") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        turn2atkdmg = game.getPlayer().getPoke1().getAtk() + game.getPlayer().getPoke1().getEffectDmg() - game.getSelf().getPoke2().getDef() - game.getSelf().getPoke2().getEffectDef();
                                                        turn2dmg = game.getSelf().getPoke2().getAtk() + game.getSelf().getPoke2().getEffectDmg() - game.getPlayer().getPoke1().getDef() - game.getPlayer().getPoke1().getEffectDef();
                                                        break;
                                                    case 3:
                                                        if(game.getSelf().getPoke3().getType().equals("Electric") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Water") && game.getPlayer().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Fire") && game.getPlayer().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Grass") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke1().getType().equals("Electric") && game.getSelf().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Water") && game.getSelf().getPoke3().getType().equals("Fire")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Fire") && game.getSelf().getPoke3().getType().equals("Grass")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Grass") && game.getSelf().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        turn3atkdmg = game.getPlayer().getPoke1().getAtk() + game.getPlayer().getPoke1().getEffectDmg() - game.getSelf().getPoke3().getDef() - game.getSelf().getPoke3().getEffectDef();
                                                        turn3dmg = game.getSelf().getPoke3().getAtk() + game.getSelf().getPoke3().getEffectDmg() - game.getPlayer().getPoke1().getDef() - game.getPlayer().getPoke1().getEffectDef();
                                                        break;
                                                    case 4:
                                                        turn4atkdmg = 0;
                                                        turn4dmg = 0;
                                                        switch(compuOption){
                                                            case 1:
                                                                if(game.getSelf().getPoke1().getType().equals("Electric") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Water") && game.getPlayer().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Fire") && game.getPlayer().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Grass") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke1().getType().equals("Electric") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Water") && game.getSelf().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Fire") && game.getSelf().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Grass") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                                turn4atkdmg = game.getPlayer().getPoke1().getAtk() + game.getPlayer().getPoke1().getEffectDmg() - game.getSelf().getPoke1().getDef() - game.getSelf().getPoke1().getEffectDef();
                                                                turn4dmg = game.getSelf().getPoke1().getAtk() + game.getSelf().getPoke1().getEffectDmg() - game.getPlayer().getPoke1().getDef() - game.getPlayer().getPoke1().getEffectDef();
                                                                break;
                                                            case 2:
                                                                if(game.getSelf().getPoke2().getType().equals("Electric") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Water") && game.getPlayer().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Fire") && game.getPlayer().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Grass") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke1().getType().equals("Electric") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Water") && game.getSelf().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Fire") && game.getSelf().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Grass") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                                turn4atkdmg = game.getPlayer().getPoke1().getAtk() + game.getPlayer().getPoke1().getEffectDmg() - game.getSelf().getPoke2().getDef() - game.getSelf().getPoke2().getEffectDef();
                                                                turn4dmg = game.getSelf().getPoke2().getAtk() + game.getSelf().getPoke2().getEffectDmg() - game.getPlayer().getPoke1().getDef() - game.getPlayer().getPoke1().getEffectDef();
                                                                break;
                                                            case 3:
                                                                if(game.getSelf().getPoke3().getType().equals("Electric") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Water") && game.getPlayer().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Fire") && game.getPlayer().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Grass") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke1().getType().equals("Electric") && game.getSelf().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Water") && game.getSelf().getPoke3().getType().equals("Fire")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Fire") && game.getSelf().getPoke3().getType().equals("Grass")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Grass") && game.getSelf().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                                turn4atkdmg = game.getPlayer().getPoke1().getAtk() + game.getPlayer().getPoke1().getEffectDmg() - game.getSelf().getPoke3().getDef() - game.getSelf().getPoke3().getEffectDef();
                                                                turn4dmg = game.getSelf().getPoke3().getAtk() + game.getSelf().getPoke3().getEffectDmg() - game.getPlayer().getPoke1().getDef() - game.getPlayer().getPoke1().getEffectDef();
                                                                break;
                                                        }
                                                        
                                                        break;
                                                }
                                                break;
                                            case "2":
                                                switch(i){
                                                    case 1:
                                                        if(game.getSelf().getPoke1().getType().equals("Electric") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Water") && game.getPlayer().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Fire") && game.getPlayer().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Grass") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke2().getType().equals("Electric") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Water") && game.getSelf().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Fire") && game.getSelf().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Grass") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        turn1atkdmg = game.getPlayer().getPoke2().getAtk() + game.getPlayer().getPoke2().getEffectDmg() - game.getSelf().getPoke1().getDef() - game.getSelf().getPoke1().getEffectDef();
                                                        turn1dmg = game.getSelf().getPoke1().getAtk() + game.getSelf().getPoke1().getEffectDmg() - game.getPlayer().getPoke2().getDef() - game.getPlayer().getPoke2().getEffectDef();
                                                        break;
                                                    case 2:
                                                        if(game.getSelf().getPoke2().getType().equals("Electric") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Water") && game.getPlayer().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Fire") && game.getPlayer().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Grass") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke2().getType().equals("Electric") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Water") && game.getSelf().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Fire") && game.getSelf().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Grass") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        turn2atkdmg = game.getPlayer().getPoke2().getAtk() + game.getPlayer().getPoke2().getEffectDmg() - game.getSelf().getPoke2().getDef() - game.getSelf().getPoke2().getEffectDef();
                                                        turn2dmg = game.getSelf().getPoke2().getAtk() + game.getSelf().getPoke2().getEffectDmg() - game.getPlayer().getPoke2().getDef() - game.getPlayer().getPoke2().getEffectDef();
                                                        break;
                                                    case 3:
                                                        if(game.getSelf().getPoke3().getType().equals("Electric") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Water") && game.getPlayer().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Fire") && game.getPlayer().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Grass") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke2().getType().equals("Electric") && game.getSelf().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Water") && game.getSelf().getPoke3().getType().equals("Fire")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Fire") && game.getSelf().getPoke3().getType().equals("Grass")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Grass") && game.getSelf().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        turn3atkdmg = game.getPlayer().getPoke2().getAtk() + game.getPlayer().getPoke2().getEffectDmg() - game.getSelf().getPoke3().getDef() - game.getSelf().getPoke3().getEffectDef();
                                                        turn3dmg = game.getSelf().getPoke3().getAtk() + game.getSelf().getPoke3().getEffectDmg() - game.getPlayer().getPoke2().getDef() - game.getPlayer().getPoke2().getEffectDef();
                                                        break;
                                                    case 4:
                                                        turn4atkdmg = 0;
                                                        turn4dmg = 0;
                                                        switch(compuOption){
                                                            case 1:
                                                                if(game.getSelf().getPoke1().getType().equals("Electric") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Water") && game.getPlayer().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Fire") && game.getPlayer().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Grass") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke2().getType().equals("Electric") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Water") && game.getSelf().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Fire") && game.getSelf().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Grass") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                                turn4atkdmg = game.getPlayer().getPoke2().getAtk() + game.getPlayer().getPoke2().getEffectDmg() - game.getSelf().getPoke1().getDef() - game.getSelf().getPoke1().getEffectDef();
                                                                turn4dmg = game.getSelf().getPoke1().getAtk() + game.getSelf().getPoke1().getEffectDmg() - game.getPlayer().getPoke2().getDef() - game.getPlayer().getPoke2().getEffectDef();
                                                                break;
                                                            case 2:
                                                                if(game.getSelf().getPoke2().getType().equals("Electric") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Water") && game.getPlayer().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Fire") && game.getPlayer().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Grass") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke2().getType().equals("Electric") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Water") && game.getSelf().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Fire") && game.getSelf().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Grass") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                                turn4atkdmg = game.getPlayer().getPoke2().getAtk() + game.getPlayer().getPoke2().getEffectDmg() - game.getSelf().getPoke2().getDef() - game.getSelf().getPoke2().getEffectDef();
                                                                turn4dmg = game.getSelf().getPoke2().getAtk() + game.getSelf().getPoke2().getEffectDmg() - game.getPlayer().getPoke2().getDef() - game.getPlayer().getPoke2().getEffectDef();
                                                                break;
                                                            case 3:
                                                                if(game.getSelf().getPoke3().getType().equals("Electric") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Water") && game.getPlayer().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Fire") && game.getPlayer().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Grass") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke2().getType().equals("Electric") && game.getSelf().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Water") && game.getSelf().getPoke3().getType().equals("Fire")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Fire") && game.getSelf().getPoke3().getType().equals("Grass")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Grass") && game.getSelf().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                                turn4atkdmg = game.getPlayer().getPoke2().getAtk() + game.getPlayer().getPoke2().getEffectDmg() - game.getSelf().getPoke3().getDef() - game.getSelf().getPoke3().getEffectDef();
                                                                turn4dmg = game.getSelf().getPoke3().getAtk() + game.getSelf().getPoke3().getEffectDmg() - game.getPlayer().getPoke2().getDef() - game.getPlayer().getPoke2().getEffectDef();
                                                                break;
                                                        }
                                                        
                                                        break;
                                                }
                                                break;
                                            case "3":
                                                switch(i){
                                                    case 1:
                                                        if(game.getSelf().getPoke1().getType().equals("Electric") && game.getPlayer().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Water") && game.getPlayer().getPoke3().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Fire") && game.getPlayer().getPoke3().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Grass") && game.getPlayer().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke3().getType().equals("Electric") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Water") && game.getSelf().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Fire") && game.getSelf().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Grass") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        turn1atkdmg = game.getPlayer().getPoke3().getAtk() + game.getPlayer().getPoke3().getEffectDmg() - game.getSelf().getPoke1().getDef() - game.getSelf().getPoke1().getEffectDef();
                                                        turn1dmg = game.getSelf().getPoke1().getAtk() + game.getSelf().getPoke1().getEffectDmg() - game.getPlayer().getPoke3().getDef() - game.getPlayer().getPoke3().getEffectDef();
                                                        break;
                                                    case 2:
                                                        if(game.getSelf().getPoke2().getType().equals("Electric") && game.getPlayer().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Water") && game.getPlayer().getPoke3().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Fire") && game.getPlayer().getPoke3().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Grass") && game.getPlayer().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke3().getType().equals("Electric") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Water") && game.getSelf().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Fire") && game.getSelf().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Grass") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        turn2atkdmg = game.getPlayer().getPoke3().getAtk() + game.getPlayer().getPoke3().getEffectDmg() - game.getSelf().getPoke2().getDef() - game.getSelf().getPoke2().getEffectDef();
                                                        turn2dmg = game.getSelf().getPoke2().getAtk() + game.getSelf().getPoke2().getEffectDmg() - game.getPlayer().getPoke3().getDef() - game.getPlayer().getPoke3().getEffectDef();
                                                        break;
                                                    case 3:
                                                        if(game.getSelf().getPoke3().getType().equals("Electric") && game.getPlayer().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Water") && game.getPlayer().getPoke3().getType().equals("Fire")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Fire") && game.getPlayer().getPoke3().getType().equals("Grass")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Grass") && game.getPlayer().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke3().getType().equals("Electric") && game.getSelf().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Water") && game.getSelf().getPoke3().getType().equals("Fire")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Fire") && game.getSelf().getPoke3().getType().equals("Grass")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Grass") && game.getSelf().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        turn3atkdmg = game.getPlayer().getPoke3().getAtk() + game.getPlayer().getPoke3().getEffectDmg() - game.getSelf().getPoke3().getDef() - game.getSelf().getPoke3().getEffectDef();
                                                        turn3dmg = game.getSelf().getPoke3().getAtk() + game.getSelf().getPoke3().getEffectDmg() - game.getPlayer().getPoke3().getDef() - game.getPlayer().getPoke3().getEffectDef();
                                                        break;
                                                    case 4:
                                                        turn4atkdmg = 0;
                                                        turn4dmg = 0;
                                                        switch(compuOption){
                                                            case 1:
                                                                if(game.getSelf().getPoke1().getType().equals("Electric") && game.getPlayer().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Water") && game.getPlayer().getPoke3().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Fire") && game.getPlayer().getPoke3().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Grass") && game.getPlayer().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke3().getType().equals("Electric") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Water") && game.getSelf().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Fire") && game.getSelf().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Grass") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                                turn4atkdmg = game.getPlayer().getPoke3().getAtk() + game.getPlayer().getPoke3().getEffectDmg() - game.getSelf().getPoke1().getDef() - game.getSelf().getPoke1().getEffectDef();
                                                                turn4dmg = game.getSelf().getPoke1().getAtk() + game.getSelf().getPoke1().getEffectDmg() - game.getPlayer().getPoke3().getDef() - game.getPlayer().getPoke3().getEffectDef();
                                                                break;
                                                            case 2:
                                                                if(game.getSelf().getPoke2().getType().equals("Electric") && game.getPlayer().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Water") && game.getPlayer().getPoke3().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Fire") && game.getPlayer().getPoke3().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Grass") && game.getPlayer().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke3().getType().equals("Electric") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Water") && game.getSelf().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Fire") && game.getSelf().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Grass") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                                turn4atkdmg = game.getPlayer().getPoke3().getAtk() + game.getPlayer().getPoke3().getEffectDmg() - game.getSelf().getPoke2().getDef() - game.getSelf().getPoke2().getEffectDef();
                                                                turn4dmg = game.getSelf().getPoke2().getAtk() + game.getSelf().getPoke2().getEffectDmg() - game.getPlayer().getPoke3().getDef() - game.getPlayer().getPoke3().getEffectDef();
                                                                break;
                                                            case 3:
                                                                turn4atkdmg = game.getPlayer().getPoke3().getAtk() + game.getPlayer().getPoke3().getEffectDmg() - game.getSelf().getPoke3().getDef() - game.getSelf().getPoke3().getEffectDef();
                                                                turn4dmg = game.getSelf().getPoke3().getAtk() + game.getSelf().getPoke3().getEffectDmg() - game.getPlayer().getPoke3().getDef() - game.getPlayer().getPoke3().getEffectDef();
                                                                break;
                                                        }
                                                        
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                        
                                        case "2":
                                            System.out.println("You have chosen to use an item.");
                                            int itemDmg = 0;
                                            switch(PokeOption){
                                            case "1":
                                                itemDmg = 0;
                                                String iteminuse1 = game.getPlayer().getPoke1().getItem().getTypeff();
                                                System.out.println("The item is " + game.getPlayer().getPoke1().getItem().getName() + " and it has a " + game.getPlayer().getPoke1().getItem().getProb() + "% chance of working.");
                                                        switch(iteminuse1){
                                                            case "+Atk":
                                                                if (game.getPlayer().getPoke1().getItem().getProb() > asatpramad.nextInt(100)+1) {
                                                                    game.getPlayer().getPoke1().setEffectDmg(+game.getPlayer().getPoke1().getItem().getEffect());
                                                                    game.getPlayer().getPoke2().setEffectDmg(+game.getPlayer().getPoke1().getItem().getEffect());
                                                                    game.getPlayer().getPoke3().setEffectDmg(+game.getPlayer().getPoke1().getItem().getEffect());
                                                                    System.out.println("And do an aditional " + game.getPlayer().getPoke1().getItem().getEffect() + " damage.");
                                                                    System.out.println("The item worked!");
                                                                }
                                                                else {
                                                                    System.out.println("And do an aditional " + game.getPlayer().getPoke1().getItem().getEffect() + " damage.");
                                                                    System.out.println("The item failed to work.");
                                                                }
                                                                break;
                                                            case "+Def":
                                                                if (game.getPlayer().getPoke1().getItem().getProb() > asatpramad.nextInt(100)+1) {
                                                                    game.getPlayer().getPoke1().setEffectDef(+game.getPlayer().getPoke1().getItem().getEffect());
                                                                    game.getPlayer().getPoke2().setEffectDef(+game.getPlayer().getPoke1().getItem().getEffect());
                                                                    game.getPlayer().getPoke3().setEffectDef(+game.getPlayer().getPoke1().getItem().getEffect());
                                                                    System.out.println("And do an aditional " + game.getPlayer().getPoke1().getItem().getEffect() + " defence.");
                                                                    System.out.println("The item worked!");
                                                                }
                                                                else {
                                                                    System.out.println("And do an aditional " + game.getPlayer().getPoke1().getItem().getEffect() + " defence.");
                                                                    System.out.println("The item failed to work.");
                                                                }
                                                                break;
                                                            case "Dmg":
                                                                if (game.getPlayer().getPoke1().getItem().getProb() > asatpramad.nextInt(100)+1) {
                                                                    itemDmg = game.getPlayer().getPoke1().getItem().getEffect();
                                                                    System.out.println("And do " + game.getPlayer().getPoke1().getItem().getEffect() + " damage.");
                                                                    System.out.println("The item worked!"); 
                                                                }
                                                                else {
                                                                    System.out.println("And do " + game.getPlayer().getPoke1().getItem().getEffect() + " damage.");
                                                                    System.out.println("The item failed to work.");
                                                                }
                                                                break;
                                                            case "-Atk":
                                                                if (game.getPlayer().getPoke1().getItem().getProb() > asatpramad.nextInt(100)+1) {
                                                                    game.getSelf().getPoke1().setEffectDmg(+game.getPlayer().getPoke1().getItem().getEffect());
                                                                    game.getSelf().getPoke2().setEffectDmg(+game.getPlayer().getPoke1().getItem().getEffect());
                                                                    game.getSelf().getPoke3().setEffectDmg(+game.getPlayer().getPoke1().getItem().getEffect());
                                                                    System.out.println("And reduce the enemies damage by " + game.getPlayer().getPoke1().getItem().getEffect() + ".");
                                                                    System.out.println("The item worked!");
                                                                }
                                                                else {
                                                                    System.out.println("And reduce the enemies damage by " + game.getPlayer().getPoke1().getItem().getEffect() + ".");
                                                                    System.out.println("The item failed to work.");
                                                                }
                                                                break;
                                                            case "-Def":
                                                                if (game.getPlayer().getPoke1().getItem().getProb() > asatpramad.nextInt(100)+1) {
                                                                    game.getSelf().getPoke1().setEffectDef(+game.getPlayer().getPoke1().getItem().getEffect());
                                                                    game.getSelf().getPoke2().setEffectDef(+game.getPlayer().getPoke1().getItem().getEffect());
                                                                    game.getSelf().getPoke3().setEffectDef(+game.getPlayer().getPoke1().getItem().getEffect());
                                                                    System.out.println("And reduce the enemies defence by " + game.getPlayer().getPoke1().getItem().getEffect() + ".");
                                                                    System.out.println("The item worked!");
                                                                }
                                                                else {
                                                                    System.out.println("And reduce the enemies defence by " + game.getPlayer().getPoke1().getItem().getEffect() + ".");
                                                                    System.out.println("The item failed to work.");
                                                                }
                                                            
                                                        }
                                                switch(i){
                                                    case 1:
                                                        if(game.getSelf().getPoke1().getType().equals("Electric") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Water") && game.getPlayer().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Fire") && game.getPlayer().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Grass") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke1().getType().equals("Electric") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Water") && game.getSelf().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Fire") && game.getSelf().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Grass") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        turn1atkdmg = itemDmg + game.getPlayer().getPoke1().getAtk() + game.getPlayer().getPoke1().getEffectDmg() - game.getSelf().getPoke1().getDef() - game.getSelf().getPoke1().getEffectDef();
                                                        turn1dmg = game.getSelf().getPoke1().getAtk() + game.getSelf().getPoke1().getEffectDmg() - game.getPlayer().getPoke1().getDef() - game.getPlayer().getPoke1().getEffectDef();
                                                        break;
                                                    case 2:
                                                        if(game.getSelf().getPoke2().getType().equals("Electric") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Water") && game.getPlayer().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Fire") && game.getPlayer().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Grass") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke1().getType().equals("Electric") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Water") && game.getSelf().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Fire") && game.getSelf().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Grass") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        turn2atkdmg = itemDmg + game.getPlayer().getPoke1().getAtk() + game.getPlayer().getPoke1().getEffectDmg() - game.getSelf().getPoke2().getDef() - game.getSelf().getPoke2().getEffectDef();
                                                        turn2dmg = game.getSelf().getPoke2().getAtk() + game.getSelf().getPoke2().getEffectDmg() - game.getPlayer().getPoke1().getDef() - game.getPlayer().getPoke1().getEffectDef();
                                                        break;
                                                    case 3:
                                                        if(game.getSelf().getPoke3().getType().equals("Electric") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Water") && game.getPlayer().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Fire") && game.getPlayer().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Grass") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke1().getType().equals("Electric") && game.getSelf().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Water") && game.getSelf().getPoke3().getType().equals("Fire")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Fire") && game.getSelf().getPoke3().getType().equals("Grass")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Grass") && game.getSelf().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        turn3atkdmg = itemDmg + game.getPlayer().getPoke1().getAtk() + game.getPlayer().getPoke1().getEffectDmg() - game.getSelf().getPoke3().getDef() - game.getSelf().getPoke3().getEffectDef();
                                                        turn3dmg = game.getSelf().getPoke3().getAtk() + game.getSelf().getPoke3().getEffectDmg() - game.getPlayer().getPoke1().getDef() - game.getPlayer().getPoke1().getEffectDef();
                                                        break;
                                                    case 4:
                                                        turn4atkdmg = 0;
                                                        turn4dmg = 0;
                                                        switch(compuOption){
                                                            case 1:
                                                                if(game.getSelf().getPoke1().getType().equals("Electric") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Water") && game.getPlayer().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Fire") && game.getPlayer().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Grass") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke1().getType().equals("Electric") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Water") && game.getSelf().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Fire") && game.getSelf().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Grass") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                                turn4atkdmg = itemDmg + game.getPlayer().getPoke1().getAtk() + game.getPlayer().getPoke1().getEffectDmg() - game.getSelf().getPoke1().getDef() - game.getSelf().getPoke1().getEffectDef();
                                                                turn4dmg = game.getSelf().getPoke1().getAtk() + game.getSelf().getPoke1().getEffectDmg() - game.getPlayer().getPoke1().getDef() - game.getPlayer().getPoke1().getEffectDef();
                                                                break;
                                                            case 2:
                                                                if(game.getSelf().getPoke2().getType().equals("Electric") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Water") && game.getPlayer().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Fire") && game.getPlayer().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Grass") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke1().getType().equals("Electric") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Water") && game.getSelf().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Fire") && game.getSelf().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Grass") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                                turn4atkdmg = itemDmg + game.getPlayer().getPoke1().getAtk() + game.getPlayer().getPoke1().getEffectDmg() - game.getSelf().getPoke2().getDef() - game.getSelf().getPoke2().getEffectDef();
                                                                turn4dmg = game.getSelf().getPoke2().getAtk() + game.getSelf().getPoke2().getEffectDmg() - game.getPlayer().getPoke1().getDef() - game.getPlayer().getPoke1().getEffectDef();
                                                                break;
                                                            case 3:
                                                                if(game.getSelf().getPoke3().getType().equals("Electric") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Water") && game.getPlayer().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Fire") && game.getPlayer().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Grass") && game.getPlayer().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke1().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke1().getType().equals("Electric") && game.getSelf().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Water") && game.getSelf().getPoke3().getType().equals("Fire")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Fire") && game.getSelf().getPoke3().getType().equals("Grass")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke1().getType().equals("Grass") && game.getSelf().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke1().setEffectDmg(+20);
                                                        }
                                                                turn4atkdmg = itemDmg + game.getPlayer().getPoke1().getAtk() + game.getPlayer().getPoke1().getEffectDmg() - game.getSelf().getPoke3().getDef() - game.getSelf().getPoke3().getEffectDef();
                                                                turn4dmg = game.getSelf().getPoke3().getAtk() + game.getSelf().getPoke3().getEffectDmg() - game.getPlayer().getPoke1().getDef() - game.getPlayer().getPoke1().getEffectDef();
                                                                break;
                                                        }
                                                        
                                                        break;
                                                }
                                                break;
                                            case "2":
                                                System.out.println("The item is " + game.getPlayer().getPoke2().getItem().getName() + " and it has a " + game.getPlayer().getPoke2().getItem().getProb() + "% chance of working.");
                                                String iteminuse2 = game.getPlayer().getPoke2().getItem().getTypeff();
                                                itemDmg = 0;
                                                        switch(iteminuse2){
                                                            case "+Atk":
                                                                if (game.getPlayer().getPoke2().getItem().getProb() > asatpramad.nextInt(100)+1) {
                                                                    game.getPlayer().getPoke1().setEffectDmg(+game.getPlayer().getPoke2().getItem().getEffect());
                                                                    game.getPlayer().getPoke2().setEffectDmg(+game.getPlayer().getPoke2().getItem().getEffect());
                                                                    game.getPlayer().getPoke3().setEffectDmg(+game.getPlayer().getPoke2().getItem().getEffect());
                                                                    System.out.println("And do an aditional " + game.getPlayer().getPoke2().getItem().getEffect() + " damage.");
                                                                    System.out.println("The item worked!");
                                                                }
                                                                else {
                                                                    System.out.println("And do an aditional " + game.getPlayer().getPoke2().getItem().getEffect() + " damage.");
                                                                    System.out.println("The item failed to work.");
                                                                }
                                                                break;
                                                            case "+Def":
                                                                if (game.getPlayer().getPoke2().getItem().getProb() > asatpramad.nextInt(100)+1) {
                                                                    game.getPlayer().getPoke1().setEffectDef(+game.getPlayer().getPoke2().getItem().getEffect());
                                                                    game.getPlayer().getPoke2().setEffectDef(+game.getPlayer().getPoke2().getItem().getEffect());
                                                                    game.getPlayer().getPoke3().setEffectDef(+game.getPlayer().getPoke2().getItem().getEffect());
                                                                    System.out.println("And do an aditional " + game.getPlayer().getPoke2().getItem().getEffect() + " defence.");
                                                                    System.out.println("The item worked!");
                                                                }
                                                                else {
                                                                    System.out.println("And do an aditional " + game.getPlayer().getPoke2().getItem().getEffect() + " defence.");
                                                                    System.out.println("The item failed to work.");
                                                                }
                                                                break;
                                                            case "Dmg":
                                                                if (game.getPlayer().getPoke2().getItem().getProb() > asatpramad.nextInt(100)+1) {
                                                                    itemDmg = game.getPlayer().getPoke2().getItem().getEffect(); 
                                                                    System.out.println("And do " + game.getPlayer().getPoke3().getItem().getEffect() + " damage.");
                                                                    System.out.println("The item worked!");
                                                                }
                                                                else {
                                                                    System.out.println("And do " + game.getPlayer().getPoke3().getItem().getEffect() + " damage.");
                                                                    System.out.println("The item failed to work.");
                                                                }
                                                                break;
                                                            case "-Atk":
                                                                if (game.getPlayer().getPoke2().getItem().getProb() > asatpramad.nextInt(100)+1) {
                                                                    game.getSelf().getPoke1().setEffectDmg(+game.getPlayer().getPoke2().getItem().getEffect());
                                                                    game.getSelf().getPoke2().setEffectDmg(+game.getPlayer().getPoke2().getItem().getEffect());
                                                                    game.getSelf().getPoke3().setEffectDmg(+game.getPlayer().getPoke2().getItem().getEffect());
                                                                    System.out.println("And reduce the enemies damage by " + game.getPlayer().getPoke2().getItem().getEffect() + ".");
                                                                    System.out.println("The item failed to work.");
                                                                }
                                                                else {
                                                                    System.out.println("And reduce the enemies damage by " + game.getPlayer().getPoke2().getItem().getEffect() + ".");
                                                                    System.out.println("The item failed to work.");
                                                                }
                                                                break;
                                                            case "-Def":
                                                                if (game.getPlayer().getPoke2().getItem().getProb() > asatpramad.nextInt(100)+1) {
                                                                    game.getSelf().getPoke1().setEffectDef(+game.getPlayer().getPoke2().getItem().getEffect());
                                                                    game.getSelf().getPoke2().setEffectDef(+game.getPlayer().getPoke2().getItem().getEffect());
                                                                    game.getSelf().getPoke3().setEffectDef(+game.getPlayer().getPoke2().getItem().getEffect());
                                                                    System.out.println("And reduce the enemies defence by " + game.getPlayer().getPoke3().getItem().getEffect() + ".");
                                                                    System.out.println("The item failed to work.");
                                                                }
                                                                else {
                                                                    System.out.println("And reduce the enemies defence by " + game.getPlayer().getPoke2().getItem().getEffect() + ".");
                                                                    System.out.println("The item failed to work.");
                                                                }
                                                            
                                                        }
                                                switch(i){
                                                    case 1:
                                                        if(game.getSelf().getPoke1().getType().equals("Electric") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Water") && game.getPlayer().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Fire") && game.getPlayer().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Grass") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke2().getType().equals("Electric") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Water") && game.getSelf().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Fire") && game.getSelf().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Grass") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        turn1atkdmg = itemDmg +game.getPlayer().getPoke2().getAtk() + game.getPlayer().getPoke2().getEffectDmg() - game.getSelf().getPoke1().getDef() - game.getSelf().getPoke1().getEffectDef();
                                                        turn1dmg = game.getSelf().getPoke1().getAtk() + game.getSelf().getPoke1().getEffectDmg() - game.getPlayer().getPoke2().getDef() - game.getPlayer().getPoke2().getEffectDef();
                                                        break;
                                                    case 2:
                                                        if(game.getSelf().getPoke2().getType().equals("Electric") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Water") && game.getPlayer().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Fire") && game.getPlayer().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Grass") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke2().getType().equals("Electric") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Water") && game.getSelf().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Fire") && game.getSelf().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Grass") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        turn2atkdmg = itemDmg + game.getPlayer().getPoke2().getAtk() + game.getPlayer().getPoke2().getEffectDmg() - game.getSelf().getPoke2().getDef() - game.getSelf().getPoke2().getEffectDef();
                                                        turn2dmg = game.getSelf().getPoke2().getAtk() + game.getSelf().getPoke2().getEffectDmg() - game.getPlayer().getPoke2().getDef() - game.getPlayer().getPoke2().getEffectDef();
                                                        break;
                                                    case 3:
                                                        if(game.getSelf().getPoke3().getType().equals("Electric") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Water") && game.getPlayer().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Fire") && game.getPlayer().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Grass") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke2().getType().equals("Electric") && game.getSelf().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Water") && game.getSelf().getPoke3().getType().equals("Fire")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Fire") && game.getSelf().getPoke3().getType().equals("Grass")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Grass") && game.getSelf().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        turn3atkdmg = itemDmg +game.getPlayer().getPoke2().getAtk() + game.getPlayer().getPoke2().getEffectDmg() - game.getSelf().getPoke3().getDef() - game.getSelf().getPoke3().getEffectDef();
                                                        turn3dmg = game.getSelf().getPoke3().getAtk() + game.getSelf().getPoke3().getEffectDmg() - game.getPlayer().getPoke2().getDef() - game.getPlayer().getPoke2().getEffectDef();
                                                        break;
                                                    case 4:
                                                        turn4atkdmg = 0;
                                                        turn4dmg = 0;
                                                        switch(compuOption){
                                                            case 1:
                                                                if(game.getSelf().getPoke1().getType().equals("Electric") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Water") && game.getPlayer().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Fire") && game.getPlayer().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Grass") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke2().getType().equals("Electric") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Water") && game.getSelf().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Fire") && game.getSelf().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Grass") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                                turn4atkdmg = itemDmg + game.getPlayer().getPoke2().getAtk() + game.getPlayer().getPoke2().getEffectDmg() - game.getSelf().getPoke1().getDef() - game.getSelf().getPoke1().getEffectDef();
                                                                turn4dmg = game.getSelf().getPoke1().getAtk() + game.getSelf().getPoke1().getEffectDmg() - game.getPlayer().getPoke2().getDef() - game.getPlayer().getPoke2().getEffectDef();
                                                                break;
                                                            case 2:
                                                                if(game.getSelf().getPoke2().getType().equals("Electric") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Water") && game.getPlayer().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Fire") && game.getPlayer().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Grass") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke2().getType().equals("Electric") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Water") && game.getSelf().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Fire") && game.getSelf().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Grass") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                                turn4atkdmg = itemDmg + game.getPlayer().getPoke2().getAtk() + game.getPlayer().getPoke2().getEffectDmg() - game.getSelf().getPoke2().getDef() - game.getSelf().getPoke2().getEffectDef();
                                                                turn4dmg = game.getSelf().getPoke2().getAtk() + game.getSelf().getPoke2().getEffectDmg() - game.getPlayer().getPoke2().getDef() - game.getPlayer().getPoke2().getEffectDef();
                                                                break;
                                                            case 3:
                                                                if(game.getSelf().getPoke3().getType().equals("Electric") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Water") && game.getPlayer().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Fire") && game.getPlayer().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Grass") && game.getPlayer().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke2().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke2().getType().equals("Electric") && game.getSelf().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Water") && game.getSelf().getPoke3().getType().equals("Fire")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Fire") && game.getSelf().getPoke3().getType().equals("Grass")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke2().getType().equals("Grass") && game.getSelf().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke2().setEffectDmg(+20);
                                                        }
                                                                turn4atkdmg = itemDmg + game.getPlayer().getPoke2().getAtk() + game.getPlayer().getPoke2().getEffectDmg() - game.getSelf().getPoke3().getDef() - game.getSelf().getPoke3().getEffectDef();
                                                                turn4dmg = game.getSelf().getPoke3().getAtk() + game.getSelf().getPoke3().getEffectDmg() - game.getPlayer().getPoke2().getDef() - game.getPlayer().getPoke2().getEffectDef();
                                                                break;
                                                        }
                                                        
                                                        break;
                                                }
                                                break;
                                            case "3":
                                                System.out.println("The item is " + game.getPlayer().getPoke3().getItem().getName() + " and it has a " + game.getPlayer().getPoke3().getItem().getProb() + "% chance of working.");
                                                String iteminuse3 = game.getPlayer().getPoke3().getItem().getTypeff();
                                                itemDmg = 0;
                                                        switch(iteminuse3){
                                                            case "+Atk":
                                                                if (game.getPlayer().getPoke3().getItem().getProb() > asatpramad.nextInt(100)+1) {
                                                                    game.getPlayer().getPoke1().setEffectDmg(+game.getPlayer().getPoke3().getItem().getEffect());
                                                                    game.getPlayer().getPoke2().setEffectDmg(+game.getPlayer().getPoke3().getItem().getEffect());
                                                                    game.getPlayer().getPoke3().setEffectDmg(+game.getPlayer().getPoke3().getItem().getEffect());
                                                                    System.out.println("And do an aditional " + game.getPlayer().getPoke3().getItem().getEffect() + " damage.");
                                                                    System.out.println("The item worked!");
                                                                }
                                                                else {
                                                                    System.out.println("And do an aditional " + game.getPlayer().getPoke3().getItem().getEffect() + " damage.");
                                                                    System.out.println("The item failed to work.");
                                                                }
                                                                break;
                                                            case "+Def":
                                                                if (game.getPlayer().getPoke3().getItem().getProb() > asatpramad.nextInt(100)+1) {
                                                                    game.getPlayer().getPoke1().setEffectDef(+game.getPlayer().getPoke3().getItem().getEffect());
                                                                    game.getPlayer().getPoke2().setEffectDef(+game.getPlayer().getPoke3().getItem().getEffect());
                                                                    game.getPlayer().getPoke3().setEffectDef(+game.getPlayer().getPoke3().getItem().getEffect());
                                                                    System.out.println("And do an aditional " + game.getPlayer().getPoke3().getItem().getEffect() + " defence.");
                                                                    System.out.println("The item worked!");
                                                                }
                                                                else {
                                                                    System.out.println("And do an aditional " + game.getPlayer().getPoke3().getItem().getEffect() + " defence.");
                                                                
                                                                    System.out.println("The item failed to work.");
                                                                }
                                                                break;
                                                            case "Dmg":
                                                                if (game.getPlayer().getPoke3().getItem().getProb() > asatpramad.nextInt(100)+1) {
                                                                    itemDmg = game.getPlayer().getPoke3().getItem().getEffect(); 
                                                                    System.out.println("And do " + game.getPlayer().getPoke3().getItem().getEffect() + " damage.");
                                                                    System.out.println("The item worked!");
                                                                }
                                                                else {
                                                                    System.out.println("And do " + game.getPlayer().getPoke3().getItem().getEffect() + " damage.");
                                                                    System.out.println("The item failed to work.");
                                                                }
                                                                break;
                                                            case "-Atk":
                                                                if (game.getPlayer().getPoke3().getItem().getProb() > asatpramad.nextInt(100)+1) {
                                                                    game.getSelf().getPoke1().setEffectDmg(+game.getPlayer().getPoke3().getItem().getEffect());
                                                                    game.getSelf().getPoke2().setEffectDmg(+game.getPlayer().getPoke3().getItem().getEffect());
                                                                    game.getSelf().getPoke3().setEffectDmg(+game.getPlayer().getPoke3().getItem().getEffect());
                                                                    System.out.println("And reduce the enemies damage by " + game.getPlayer().getPoke3().getItem().getEffect() + ".");
                                                                    System.out.println("The item worked!");
                                                                }
                                                                else {
                                                                    System.out.println("And reduce the enemies damage by " + game.getPlayer().getPoke3().getItem().getEffect() + ".");
                                                                    System.out.println("The item failed to work.");
                                                                }
                                                                break;
                                                            case "-Def":
                                                                if (game.getPlayer().getPoke3().getItem().getProb() > asatpramad.nextInt(100)+1) {
                                                                    game.getSelf().getPoke1().setEffectDef(+game.getPlayer().getPoke3().getItem().getEffect());
                                                                    game.getSelf().getPoke2().setEffectDef(+game.getPlayer().getPoke3().getItem().getEffect());
                                                                    game.getSelf().getPoke3().setEffectDef(+game.getPlayer().getPoke3().getItem().getEffect());
                                                                    System.out.println("And reduce the enemies defence by " + game.getPlayer().getPoke3().getItem().getEffect() + ".");
                                                                    System.out.println("The item worked!");
                                                                }
                                                                else {
                                                                    System.out.println("And reduce the enemies defence by " + game.getPlayer().getPoke3().getItem().getEffect() + ".");
                                                                    System.out.println("The item failed to work.");
                                                                }
                                                            
                                                        }
                                                switch(i){
                                                    case 1:
                                                        if(game.getSelf().getPoke1().getType().equals("Electric") && game.getPlayer().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Water") && game.getPlayer().getPoke3().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Fire") && game.getPlayer().getPoke3().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Grass") && game.getPlayer().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke3().getType().equals("Electric") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Water") && game.getSelf().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Fire") && game.getSelf().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Grass") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        turn1atkdmg = itemDmg + game.getPlayer().getPoke3().getAtk() + game.getPlayer().getPoke3().getEffectDmg() - game.getSelf().getPoke1().getDef() - game.getSelf().getPoke1().getEffectDef();
                                                        turn1dmg = game.getSelf().getPoke1().getAtk() + game.getSelf().getPoke1().getEffectDmg() - game.getPlayer().getPoke3().getDef() - game.getPlayer().getPoke3().getEffectDef();
                                                        break;
                                                    case 2:
                                                        if(game.getSelf().getPoke2().getType().equals("Electric") && game.getPlayer().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Water") && game.getPlayer().getPoke3().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Fire") && game.getPlayer().getPoke3().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Grass") && game.getPlayer().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke3().getType().equals("Electric") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Water") && game.getSelf().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Fire") && game.getSelf().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Grass") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        turn2atkdmg = itemDmg +game.getPlayer().getPoke3().getAtk() + game.getPlayer().getPoke3().getEffectDmg() - game.getSelf().getPoke2().getDef() - game.getSelf().getPoke2().getEffectDef();
                                                        turn2dmg = game.getSelf().getPoke2().getAtk() + game.getSelf().getPoke2().getEffectDmg() - game.getPlayer().getPoke3().getDef() - game.getPlayer().getPoke3().getEffectDef();
                                                        break;
                                                    case 3:
                                                        if(game.getSelf().getPoke3().getType().equals("Electric") && game.getPlayer().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Water") && game.getPlayer().getPoke3().getType().equals("Fire")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Fire") && game.getPlayer().getPoke3().getType().equals("Grass")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke3().getType().equals("Grass") && game.getPlayer().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke3().getType().equals("Electric") && game.getSelf().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Water") && game.getSelf().getPoke3().getType().equals("Fire")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Fire") && game.getSelf().getPoke3().getType().equals("Grass")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Grass") && game.getSelf().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke3().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        turn3atkdmg = itemDmg +game.getPlayer().getPoke3().getAtk() + game.getPlayer().getPoke3().getEffectDmg() - game.getSelf().getPoke3().getDef() - game.getSelf().getPoke3().getEffectDef();
                                                        turn3dmg = game.getSelf().getPoke3().getAtk() + game.getSelf().getPoke3().getEffectDmg() - game.getPlayer().getPoke3().getDef() - game.getPlayer().getPoke3().getEffectDef();
                                                        break;
                                                    case 4:
                                                        turn4atkdmg = 0;
                                                        turn4dmg = 0;
                                                        switch(compuOption){
                                                            case 1:
                                                                if(game.getSelf().getPoke1().getType().equals("Electric") && game.getPlayer().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Water") && game.getPlayer().getPoke3().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Fire") && game.getPlayer().getPoke3().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke1().getType().equals("Grass") && game.getPlayer().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke3().getType().equals("Electric") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Water") && game.getSelf().getPoke1().getType().equals("Fire")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Fire") && game.getSelf().getPoke1().getType().equals("Grass")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Grass") && game.getSelf().getPoke1().getType().equals("Water")){
                                                            game.getSelf().getPoke1().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                                turn4atkdmg =itemDmg + game.getPlayer().getPoke3().getAtk() + game.getPlayer().getPoke3().getEffectDmg() - game.getSelf().getPoke1().getDef() - game.getSelf().getPoke1().getEffectDef();
                                                                turn4dmg = game.getSelf().getPoke1().getAtk() + game.getSelf().getPoke1().getEffectDmg() - game.getPlayer().getPoke3().getDef() - game.getPlayer().getPoke3().getEffectDef();
                                                                break;
                                                            case 2:
                                                                if(game.getSelf().getPoke2().getType().equals("Electric") && game.getPlayer().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Water") && game.getPlayer().getPoke3().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Fire") && game.getPlayer().getPoke3().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        else if(game.getSelf().getPoke2().getType().equals("Grass") && game.getPlayer().getPoke3().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(+20);
                                                            game.getPlayer().getPoke3().setEffectDmg(-10);
                                                        }
                                                        if(game.getPlayer().getPoke3().getType().equals("Electric") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Water") && game.getSelf().getPoke2().getType().equals("Fire")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Fire") && game.getSelf().getPoke2().getType().equals("Grass")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                        else if(game.getPlayer().getPoke3().getType().equals("Grass") && game.getSelf().getPoke2().getType().equals("Water")){
                                                            game.getSelf().getPoke2().setEffectDmg(-10);
                                                            game.getPlayer().getPoke3().setEffectDmg(+20);
                                                        }
                                                                turn4atkdmg = itemDmg +game.getPlayer().getPoke3().getAtk() + game.getPlayer().getPoke3().getEffectDmg() - game.getSelf().getPoke2().getDef() - game.getSelf().getPoke2().getEffectDef();
                                                                turn4dmg = game.getSelf().getPoke2().getAtk() + game.getSelf().getPoke2().getEffectDmg() - game.getPlayer().getPoke3().getDef() - game.getPlayer().getPoke3().getEffectDef();
                                                                break;
                                                            case 3:
                                                                turn4atkdmg = itemDmg + game.getPlayer().getPoke3().getAtk() + game.getPlayer().getPoke3().getEffectDmg() - game.getSelf().getPoke3().getDef() - game.getSelf().getPoke3().getEffectDef();
                                                                turn4dmg = game.getSelf().getPoke3().getAtk() + game.getSelf().getPoke3().getEffectDmg() - game.getPlayer().getPoke3().getDef() - game.getPlayer().getPoke3().getEffectDef();
                                                                break;
                                                        }
                                                        
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                        default:
                                            System.out.println("Invalid choice!");
                                            i -=1;
                                            break;
                                        }
                                    }
                                switch(i){
                                    case 1:
                                        if(turn1atkdmg < 0){
                                            turn1atkdmg = 0;
                                        }
                                        if(turn1dmg < 0){
                                            turn1dmg = 0;
                                        }
                                        System.out.println("Your attack dealt " + turn1atkdmg + " damage.");
                                        System.out.println("The enemy's attack dealt " + turn1dmg + " damage.");
                                        if(turn1atkdmg > turn1dmg){
                                            System.out.println("You won the turn!");
                                        }
                                        else if(turn1atkdmg < turn1dmg){
                                            System.out.println("You lost the turn!");
                                        }
                                        else{
                                            System.out.println("The turn was a tie!");
                                        }
                                        break;
                                    case 2:
                                        if(turn2atkdmg < 0){
                                            turn2atkdmg = 0;
                                        }
                                        if(turn2dmg < 0){
                                            turn2dmg = 0;
                                        }
                                        System.out.println("Your attack dealt " + turn2atkdmg + " damage.");
                                        System.out.println("The enemy's attack dealt " + turn2dmg + " damage.");
                                        if(turn2atkdmg > turn2dmg){
                                            System.out.println("You won the turn!");
                                        }
                                        else if(turn2atkdmg < turn2dmg){
                                            System.out.println("You lost the turn!");
                                        }
                                        else{
                                            System.out.println("The turn was a tie!");
                                        }
                                        break;
                                        
                                    case 3:
                                        if(turn3atkdmg < 0){
                                            turn3atkdmg = 0;
                                        }
                                        if(turn3dmg < 0){
                                            turn3dmg = 0;
                                        }
                                        System.out.println("Your attack dealt " + turn3atkdmg + " damage.");
                                        System.out.println("The enemy's attack dealt " + turn3dmg + " damage.");
                                        if(turn3atkdmg > turn3dmg){
                                            System.out.println("You won the turn!");
                                        }
                                        else if(turn3atkdmg < turn3dmg){
                                            System.out.println("You lost the turn!");
                                        }
                                        else{
                                            System.out.println("The turn was a tie!");
                                        }
                                        break;
                                        
                                    case 4:
                                        if(turn4atkdmg < 0){
                                            turn4atkdmg = 0;
                                        }
                                        if(turn4dmg < 0){
                                            turn4dmg = 0;
                                        }
                                        System.out.println("Your attack dealt " + turn4atkdmg + " damage.");
                                        System.out.println("The enemy's attack dealt " + turn4dmg + " damage.");
                                        if(turn4atkdmg > turn4dmg){
                                            System.out.println("You won the turn!");
                                        }
                                        else if(turn4atkdmg < turn4dmg){
                                            System.out.println("You lost the turn!");
                                        }
                                        else{
                                            System.out.println("The turn was a tie!");
                                        }
                                        break;
                                        
                                }
                                }
                            
                        i += 1;
                        }
                break;
                
             case "4":
    String pokeEdit = "";
    while(!pokeEdit.equals("4")){

        System.out.println("What pokemon do you wish to modify?");
        System.out.println("1. " + game.getPlayer().getPoke1().getName());
        System.out.println("2. " + game.getPlayer().getPoke2().getName());
        System.out.println("3. " + game.getPlayer().getPoke3().getName());
        System.out.println("4 - Exit");

        pokeEdit = keyboard.nextLine();

        if(!pokeEdit.equals("1") && !pokeEdit.equals("2") && !pokeEdit.equals("3") && !pokeEdit.equals("4")){
            System.out.println("Invalid choice!");
            return;
        }

        if(pokeEdit.equals("4")){
            break;
        }

        String idk = "";

        while(!idk.equals("3") && !idk.equals("1") && !idk.equals("2")){
            System.out.println("What do you wish to modify?");
            System.out.println("1. Name");
            System.out.println("2. Type");
            System.out.println("3. Exit");

            idk = keyboard.nextLine();

            if(!idk.equals("1") && !idk.equals("2") && !idk.equals("3")){
                System.out.println("Invalid choice!");
                return;
            }

            switch(pokeEdit){

                case "1":
                    switch(idk){

                        case "1":
                            System.out.println("Enter new name: ");
                            game.getPlayer().getPoke1().setName(keyboard.nextLine());
                            break;

                        case "2":
                            int newPokeType = 0;

                            while(newPokeType != 1 && newPokeType != 2 && newPokeType != 3 && newPokeType != 4){
                                System.out.println("What is the type of your Pokemon now?");
                                System.out.println("1 - Electric" + "\n" + "2 - Fire" + "\n" + "3 - Water" + "\n" + "4 - Grass");

                                newPokeType = keyboard.nextInt();
                                keyboard.nextLine();

                                if(newPokeType != 1 && newPokeType != 2 && newPokeType != 3 && newPokeType != 4){
                                    System.out.println("Invalid input");
                                }
                                else{
                                    switch(newPokeType){
                                        case 1:
                                            game.getPlayer().getPoke1().setType("Electric");
                                            break;
                                        case 2:
                                            game.getPlayer().getPoke1().setType("Fire");
                                            break;
                                        case 3:
                                            game.getPlayer().getPoke1().setType("Water");
                                            break;
                                        case 4:
                                            game.getPlayer().getPoke1().setType("Grass");
                                            break;
                                    }
                                }
                            }
                            break;
                    }
                    break;


                case "2":
                    switch(idk){

                        case "1":
                            System.out.println("Enter new name: ");
                            game.getPlayer().getPoke2().setName(keyboard.nextLine());
                            break;

                        case "2":
                            int newPokeType = 0;

                            while(newPokeType != 1 && newPokeType != 2 && newPokeType != 3 && newPokeType != 4){
                                System.out.println("What is the type of your Pokemon now?");
                                System.out.println("1 - Electric" + "\n" + "2 - Fire" + "\n" + "3 - Water" + "\n" + "4 - Grass");

                                newPokeType = keyboard.nextInt();
                                keyboard.nextLine();

                                if(newPokeType != 1 && newPokeType != 2 && newPokeType != 3 && newPokeType != 4){
                                    System.out.println("Invalid input");
                                }
                                else{
                                    switch(newPokeType){
                                        case 1:
                                            game.getPlayer().getPoke2().setType("Electric");
                                            break;
                                        case 2:
                                            game.getPlayer().getPoke2().setType("Fire");
                                            break;
                                        case 3:
                                            game.getPlayer().getPoke2().setType("Water");
                                            break;
                                        case 4:
                                            game.getPlayer().getPoke2().setType("Grass");
                                            break;
                                    }
                                }
                            }
                            break;
                    }
                    break;


                case "3":
                    switch(idk){

                        case "1":
                            System.out.println("Enter new name: ");
                            game.getPlayer().getPoke3().setName(keyboard.nextLine());
                            break;

                        case "2":
                            int newPokeType = 0;

                            while(newPokeType != 1 && newPokeType != 2 && newPokeType != 3 && newPokeType != 4){
                                System.out.println("What is the type of your Pokemon now?");
                                System.out.println("1 - Electric" + "\n" + "2 - Fire" + "\n" + "3 - Water" + "\n" + "4 - Grass");

                                newPokeType = keyboard.nextInt();
                                keyboard.nextLine();

                                if(newPokeType != 1 && newPokeType != 2 && newPokeType != 3 && newPokeType != 4){
                                    System.out.println("Invalid input");
                                }
                                else{
                                    switch(newPokeType){
                                        case 1:
                                            game.getPlayer().getPoke3().setType("Electric");
                                            break;
                                        case 2:
                                            game.getPlayer().getPoke3().setType("Fire");
                                            break;
                                        case 3:
                                            game.getPlayer().getPoke3().setType("Water");
                                            break;
                                        case 4:
                                            game.getPlayer().getPoke3().setType("Grass");
                                            break;
                                    }
                                }
                            }
                            break;
                    }
                    break;
            }
        }
    }
    break;
              case "5":
                String itemopt = "";
                while(!itemopt.equals("2")){
                    System.out.println("Do you wish to create an item?");
                    System.out.println("1 - Yes");
                    System.out.println("2 - No");
                    itemopt = keyboard.nextLine();
                    if(!itemopt.equals("1") && !itemopt.equals("2")){
                        System.out.println("Invalid choice!");
                        return;
                    }
                    else if(itemopt.equals("1")){
                        System.out.println("Enter the name of the item: ");
                        String itemName = keyboard.nextLine();
                        System.out.println("Enter the effect of the item: ");
                        String typeopt = "";
                        System.out.println("1 - +Atk" + "\n" + "2 - +Def" + "\n" + "3 - Dmg" + "\n" + "4 - -Atk" + "\n" + "5 - -Def");
                        typeopt = keyboard.nextLine();
                        String itemEffect = "";
                        while(!typeopt.equals("1") && !typeopt.equals("2") && !typeopt.equals("3") && !typeopt.equals("4") && !typeopt.equals("5")){
                            System.out.println("Invalid choice!");
                            return;
                        }
                        if (typeopt.equals("1")){
                            itemEffect = "+Atk";
                        }
                        else if(typeopt.equals("2")){
                            itemEffect = "+Def";
                        }
                        else if(typeopt.equals("3")){
                            itemEffect = "Dmg";
                        }
                        else if(typeopt.equals("4")){
                            itemEffect = "-Atk";
                        }
                        else if(typeopt.equals("5")){
                            itemEffect = "-Def";
                        }
                        System.out.println("The power will be generated randomly: ");
                        int itemValue = asatpramad.nextInt();
                        System.out.println("The effect chance will be generated randomly: ");
                        int itemChance = asatpramad.nextInt();
                        game.getIList().add(new Item(itemName, itemEffect, itemValue, itemChance));
                    }
                }
                break;
              case "6":
                System.out.println("Exiting game...");
                break;
                }
        
        }
    }
}
