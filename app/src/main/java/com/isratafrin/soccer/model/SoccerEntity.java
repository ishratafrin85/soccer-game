package com.isratafrin.soccer.model;

/**
 * =====================================================
 * SoccerEntity — THE CONTRACT (Interface)
 * =====================================================
 *
 * Think of this as a promise.
 * Any class that "implements" this interface is PROMISING
 * that it will have getId() and getName() methods.
 *
 * Why? So the rest of our code can treat Teams, Players,
 * and Matches the same way — just ask for their ID or name
 * without caring which type they are.
 */
public interface SoccerEntity {
    String getId();
    String getName();
}
