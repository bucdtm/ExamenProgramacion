package paqueteESports;

import java.util.Arrays;

public class Player {
    private String Nick;
    private int skillPoints;
    protected String[] trofeos;

    public Player(String nick, int skillPoints) {
        Nick = nick;
        this.skillPoints = skillPoints;
    }

    public String getNick() {
        return Nick;
    }

    public int getSkillPoints() {
        return skillPoints;
    }

    public String[] getTrofeos() {
        return trofeos;
    }
    public void addSkillPoints(int skillPoints){
        this.skillPoints = skillPoints;
    }

    @Override
    public String toString() {
        return "Player{" +
                "Nick='" + Nick + '\'' +
                ", skillPoints=" + skillPoints +
                ", trofeos=" + Arrays.toString(trofeos) +
                '}';
    }
}
