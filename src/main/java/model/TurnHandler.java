package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class TurnHandler {
    private Team team;
    private Boss boss;
    private List<Integer> routineBoss;
    private int turnNumber;

    public TurnHandler(Team team, Boss boss) {
        this.team = team;
        this.boss = boss;
        this.turnNumber = 1;
        this.routineBoss = new ArrayList<>();
        routineBoss.add(1);
        routineBoss.add(2);
        routineBoss.add(3);
        routineBoss.add(0);

    }

    public int getTurn() {
        return turnNumber;
    }

    public void setTurn(int turnNumber) {
        this.turnNumber = turnNumber;
    }

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    public Boss getBoss() {
        return boss;
    }

    public void setBoss(Boss boss) {
        this.boss = boss;
    }

    public List<Integer> getRoutineBoss() {
        return routineBoss;
    }

    public void setRoutineBoss(List<Integer> routineBoss) {
        this.routineBoss = routineBoss;
    }


    public String substituteDeadMonster(int switchIn)throws MonsterFaintedException{
        String turn = "{\"userMovePhase\":{ \"logPhase\":\" ";
        int old_active = team.getPositionActive();
        if(team.setActive(switchIn)){
            turn = turn + team.getMonsterByIndex(old_active).getNome() + " è stato sostituito da " + team.getActive().getNome() + "\",";
        }else{
            throw new MonsterFaintedException("Il mostro selezionato è Ko");
        }
        turn = turn + "\"MonsterMaxHp\": " +team.getActive().getMaxHp() + ",";
        turn = turn + "\"MonsterHp\": " +team.getActive().getHp() +"},";
        turn = turn + "\"MonsterIndex\" : " + team.getPositionActive() + "}";
        return turn;
    }

    public String doSwitch(int switchIn) throws MonsterFaintedException{
            turnNumber++;
        if(turnNumber%4 == 0){
            Collections.shuffle(routineBoss);
        }
        String turn = "{\"userMovePhase\":{ \"logPhase\":\" ";
        int old_active = team.getPositionActive();
            if(team.setActive(switchIn)){
                turn = turn + team.getMonsterByIndex(old_active).getNome() + " è stato sostituito da " + team.getActive().getNome() + "\",";
            }else{
                throw new MonsterFaintedException("Il mostro selezionato è Ko");
            }
        turn = turn + "\"MonsterMaxHp\": " +team.getActive().getMaxHp() + ", \"BossMaxHP\": " + boss.getMaxHp()+",";
        turn = turn + "\"MonsterHp\": " +team.getActive().getHp() + ", \"BossHP\": " + boss.getHp() + "},";

        //PHASE DI CHECK MORTI 1
        turn = turn + "\"DeathPhase1\" : { \"BattleState\" : ";
        if(team.getActive().getHp() <= 0){
            team.kill(team.getPositionActive());
            if (team.getAliveMember()<=0){
                turn = turn + "\"Lost\", \"Switch-in\" : false, \"logPhase\" : \"Hai perso...\"}";
            }else if (boss.getHp()<=0){
                turn = turn + "\"Win\", \"Switch-in\" : false, \"logPhase\" : \"Hai Vinto!\"}";
            }else{
                turn = turn + "\"OnGoing\", \"Switch-in\" : true, \"logPhase\" : \"" + team.getActive().getNome() +" è andato Ko, chi vuoi mandare in campo?\"}";
            }
        }else if (boss.getHp()<=0){
            turn = turn + "\"Win\", \"Switch-in\" : false, \"logPhase\" : \"Hai Vinto!\"}";
        } else{
            turn = turn +"\"OnGoing\", \"Switch-in\" : false, \"logPhase\" : \"</br> \"} ";
        }
        //FINE FASE CHECK MORTI

        //Fase Check Status
        HashMap<String, Boolean> statiPropri = team.getActive().getEffettiStato();
        turn = turn + ",\"CheckStatusPropri\" : { \"Potenziato\" :" + statiPropri.getOrDefault("Potenziato",false)
                + ",\"Depotenziato\" : " + statiPropri.getOrDefault("Depotenziato",false)
                + ",\"Benedetto\" : " + statiPropri.getOrDefault("Benedetto",false)
                + ",\"Avvelenato\" : " + statiPropri.getOrDefault("Avvelenato",false)
                + ",\"Resistente\" : " + statiPropri.getOrDefault("Resistente",false)
                + ",\"Debole\" : " + statiPropri.getOrDefault("Debole",false)
                + ",\"Protetto\" : " + statiPropri.getOrDefault("Protetto",false)
                + ",\"Medicato\" : " + statiPropri.getOrDefault("Medicato",false)
                + ",\"Bruciato\" : " + statiPropri.getOrDefault("Bruciato",false)
                + ",\"Preparato\" : " + statiPropri.getOrDefault("Preparato",false)
                + ",\"Pulito\" : " + statiPropri.getOrDefault("Pulito",false);
        // fine Check propri status
        //Fase Check Status
        HashMap<String, Boolean> statiBoss = boss.getEffettiStato();
        turn = turn + "},\"CheckStatusBoss\" : { \"Potenziato\" :" + statiBoss.getOrDefault("Potenziato",false)
                + ",\"Depotenziato\" : " + statiBoss.getOrDefault("Depotenziato",false)
                + ",\"Benedetto\" : " + statiBoss.getOrDefault("Benedetto",false)
                + ",\"Avvelenato\" : " + statiBoss.getOrDefault("Avvelenato",false)
                + ",\"Resistente\" : " + statiBoss.getOrDefault("Resistente",false)
                + ",\"Debole\" : " + statiBoss.getOrDefault("Debole",false)
                + ",\"Protetto\" : " + statiBoss.getOrDefault("Protetto",false)
                + ",\"Medicato\" : " + statiBoss.getOrDefault("Medicato",false)
                + ",\"Bruciato\" : " + statiBoss.getOrDefault("Bruciato",false)
                + ",\"Preparato\" : " + statiBoss.getOrDefault("Preparato",false)
                + ",\"Pulito\" : " + statiBoss.getOrDefault("Pulito",false);
        // fine Check boss status


        //Fase Check Status
        turn = turn + "},\"BossTurn\" : {";
        //FASE BOSS

        if(getTeam().getActive().getHp()>0 && boss.getHp()>0){
            turn = turn + "\"LogPhase\" : \"";
            Mossa move = boss.getMossaByIndex(routineBoss.get(turnNumber % 4));
            if (move.getTipo().equals("Damage")||move.getTipo().equals("Mixed")){
                turn = turn + boss.getNome() + move.getMessaggio() + team.getActive().getNome() + "\",";
            }else if(move.getTipo().equals("Heal")){
                turn = turn + boss.getNome() + move.getMessaggio() + "\",";
            }
            int damageToMonster = boss.usaMossa(routineBoss.get(turnNumber % 4),team.getActive());
            team.getActive().getDamage(damageToMonster);
            turn = turn + "\"MonsterMaxHp\": " +team.getActive().getMaxHp() + ", \"BossMaxHP\": " + boss.getMaxHp()+",";
            turn = turn + "\"MonsterHp\": " +team.getActive().getHp() + ", \"BossHP\": " + boss.getHp();
        }

        //PHASE DI CHECK MORTI 2
        turn = turn + "}, \"DeathPhase2\" : { \"BattleState\" : ";
        if(team.getActive().getHp() <= 0){
            team.kill(team.getPositionActive());
            if (team.getAliveMember()<=0){
                turn = turn + "\"Lost\", \"Switch-in\" : false, \"logPhase\" : \"Hai perso...\"}";
            }else if (boss.getHp()<=0){
                turn = turn + "\"Win\", \"Switch-in\" : false, \"logPhase\" : \"Hai Vinto!\"}";
            }else{
                turn = turn + "\"OnGoing\", \"Switch-in\" : true, \"logPhase\" : \"" + team.getActive().getNome() +" è andato Ko, chi vuoi mandare in campo?\"}";
            }
        }else if (boss.getHp()<=0){
            turn = turn + "\"Win\", \"Switch-in\" : false, \"logPhase\" : \"Hai Vinto!\"}";
        } else{
            turn = turn +"\"OnGoing\", \"Switch-in\" : false, \"logPhase\" : \"</br> \"} ";
        }
        //FINE FASE CHECK MORTI 2

        //Fase Check Status 2
        statiPropri = team.getActive().getEffettiStato();
        turn = turn + ",\"CheckStatusPropri2\" : { \"Potenziato\" :" + statiPropri.getOrDefault("Potenziato",false)
                + ",\"Depotenziato\" : " + statiPropri.getOrDefault("Depotenziato",false)
                + ",\"Benedetto\" : " + statiPropri.getOrDefault("Benedetto",false)
                + ",\"Avvelenato\" : " + statiPropri.getOrDefault("Avvelenato",false)
                + ",\"Resistente\" : " + statiPropri.getOrDefault("Resistente",false)
                + ",\"Debole\" : " + statiPropri.getOrDefault("Debole",false)
                + ",\"Protetto\" : " + statiPropri.getOrDefault("Protetto",false)
                + ",\"Medicato\" : " + statiPropri.getOrDefault("Medicato",false)
                + ",\"Bruciato\" : " + statiPropri.getOrDefault("Bruciato",false)
                + ",\"Preparato\" : " + statiPropri.getOrDefault("Preparato",false)
                + ",\"Pulito\" : " + statiPropri.getOrDefault("Pulito",false);
        // fine Check propri status
        //Fase Check Status
        statiBoss = boss.getEffettiStato();
        turn = turn + "},\"CheckStatusBoss2\" : { \"Potenziato\" :" + statiBoss.getOrDefault("Potenziato",false)
                + ",\"Depotenziato\" : " + statiBoss.getOrDefault("Depotenziato",false)
                + ",\"Benedetto\" : " + statiBoss.getOrDefault("Benedetto",false)
                + ",\"Avvelenato\" : " + statiBoss.getOrDefault("Avvelenato",false)
                + ",\"Resistente\" : " + statiBoss.getOrDefault("Resistente",false)
                + ",\"Debole\" : " + statiBoss.getOrDefault("Debole",false)
                + ",\"Protetto\" : " + statiBoss.getOrDefault("Protetto",false)
                + ",\"Medicato\" : " + statiBoss.getOrDefault("Medicato",false)
                + ",\"Bruciato\" : " + statiBoss.getOrDefault("Bruciato",false)
                + ",\"Preparato\" : " + statiBoss.getOrDefault("Preparato",false)
                + ",\"Pulito\" : " + statiBoss.getOrDefault("Pulito",false);
        // fine Check boss status


        //FASE END TURN
        turn = turn + "},\"EndTurn\" : {";
        if(team.getActive().getHp()>0 && boss.getHp()>0){
            turn = turn + "\"LogEndTurnMonster\" : \"";
            HashMap<String,Boolean> monsterStatus = team.getActive().getEffettiStato();
            if(monsterStatus.getOrDefault("Medicato",false)){
                turn = turn + team.getActive().getNome() + " si è curato!</br>";
            }
            if(monsterStatus.getOrDefault("Bruciato",false)){
                turn = turn + team.getActive().getNome() + " subisce danni dalla bruciatura!</br>";
            }
            if(monsterStatus.getOrDefault("Preparato",false)){
                turn = turn + team.getActive().getNome() + " diventa Potenziato!</br>";
            }
            if(monsterStatus.getOrDefault("Pulito",false)){
                turn = turn + team.getActive().getNome() + " perde ogni status!</br>";
            }
            team.getActive().endTurnActivated();
            turn = turn + "\", \"LogEndTurnBoss\" : \"";
            HashMap<String,Boolean> bossStatus = boss.getEffettiStato();
            if(bossStatus.getOrDefault("Medicato",false)){
                turn = turn + boss.getNome() + " si è curato!</br>";
            }
            if(bossStatus.getOrDefault("Bruciato",false)){
                turn = turn + boss.getNome() + " subisce danni dalla bruciatura!</br>";
            }
            if(bossStatus.getOrDefault("Preparato",false)){
                turn = turn + boss.getNome() + " diventa Potenziato!</br>";
            }
            if(bossStatus.getOrDefault("Pulito",false)){
                turn = turn + boss.getNome() + " perde ogni status!</br>";
            }
            boss.endTurnActivated();
            turn = turn + "\"";
        }
        //FASE END TURN
        //PHASE DI CHECK MORTI End
        turn = turn + "}, \"DeathPhaseEnd\" : { \"BattleState\" : ";
        if(team.getActive().getHp() <= 0){
            team.kill(team.getPositionActive());
            if (team.getAliveMember()<=0){
                turn = turn + "\"Lost\", \"Switch-in\" : false, \"logPhase\" : \"Hai perso...\"}";
            }else if (boss.getHp()<=0){
                turn = turn + "\"Win\", \"Switch-in\" : false, \"logPhase\" : \"Hai Vinto!\"}";
            }else{
                turn = turn + "\"OnGoing\", \"Switch-in\" : true, \"logPhase\" : \"" + team.getActive().getNome() +" è andato Ko, chi vuoi mandare in campo?\"}";
            }
        }else if (boss.getHp()<=0){
            turn = turn + "\"Win\", \"Switch-in\" : false, \"logPhase\" : \"Hai Vinto!\"}";
        } else{
            turn = turn +"\"OnGoing\", \"Switch-in\" : false, \"logPhase\" : \"</br> \"} ";
        }
        //FINE FASE CHECK MORTI 2

        //Fase Check Status
        statiPropri = team.getActive().getEffettiStato();
        turn = turn + ",\"CheckStatusPropri3\" : { \"Potenziato\" :" + statiPropri.getOrDefault("Potenziato",false)
                + ",\"Depotenziato\" : " + statiPropri.getOrDefault("Depotenziato",false)
                + ",\"Benedetto\" : " + statiPropri.getOrDefault("Benedetto",false)
                + ",\"Avvelenato\" : " + statiPropri.getOrDefault("Avvelenato",false)
                + ",\"Resistente\" : " + statiPropri.getOrDefault("Resistente",false)
                + ",\"Debole\" : " + statiPropri.getOrDefault("Debole",false)
                + ",\"Protetto\" : " + statiPropri.getOrDefault("Protetto",false)
                + ",\"Medicato\" : " + statiPropri.getOrDefault("Medicato",false)
                + ",\"Bruciato\" : " + statiPropri.getOrDefault("Bruciato",false)
                + ",\"Preparato\" : " + statiPropri.getOrDefault("Preparato",false)
                + ",\"Pulito\" : " + statiPropri.getOrDefault("Pulito",false);
        // fine Check propri status
        //Fase Check Status
        statiBoss = boss.getEffettiStato();
        turn = turn + "},\"CheckStatusBoss3\" : { \"Potenziato\" :" + statiBoss.getOrDefault("Potenziato",false)
                + ",\"Depotenziato\" : " + statiBoss.getOrDefault("Depotenziato",false)
                + ",\"Benedetto\" : " + statiBoss.getOrDefault("Benedetto",false)
                + ",\"Avvelenato\" : " + statiBoss.getOrDefault("Avvelenato",false)
                + ",\"Resistente\" : " + statiBoss.getOrDefault("Resistente",false)
                + ",\"Debole\" : " + statiBoss.getOrDefault("Debole",false)
                + ",\"Protetto\" : " + statiBoss.getOrDefault("Protetto",false)
                + ",\"Medicato\" : " + statiBoss.getOrDefault("Medicato",false)
                + ",\"Bruciato\" : " + statiBoss.getOrDefault("Bruciato",false)
                + ",\"Preparato\" : " + statiBoss.getOrDefault("Preparato",false)
                + ",\"Pulito\" : " + statiBoss.getOrDefault("Pulito",false) + "}";
        // fine Check boss status


        return turn +"}";
    }

    public String doTurn(int userMoveIN) throws MonsterFaintedException{
        int userMove = userMoveIN%team.getActive().getMosse().size();
        turnNumber++;
        if(turnNumber%4 == 0){
            Collections.shuffle(routineBoss);
        }
        if(!team.getActive().isAlive()){
            throw new MonsterFaintedException("Selezionare un nuovo mostro attivo!");
        }
        String turn = "{\"userMovePhase\":{ \"logPhase\":\" ";
        Mossa move = team.getActive().getMossaByIndex(userMove);
        if (move.getTipo().equals("Damage")||move.getTipo().equals("Mixed")){
            turn = turn + team.getActive().getNome() +" "+ move.getMessaggio()+" "+ boss.getNome() + "\",";
        }else if(move.getTipo().equals("Heal")){
            turn = turn + team.getActive().getNome() +" "+ move.getMessaggio() + "\",";
        }
        int damageToBoss = team.getActive().usaMossa(userMove,boss);
        boss.getDamage(damageToBoss);
        turn = turn + "\"MonsterMaxHp\": " +team.getActive().getMaxHp() + ", \"BossMaxHP\": " + boss.getMaxHp()+",";
        turn = turn + "\"MonsterHp\": " +team.getActive().getHp() + ", \"BossHP\": " + boss.getHp() + "},";

       //PHASE DI CHECK MORTI 1
        turn = turn + "\"DeathPhase1\" : { \"BattleState\" : ";
        if(team.getActive().getHp() <= 0){
            team.kill(team.getPositionActive());
            if (team.getAliveMember()<=0){
                turn = turn + "\"Lost\", \"Switch-in\" : false, \"logPhase\" : \"Hai perso...\"}";
            }else if (boss.getHp()<=0){
                turn = turn + "\"Win\", \"Switch-in\" : false, \"logPhase\" : \"Hai Vinto!\"}";
            }else{
                turn = turn + "\"OnGoing\", \"Switch-in\" : true, \"logPhase\" : \"" + team.getActive().getNome() +" è andato Ko, chi vuoi mandare in campo?\"}";
            }
        }else if (boss.getHp()<=0){
            turn = turn + "\"Win\", \"Switch-in\" : false, \"logPhase\" : \"Hai Vinto!\"}";
        } else{
            turn = turn +"\"OnGoing\", \"Switch-in\" : false, \"logPhase\" : \" </br>\"} ";
        }
        //FINE FASE CHECK MORTI

        //Fase Check Status
        HashMap<String, Boolean> statiPropri = team.getActive().getEffettiStato();
        turn = turn + ",\"CheckStatusPropri\" : { \"Potenziato\" :" + statiPropri.getOrDefault("Potenziato",false)
                + ",\"Depotenziato\" : " + statiPropri.getOrDefault("Depotenziato",false)
                + ",\"Benedetto\" : " + statiPropri.getOrDefault("Benedetto",false)
                + ",\"Avvelenato\" : " + statiPropri.getOrDefault("Avvelenato",false)
                + ",\"Resistente\" : " + statiPropri.getOrDefault("Resistente",false)
                + ",\"Debole\" : " + statiPropri.getOrDefault("Debole",false)
                + ",\"Protetto\" : " + statiPropri.getOrDefault("Protetto",false)
                + ",\"Medicato\" : " + statiPropri.getOrDefault("Medicato",false)
                + ",\"Bruciato\" : " + statiPropri.getOrDefault("Bruciato",false)
                + ",\"Preparato\" : " + statiPropri.getOrDefault("Preparato",false)
                + ",\"Pulito\" : " + statiPropri.getOrDefault("Pulito",false);
            // fine Check propri status
        //Fase Check Status
        HashMap<String, Boolean> statiBoss = boss.getEffettiStato();
        turn = turn + "},\"CheckStatusBoss\" : { \"Potenziato\" :" + statiBoss.getOrDefault("Potenziato",false)
                + ",\"Depotenziato\" : " + statiBoss.getOrDefault("Depotenziato",false)
                + ",\"Benedetto\" : " + statiBoss.getOrDefault("Benedetto",false)
                + ",\"Avvelenato\" : " + statiBoss.getOrDefault("Avvelenato",false)
                + ",\"Resistente\" : " + statiBoss.getOrDefault("Resistente",false)
                + ",\"Debole\" : " + statiBoss.getOrDefault("Debole",false)
                + ",\"Protetto\" : " + statiBoss.getOrDefault("Protetto",false)
                + ",\"Medicato\" : " + statiBoss.getOrDefault("Medicato",false)
                + ",\"Bruciato\" : " + statiBoss.getOrDefault("Bruciato",false)
                + ",\"Preparato\" : " + statiBoss.getOrDefault("Preparato",false)
                + ",\"Pulito\" : " + statiBoss.getOrDefault("Pulito",false);
        // fine Check boss status


        //Fase Check Status
        turn = turn + "},\"BossTurn\" : {";
        //FASE BOSS

    if(getTeam().getActive().getHp()>0 && boss.getHp()>0){
        turn = turn + "\"LogPhase\" : \"";

        move = boss.getMossaByIndex(routineBoss.get(turnNumber % 4));
        if (move.getTipo().equals("Damage")||move.getTipo().equals("Mixed")){
            turn = turn + boss.getNome() +" "+ move.getMessaggio() +" "+ team.getActive().getNome() + "\",";
        }else if(move.getTipo().equals("Heal")){
            turn = turn + boss.getNome() +" "+ move.getMessaggio() + "\",";
        }
        int damageToMonster = boss.usaMossa(routineBoss.get(turnNumber % 4),team.getActive());
        team.getActive().getDamage(damageToMonster);
        turn = turn + "\"MonsterMaxHp\": " +team.getActive().getMaxHp() + ", \"BossMaxHP\": " + boss.getMaxHp()+",";
        turn = turn + "\"MonsterHp\": " +team.getActive().getHp() + ", \"BossHP\": " + boss.getHp();
    }

        //PHASE DI CHECK MORTI 2
        turn = turn + "}, \"DeathPhase2\" : { \"BattleState\" : ";
        if(team.getActive().getHp() <= 0){
            team.kill(team.getPositionActive());
            if (team.getAliveMember()<=0){
                turn = turn + "\"Lost\", \"Switch-in\" : false, \"logPhase\" : \"Hai perso...\"}";
            }else if (boss.getHp()<=0){
                turn = turn + "\"Win\", \"Switch-in\" : false, \"logPhase\" : \"Hai Vinto!\"}";
            }else{
                turn = turn + "\"OnGoing\", \"Switch-in\" : true, \"logPhase\" : \"" + team.getActive().getNome() +" è andato Ko, chi vuoi mandare in campo?\"}";
            }
        }else if (boss.getHp()<=0){
            turn = turn + "\"Win\", \"Switch-in\" : false, \"logPhase\" : \"Hai Vinto!\"}";
        } else{
            turn = turn +"\"OnGoing\", \"Switch-in\" : false, \"logPhase\" : \"</br> \"} ";
        }
        //FINE FASE CHECK MORTI 2

        //Fase Check Status 2
        statiPropri = team.getActive().getEffettiStato();
        turn = turn + ",\"CheckStatusPropri2\" : { \"Potenziato\" :" + statiPropri.getOrDefault("Potenziato",false)
                + ",\"Depotenziato\" : " + statiPropri.getOrDefault("Depotenziato",false)
                + ",\"Benedetto\" : " + statiPropri.getOrDefault("Benedetto",false)
                + ",\"Avvelenato\" : " + statiPropri.getOrDefault("Avvelenato",false)
                + ",\"Resistente\" : " + statiPropri.getOrDefault("Resistente",false)
                + ",\"Debole\" : " + statiPropri.getOrDefault("Debole",false)
                + ",\"Protetto\" : " + statiPropri.getOrDefault("Protetto",false)
                + ",\"Medicato\" : " + statiPropri.getOrDefault("Medicato",false)
                + ",\"Bruciato\" : " + statiPropri.getOrDefault("Bruciato",false)
                + ",\"Preparato\" : " + statiPropri.getOrDefault("Preparato",false)
                + ",\"Pulito\" : " + statiPropri.getOrDefault("Pulito",false);
        // fine Check propri status
        //Fase Check Status
        statiBoss = boss.getEffettiStato();
        turn = turn + "},\"CheckStatusBoss2\" : { \"Potenziato\" :" + statiBoss.getOrDefault("Potenziato",false)
                + ",\"Depotenziato\" : " + statiBoss.getOrDefault("Depotenziato",false)
                + ",\"Benedetto\" : " + statiBoss.getOrDefault("Benedetto",false)
                + ",\"Avvelenato\" : " + statiBoss.getOrDefault("Avvelenato",false)
                + ",\"Resistente\" : " + statiBoss.getOrDefault("Resistente",false)
                + ",\"Debole\" : " + statiBoss.getOrDefault("Debole",false)
                + ",\"Protetto\" : " + statiBoss.getOrDefault("Protetto",false)
                + ",\"Medicato\" : " + statiBoss.getOrDefault("Medicato",false)
                + ",\"Bruciato\" : " + statiBoss.getOrDefault("Bruciato",false)
                + ",\"Preparato\" : " + statiBoss.getOrDefault("Preparato",false)
                + ",\"Pulito\" : " + statiBoss.getOrDefault("Pulito",false);
        // fine Check boss status


        //FASE END TURN
        turn = turn + "},\"EndTurn\" : {";
        if(team.getActive().getHp()>0 && boss.getHp()>0){
turn = turn + "\"LogEndTurnMonster\" : \"";
            HashMap<String,Boolean> monsterStatus = team.getActive().getEffettiStato();
            if(monsterStatus.getOrDefault("Medicato",false)){
                turn = turn + team.getActive().getNome() + " si è curato!</br>";
            }
            if(monsterStatus.getOrDefault("Bruciato",false)){
                turn = turn + team.getActive().getNome() + " subisce danni dalla bruciatura!</br>";
            }
            if(monsterStatus.getOrDefault("Preparato",false)){
                turn = turn + team.getActive().getNome() + " diventa Potenziato!</br>";
            }
            if(monsterStatus.getOrDefault("Pulito",false)){
                turn = turn + team.getActive().getNome() + " perde ogni status!</br>";
            }
            team.getActive().endTurnActivated();
            turn = turn + "\", \"LogEndTurnBoss\" : \"";
            HashMap<String,Boolean> bossStatus = boss.getEffettiStato();
            if(bossStatus.getOrDefault("Medicato",false)){
                turn = turn + boss.getNome() + " si è curato!</br>";
            }
            if(bossStatus.getOrDefault("Bruciato",false)){
                turn = turn + boss.getNome() + " subisce danni dalla bruciatura!</br>";
            }
            if(bossStatus.getOrDefault("Preparato",false)){
                turn = turn + boss.getNome() + " diventa Potenziato!</br>";
            }
            if(bossStatus.getOrDefault("Pulito",false)){
                turn = turn + boss.getNome() + " perde ogni status!</br>";
            }
            boss.endTurnActivated();
            turn = turn + "\"";
        }
        //FASE END TURN
        //PHASE DI CHECK MORTI End
        turn = turn + "}, \"DeathPhaseEnd\" : { \"BattleState\" : ";
        if(team.getActive().getHp() <= 0){
            team.kill(team.getPositionActive());
            if (team.getAliveMember()<=0){
                turn = turn + "\"Lost\", \"Switch-in\" : false, \"logPhase\" : \"Hai perso...\"}";
            }else if (boss.getHp()<=0){
                turn = turn + "\"Win\", \"Switch-in\" : false, \"logPhase\" : \"Hai Vinto!\"}";
            }else{
                turn = turn + "\"OnGoing\", \"Switch-in\" : true, \"logPhase\" : \"" + team.getActive().getNome() +" è andato Ko, chi vuoi mandare in campo?\"}";
            }
        }else if (boss.getHp()<=0){
            turn = turn + "\"Win\", \"Switch-in\" : false, \"logPhase\" : \"Hai Vinto!\"}";
        } else{
            turn = turn +"\"OnGoing\", \"Switch-in\" : false, \"logPhase\" : \"</br> \"} ";
        }
        //FINE FASE CHECK MORTI 2

        //Fase Check Status
        statiPropri = team.getActive().getEffettiStato();
        turn = turn + ",\"CheckStatusPropri3\" : { \"Potenziato\" :" + statiPropri.getOrDefault("Potenziato",false)
                + ",\"Depotenziato\" : " + statiPropri.getOrDefault("Depotenziato",false)
                + ",\"Benedetto\" : " + statiPropri.getOrDefault("Benedetto",false)
                + ",\"Avvelenato\" : " + statiPropri.getOrDefault("Avvelenato",false)
                + ",\"Resistente\" : " + statiPropri.getOrDefault("Resistente",false)
                + ",\"Debole\" : " + statiPropri.getOrDefault("Debole",false)
                + ",\"Protetto\" : " + statiPropri.getOrDefault("Protetto",false)
                + ",\"Medicato\" : " + statiPropri.getOrDefault("Medicato",false)
                + ",\"Bruciato\" : " + statiPropri.getOrDefault("Bruciato",false)
                + ",\"Preparato\" : " + statiPropri.getOrDefault("Preparato",false)
                + ",\"Pulito\" : " + statiPropri.getOrDefault("Pulito",false);
        // fine Check propri status
        //Fase Check Status
        statiBoss = boss.getEffettiStato();
        turn = turn + "},\"CheckStatusBoss3\" : { \"Potenziato\" :" + statiBoss.getOrDefault("Potenziato",false)
                + ",\"Depotenziato\" : " + statiBoss.getOrDefault("Depotenziato",false)
                + ",\"Benedetto\" : " + statiBoss.getOrDefault("Benedetto",false)
                + ",\"Avvelenato\" : " + statiBoss.getOrDefault("Avvelenato",false)
                + ",\"Resistente\" : " + statiBoss.getOrDefault("Resistente",false)
                + ",\"Debole\" : " + statiBoss.getOrDefault("Debole",false)
                + ",\"Protetto\" : " + statiBoss.getOrDefault("Protetto",false)
                + ",\"Medicato\" : " + statiBoss.getOrDefault("Medicato",false)
                + ",\"Bruciato\" : " + statiBoss.getOrDefault("Bruciato",false)
                + ",\"Preparato\" : " + statiBoss.getOrDefault("Preparato",false)
                + ",\"Pulito\" : " + statiBoss.getOrDefault("Pulito",false) + "}";
        // fine Check boss status


        return turn +"}";
    }
}
