
package com.ipl;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Column;

@Entity
@Table(name = "player")
public class Player {

    @Id
    @Column(name = "pid")
    private int pid;

    @Column(name = "name")
    private String name;

    @Column(name = "team_name")
    private String teamName;

    @Column(name = "category")
    private String category;

    @Column(name = "score")
    private int score;

    @Column(name = "catches")
    private int catches;

    @Column(name = "wickets")
    private int wickets;

    
    public Player() {
    }

    
    public Player(int pid, String name, String teamName,
                  String category, int score,
                  int catches, int wickets) {

        this.pid = pid;
        this.name = name;
        this.teamName = teamName;
        this.category = category;
        this.score = score;
        this.catches = catches;
        this.wickets = wickets;
    }

 

    public int getPid() {
        return pid;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getCatches() {
        return catches;
    }

    public void setCatches(int catches) {
        this.catches = catches;
    }

    public int getWickets() {
        return wickets;
    }

    public void setWickets(int wickets) {
        this.wickets = wickets;
    }

    
    @Override
    public String toString() {
        return "Player [pid=" + pid
                + ", name=" + name
                + ", teamName=" + teamName
                + ", category=" + category
                + ", score=" + score
                + ", catches=" + catches
                + ", wickets=" + wickets + "]";
    }
}
