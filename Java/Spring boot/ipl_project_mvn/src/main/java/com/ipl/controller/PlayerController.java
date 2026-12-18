
package com.ipl.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.ipl.entity.Player;
import com.ipl.service.PlayerService;

@RestController
public class PlayerController {

    @Autowired
    PlayerService playerService;

    @GetMapping("/players")
    public List<Player> getAllPlayers() {

        List<Player> playerList = playerService.getAllPlayers();

        return playerList;
    }
    
    // 2. Get all batsmen
    @GetMapping("/players/batsmen")
    public List<Player> getAllBatsmen() {
        return playerService.getAllBatsmen();
    }
    
    // 3. Get all bowlers
    @GetMapping("/players/bowlers")
    public List<Player> getAllBowlers() {
        return playerService.getAllBowlers();
    }

    
 // 4. Get player by ID
    @GetMapping("/player/{id}")
    public Player getPlayerById(@PathVariable int id) {
        return playerService.getPlayerById(id);
    }
    
 // 5. Player with highest runs
    @GetMapping("/players/most-runs")
    public Player getMostRunsPlayer() {
        return playerService.getMostRunsPlayer();
    }

    
 // 6. Player with maximum wickets
    @GetMapping("/players/max-wickets")
    public Player getMaximumWicketsPlayer() {
        return playerService.getMaximumWicketsPlayer();
    }

    
    @GetMapping("/players/top5")
    public List<Player> getTop5Players() {
        return playerService.getTop5Players();
    }

    
    // 8. Players sorted by name
    @GetMapping("/players/sort-by-name")
    public List<Player> getPlayersByName() {
        return playerService.getPlayersByName();
    }

    
 // 9. Players sorted by runs
    @GetMapping("/players/sort-by-runs")
    public List<Player> getPlayersByRuns() {
        return playerService.getPlayersByRuns();
    }
    
    
    // 10. Get all wicketkeepers
    @GetMapping("/players/wicketkeepers")
    public List<Player> getAllWicketkeepers() {
        return playerService.getAllWicketkeepers();
    }
    
    @GetMapping("/players/maximum-catches")
    public Player getMaximumCatchesPlayer() {
        return playerService.getMaximumCatchesPlayer();
    }
    

}
