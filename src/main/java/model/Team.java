package model;

import java.util.ArrayList;
import java.util.List;

public class Team {
    private List<Monster> party;
    private int totalMember;
    private int aliveMember;
    private Monster active;
    private int posActive;


    public Team() {
        party = new ArrayList<>();
        totalMember = 0;
        aliveMember = 0;
        active = null;
        posActive = 0;
    }

    public Monster getMonsterByIndex(int index){
        if(party.get(index)!= null){
            return party.get(index);
        }else{
            return null;
        }
    }

    public Monster getActive() {
        return active;
    }
    public int getPositionActive(){
        return posActive;
    }

    public boolean setActive(int active) {
        if(totalMember>=1 && party.get(active)!=null && party.get(active).isAlive()){
            this.active = party.get(active);
            posActive = active;
            return true;
        }else{
            return false;
        }
    }

    public boolean addToParty(Monster monster){
        if(totalMember<3){
            party.add(monster);
            totalMember++;
            if(totalMember==1){
                active = monster;
                posActive = 0;
            }
            aliveMember++;
            return true;
        }else{
            return false;
        }
    }
    public boolean removeFromParty(Monster monster){
        if(party.contains(monster)){
            party.remove(monster);
            this.setActive(0);
            totalMember--;
            aliveMember--;
            return true;
        }else{
            return false;
        }
    }
    public boolean kill(int pos){
        Monster m = party.get(pos);
        if(m.isAlive()){
            m.setAlive(false);
            aliveMember--;
            return true;
        }else{
            return false;
        }

    }

    public List<Monster> getParty() {
        return party;
    }

    public void setParty(List<Monster> party) {
        this.party = party;
    }

    public int getTotalMember() {
        return totalMember;
    }

    public void setTotalMember(int totalMember) {
        this.totalMember = totalMember;
    }

    public int getAliveMember() {
        return aliveMember;
    }

    public void setAliveMember(int aliveMember) {
        this.aliveMember = aliveMember;
    }
}
