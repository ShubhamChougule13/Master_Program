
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

    // 1. Get all players
    @GetMapping("/players")
    public List<Player> getAllPlayers() {
        return playerService.getAllPlayers();
    }

    // 2. Get player by name
    @GetMapping("/player/name/{pname}")
    public Player getPlayerByPname(@PathVariable String pname) {
        return playerService.getPlayerByPname(pname);
    }

    // 3. Get players by category
    @GetMapping("/players/category/{category}")
    public List<Player> getPlayersByCategory(@PathVariable String category) {
        return playerService.getPlayersByCategory(category);
    }

    // 4. Get players by runs
    @GetMapping("/players/runs/{runs}")
    public List<Player> getPlayersByRuns(@PathVariable int runs) {
        return playerService.getPlayersByRuns(runs);
    }

    // 5. Get players by catches
    @GetMapping("/players/catches/{catches}")
    public List<Player> getPlayersByCatches(@PathVariable int catches) {
        return playerService.getPlayersByCatches(catches);
    }

    // 6. Get players by wickets
    @GetMapping("/players/wickets/{wickets}")
    public List<Player> getPlayersByWickets(@PathVariable int wickets) {
        return playerService.getPlayersByWickets(wickets);
    }

    // 7. Get players with runs greater than
    @GetMapping("/players/runs-greater/{runs}")
    public List<Player> getPlayersByMinimumRuns(@PathVariable int runs) {
        return playerService.getPlayersByMinimumRuns(runs);
    }

    // 8. Get players with runs less than
    @GetMapping("/players/runs-less/{runs}")
    public List<Player> getPlayersByMaximumRuns(@PathVariable int runs) {
        return playerService.getPlayersByMaximumRuns(runs);
    }

    // 9. Get players with wickets greater than
    @GetMapping("/players/wickets-greater/{wickets}")
    public List<Player> getPlayersByMinimumWickets(@PathVariable int wickets) {
        return playerService.getPlayersByMinimumWickets(wickets);
    }

    // 10. Get players with catches greater than
    @GetMapping("/players/catches-greater/{catches}")
    public List<Player> getPlayersByMinimumCatches(@PathVariable int catches) {
        return playerService.getPlayersByMinimumCatches(catches);
    }

    // 11. Get players by category and runs
    @GetMapping("/players/category/{category}/runs/{runs}")
    public List<Player> getPlayersByCategoryAndRuns(
            @PathVariable String category, @PathVariable int runs) {
        return playerService.getPlayersByCategoryAndRuns(category, runs);
    }

    // 12. Get players by category or runs
    @GetMapping("/players/category-or-runs/{category}/{runs}")
    public List<Player> getPlayersByCategoryOrRuns(
            @PathVariable String category, @PathVariable int runs) {
        return playerService.getPlayersByCategoryOrRuns(category, runs);
    }

    // 13. Search players by name
    @GetMapping("/players/search/{pname}")
    public List<Player> searchPlayersByName(@PathVariable String pname) {
        return playerService.searchPlayersByName(pname);
    }

    // 14. Get players within runs range
    @GetMapping("/players/runs-range/{min}/{max}")
    public List<Player> getPlayersByRunsRange(
            @PathVariable int min, @PathVariable int max) {
        return playerService.getPlayersByRunsRange(min, max);
    }

    // 15. Get player with maximum runs
    @GetMapping("/players/maximum-runs")
    public Player getPlayerMaximumRuns() {
        return playerService.getPlayerMaximumRuns();
    }

    // 16. Get player with maximum wickets
    @GetMapping("/players/maximum-wickets")
    public Player getPlayerMaximumWickets() {
        return playerService.getPlayerMaximumWickets();
    }

    // 17. Get player with maximum catches
    @GetMapping("/players/maximum-catches")
    public Player getPlayerMaximumCatches() {
        return playerService.getPlayerMaximumCatches();
    }

    // 18. Get top 5 players by runs
    @GetMapping("/players/top5")
    public List<Player> getTop5Players() {
        return playerService.getTop5Players();
    }

    // 19. Sort players by name ascending
    @GetMapping("/players/sort-name")
    public List<Player> getPlayersByNameAsc() {
        return playerService.getPlayersByNameAsc();
    }

    // 20. Sort players by runs descending
    @GetMapping("/players/sort-runs")
    public List<Player> getPlayersByRunsDesc() {
        return playerService.getPlayersByRunsDesc();
    }

    // Extra: Category sorted by runs
    @GetMapping("/players/category-sort-runs/{category}")
    public List<Player> getPlayersByCategorySorted(@PathVariable String category) {
        return playerService.getPlayersByCategorySorted(category);
    }
}
