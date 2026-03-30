package com.isratafrin.soccer.iterator;

/**
 * =====================================================
 * CustomIterator<T> — THE PHOTO ALBUM FLIPPER
 * =====================================================
 *
 * Lets you go through a collection one item at a time:
 *
 *   while (iterator.hasNext()) {      // "Is there another?"
 *       Team team = iterator.next();  // "Give me the next one!"
 *   }
 */
public interface CustomIterator<T> {

    boolean hasNext();  // Is there another item?

    T next();           // Give me the next item
}
