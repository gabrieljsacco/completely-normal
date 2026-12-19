package com.example.backend;

import java.util.Iterator;
import java.util.Set;
import java.util.StringJoiner;
import java.util.TreeSet;

/**
 * This class represents a set of multivalued dependencies
 * 
 * @author David
 * @version 5/18/2022
 */
public class MVDSet implements Iterable<MVD> {
  private final Set<MVD> MVDset;

  /**
   * Constructs a multivalued dependency set
   * 
   * @param MVDs a variable list of MVDs
   */
  public MVDSet(MVD... MVDs) {
    // we use a TreeSet to ensure MVDs are sorted when printed
    this.MVDset = new TreeSet<>();
    for (MVD f : MVDs) {
      add(new MVD(f));
    }
  }

  /**
   * Copy constructor creates a deep copy (clone) of the given MVD Set
   * 
   * @param original an MVD Set to copy
   */
  public MVDSet(MVDSet original) {
    this.MVDset = new TreeSet<>();
    for (MVD f : original.MVDset) {
      add(new MVD(f));
    }
  }

  /**
   * Adds a multivalued dependency to the set
   * 
   * @param MVD Reference to a multivalued dependency
   */
  public void add(MVD MVD) {
    this.MVDset.add(new MVD(MVD));
  }

  /**
   * Unions this MVD set with another
   * 
   * @param other Reference to another MVD set
   */
  public void addAll(MVDSet other) {
    for (MVD MVD : other.MVDset) {
      this.MVDset.add(new MVD(MVD));
    }
  }

  /**
   * Deletes a multivalued dependency from the set
   * 
   * @param MVD Reference to a multivalued dependency
   */
  public void remove(MVD MVD) {
    this.MVDset.remove(MVD);
  }

  /**
   * Removes all MVDs from the set
   */
  public void clear() {
    this.MVDset.clear();
  }

  /**
   * @return the Set of multivalued dependencies
   */
  public Set<MVD> getSet() {
    Set<MVD> copy = new TreeSet<>();

    for (MVD MVD : this.MVDset) {
      copy.add(new MVD(MVD));
    }

    return copy;
  }

  /**
   * @return the number of MVDs stored in this set
   */
  public int size() {
    return this.MVDset.size();
  }

  @Override
  public int hashCode() {
    return this.MVDset.hashCode();
  }

  /**
   * The default string representation is to have each MVD appear on a separate
   * line.
   * 
   * @return a string representation of this MVD set. One MVD per line.
   */
  @Override
  public String toString() {
    return toString(true);
  }

  /**
   * Returns a string representation of this MVD set. If line separated is desired,
   * each MVD will be on its own line, tabbed over for prettier formatting:
   * [
   *  MVD1
   *  MVD2
   *  ...
   * ]
   * 
   * Otherwise, the format will be: [MVD1, MVD2, ...]
   * 
   * @param linesep whether the MVDs should be separated one per line
   * @return
   */
  public String toString(boolean linesep) {
    String sep = linesep ? "\n\t" : ", ";
    StringJoiner joiner = new StringJoiner(sep);
    for (MVD MVD : MVDset) {
      joiner.add(MVD.toString());
    }
    if (linesep) {
      return "[\n\t" + joiner + "\n]";
    }
    return "[" + joiner + "]";
  }

  /**
   * Determines whether two MVD sets contain the same MVDs.
   * DO NOT confuse this method with logical equivalence of two MVD sets.
   * 
   * @param other Reference to another MVD set
   * @return true if this MVDset and the given MVDset contain the same set of MVDs
   */
  @Override
  public boolean equals(Object other) {
    if (this == other) {
      return true;
    }
    if (!(other instanceof MVDSet)) {
      return false;
    }
    
    return this.MVDset.equals(((MVDSet)other).MVDset);
  }

  /**
   * For a for-each loop to be used
   * 
   * @return an iterator for the MVD Set elements
   */
  @Override
  public Iterator<MVD> iterator() {
    return this.getSet().iterator();
  }
}
