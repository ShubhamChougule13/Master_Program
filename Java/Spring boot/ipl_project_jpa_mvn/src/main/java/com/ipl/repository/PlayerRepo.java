
package com.ipl.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ipl.entity.Player;

@Repository
public interface PlayerRepo extends JpaRepository<Player, Integer> {

    // 1. Find player by name
	   Player findByPname(String pname);

    // 2. Find players by category
    List<Player> findByCategory(String category);

    // 3. Find players by runs
    List<Player> findByRuns(int runs);

    // 4. Find players by catches
    List<Player> findByCatches(int catches);

    // 5. Find players by wickets
    List<Player> findByWickets(int wickets);

    // 6. Find players with runs greater than given value
    List<Player> findByRunsGreaterThan(int runs);

    // 7. Find players with runs less than given value
    List<Player> findByRunsLessThan(int runs);

    // 8. Find players with wickets greater than given value
    List<Player> findByWicketsGreaterThan(int wickets);

    // 9. Find players with catches greater than given value
    List<Player> findByCatchesGreaterThan(int catches);

    // 10. Find players by category and runs
    List<Player> findByCategoryAndRuns(String category, int runs);

    // 11. Find players by category or category
    List<Player> findByCategoryOrRuns(String category, int runs);

    // 12. Find players by name containing text
    List<Player> findByPnameContaining(String pname);

    // 13. Find players by runs range
    List<Player> findByRunsBetween(int min, int max);

    // 14. Find player with maximum runs
    Player findFirstByOrderByRunsDesc();

    // 15. Find player with maximum wickets
    Player findFirstByOrderByWicketsDesc();

    // 16. Find player with maximum catches
    Player findFirstByOrderByCatchesDesc();

    // 17. Find top 5 players by runs
    List<Player> findTop5ByOrderByRunsDesc();

    // 18. Sort players by name ascending
    List<Player> findAllByOrderByPnameAsc();

    // 19. Sort players by runs descending
    List<Player> findAllByOrderByRunsDesc();

    // 20. Find players by category, sorted by runs
    List<Player> findByCategoryOrderByRunsDesc(String category);
}
