package com.isratafrin.soccer.data;

import com.isratafrin.soccer.model.SoccerEntity;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * =====================================================
 * Repository<T> — THE UNIVERSAL STORAGE BOX (Generics)
 * =====================================================
 *
 * THIS IS THE KEY CONCEPT: GENERICS.
 *
 * Instead of writing three separate classes:
 *   - TeamStorage   (with add/get/filter for teams)
 *   - PlayerStorage (with add/get/filter for players)
 *   - MatchStorage  (with add/get/filter for matches)
 *
 * We write ONE class that works for ANY type:
 *   - Repository<Team>   → becomes a team storage
 *   - Repository<Player> → becomes a player storage
 *   - Repository<Match>  → becomes a match storage
 *
 * The <T extends SoccerEntity> means:
 *   "T can be ANY type, as long as it implements SoccerEntity"
 */
public class Repository<T extends SoccerEntity> {

    // The internal list that stores all items
    private List<T> items;

    public Repository() {
        this.items = new ArrayList<>();
    }

    // Add one item
    public void add(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Cannot add null item");
        }
        items.add(item);
    }

    // Add many items at once
    public void addAll(List<T> newItems) {
        for (T item : newItems) {
            add(item);
        }
    }

    // Get all items
    public List<T> getAll() {
        return new ArrayList<>(items);
    }

    // Get one item by its ID
    public T getById(String id) {
        for (T item : items) {
            if (item.getId().equals(id)) {
                return item;
            }
        }
        return null;
    }

    // How many items?
    public int size() {
        return items.size();
    }

    /**
     * =============================================
     * FILTER with a LAMBDA
     * =============================================
     *
     * A Predicate<T> is a tiny function: takes one item, returns true/false.
     *
     * Examples:
     *   repo.filter(team -> team.getCountry().equals("Spain"))
     *   repo.filter(player -> player.getAge() < 25)
     *   repo.filter(match -> match.getLeague().equals("Champions League"))
     */
    public List<T> filter(Predicate<T> predicate) {
        return items.stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }

    /**
     * =============================================
     * SORT with a LAMBDA
     * =============================================
     *
     * Examples:
     *   repo.sort((a, b) -> a.getName().compareTo(b.getName()))  // A→Z
     *   repo.sort((a, b) -> b.getName().compareTo(a.getName()))  // Z→A
     */
    public List<T> sort(Comparator<T> comparator) {
        List<T> sorted = new ArrayList<>(items);
        sorted.sort(comparator);
        return sorted;
    }

    /**
     * Search by name — combines filter + lambda
     */
    public List<T> searchByName(String query) {
        String lowerQuery = query.toLowerCase();
        return filter(item -> item.getName().toLowerCase().contains(lowerQuery));
    }
}
