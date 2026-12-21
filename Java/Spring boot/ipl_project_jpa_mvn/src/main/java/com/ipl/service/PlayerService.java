
package com.ipl.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ipl.entity.Player;
import com.ipl.repository.PlayerRepo;

@Service
public class PlayerService {

    @Autowired
    PlayerRepo playerRepo;

    // 1. Get all players
    public List<Player> getAllPlayers() {
        return playerRepo.findAll();
    }

    // 2. Get player by name
    public Player getPlayerByPname(String pname) {
        return playerRepo.findByPname(pname);
    }

    // 3. Get players by category
    public List<Player> getPlayersByCategory(String category) {
        return playerRepo.findByCategory(category);
    }

    // 4. Get players by runs
    public List<Player> getPlayersByRuns(int runs) {
        return playerRepo.findByRuns(runs);
    }

    // 5. Get players by catches
    public List<Player> getPlayersByCatches(int catches) {
        return playerRepo.findByCatches(catches);
    }

    // 6. Get players by wickets
    public List<Player> getPlayersByWickets(int wickets) {
        return playerRepo.findByWickets(wickets);
    }

    // 7. Get players with runs greater than
    public List<Player> getPlayersByMinimumRuns(int runs) {
        return playerRepo.findByRunsGreaterThan(runs);
    }

    // 8. Get players with runs less than
    public List<Player> getPlayersByMaximumRuns(int runs) {
        return playerRepo.findByRunsLessThan(runs);
    }

    // 9. Get players with wickets greater than
    public List<Player> getPlayersByMinimumWickets(int wickets) {
        return playerRepo.findByWicketsGreaterThan(wickets);
    }

    // 10. Get players with catches greater than
    public List<Player> getPlayersByMinimumCatches(int catches) {
        return playerRepo.findByCatchesGreaterThan(catches);
    }

    // 11. Get players by category and runs
    public List<Player> getPlayersByCategoryAndRuns(String category, int runs) {
        return playerRepo.findByCategoryAndRuns(category, runs);
    }

    // 12. Get players by category or runs
    public List<Player> getPlayersByCategoryOrRuns(String category, int runs) {
        return playerRepo.findByCategoryOrRuns(category, runs);
    }

    // 13. Search players by name
    public List<Player> searchPlayersByName(String pname) {
        return playerRepo.findByPnameContaining(pname);
    }

    // 14. Get players by runs range
    public List<Player> getPlayersByRunsRange(int min, int max) {
        return playerRepo.findByRunsBetween(min, max);
    }

    // 15. Get player with maximum runs
    public Player getPlayerMaximumRuns() {
        return playerRepo.findFirstByOrderByRunsDesc();
    }

    // 16. Get player with maximum wickets
    public Player getPlayerMaximumWickets() {
        return playerRepo.findFirstByOrderByWicketsDesc();
    }

    // 17. Get player with maximum catches
    public Player getPlayerMaximumCatches() {
        return playerRepo.findFirstByOrderByCatchesDesc();
    }

    // 18. Get top 5 players
    public List<Player> getTop5Players() {
        return playerRepo.findTop5ByOrderByRunsDesc();
    }

    // 19. Sort players by name
    public List<Player> getPlayersByNameAsc() {
        return playerRepo.findAllByOrderByPnameAsc();
    }

    // 20. Sort players by runs descending
    public List<Player> getPlayersByRunsDesc() {
        return playerRepo.findAllByOrderByRunsDesc();
    }

    // Extra: Category sorted by runs
    public List<Player> getPlayersByCategorySorted(String category) {
        return playerRepo.findByCategoryOrderByRunsDesc(category);
    }
}
