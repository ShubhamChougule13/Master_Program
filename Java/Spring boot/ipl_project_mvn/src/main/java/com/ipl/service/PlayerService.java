
package com.ipl.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ipl.entity.Player;
import com.ipl.repository.PlayerRepo;

@Service
public class PlayerService {

    @Autowired
    PlayerRepo playerRepo;

    public List<Player> getAllPlayers() {

        return playerRepo.findAll();
    }
    
    public List<Player> getAllBatsmen() {

        List<Player> players = playerRepo.findAll();
        List<Player> result = new ArrayList<>();

        for (Player p : players) {

            if (p.getCategory().equalsIgnoreCase("Batsman")) {
                result.add(p);
            }
        }

        return result;
    }
    
    
    // Get all bowlers
    public List<Player> getAllBowlers() {

        List<Player> players = playerRepo.findAll();
        List<Player> result = new ArrayList<>();

        for (Player p : players) {

            if (p.getCategory().equalsIgnoreCase("Bowler")) {
                result.add(p);
            }
        }

        return result;
    }
    
    // 4. Get player by ID
    public Player getPlayerById(int id) {
        return playerRepo.findById(id).orElse(null);
    }
    
    
    //5. most runs
    public Player getMostRunsPlayer() {

        List<Player> players = playerRepo.findAll();

        Player maxPlayer = null;

        for (Player p : players) {
            if (maxPlayer == null || p.getRuns() > maxPlayer.getRuns()) {
                maxPlayer = p;
            }
        }
        return maxPlayer;
    }

   
    // 6. Get player with maximum wickets
    public Player getMaximumWicketsPlayer() {

        List<Player> players = playerRepo.findAll();

        Player maxPlayer = null;

        for (Player p : players) {
            if (maxPlayer == null || p.getWickets() > maxPlayer.getWickets()) {
                maxPlayer = p;
            }
        }
        return maxPlayer;
    }
    
    
    // 7. Get top 5 players based on runs
    public List<Player> getTop5Players() {

        List<Player> players = playerRepo.findAll();

        Collections.sort(players,
            Comparator.comparingInt(Player::getRuns).reversed());

        List<Player> result = new ArrayList<>();

        for (int i = 0; i < players.size() && i < 5; i++) {
            result.add(players.get(i));
        }
        return result;
    }
    
    // 8. Sort players by name ascending
    public List<Player> getPlayersByName() {

        List<Player> players = playerRepo.findAll();

        Collections.sort(players,
            Comparator.comparing(Player::getPname,
                Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)));

        return players;
    }
   
    

    // 9. Sort players by runs descending
    public List<Player> getPlayersByRuns() {

        List<Player> players = playerRepo.findAll();

        Collections.sort(players,
            Comparator.comparingInt(Player::getRuns).reversed());

        return players;
    }
    
    // 10. Get all wicketkeepers
    public List<Player> getAllWicketkeepers() {

        List<Player> players = playerRepo.findAll();
        List<Player> result = new ArrayList<>();

        for (Player p : players) {
            if (p.getCategory() != null &&
                p.getCategory().equalsIgnoreCase("Wicketkeeper")) {
                result.add(p);
            }
        }

        return result;
    }
    
    // 11. Get player with maximum catches
    public Player getMaximumCatchesPlayer() {

        List<Player> players = playerRepo.findAll();

        Player maxPlayer = null;

        for (Player p : players) {
            if (maxPlayer == null ||
                p.getCatches() > maxPlayer.getCatches()) {
                maxPlayer = p;
            }
        }

        return maxPlayer;
    }

}
