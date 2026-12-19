package com.example.backend;
import java.util.HashSet;
import java.util.Set;
import java.util.Iterator;
import java.util.TreeSet;

/**
 * Data structure to store information for a relation.
 * This version assumes that all FDs are trivial.
 * 
 * @author Nova Hargrove
 * @version 12/8/2026
 */
public class Relation {

    MVDSet mvds;
    MVDSet fds; 
    Set<String> attributes;
        
    //TO-DO: figure out how to preserve candidate key as best possible
    //this might involve distinguishing FDs and MVDs
    /**
     * Creates a completely empty relation.
     */
    public Relation() {
        mvds = new MVDSet();
        fds = new MVDSet();
        attributes = new HashSet<>();
    }

    /**
     * Creates a relation with a set of MVDs and a set of attributes
     * Candidate key is assumed to be equal to the set of attributes
     */
    public Relation(MVDSet mvds, Set<String> attrs) {
        this.mvds = mvds;
        this.attributes = attrs;
        this.fds = new MVDSet();
    }
    
    /**
     * Creates a relation with a set of MVDs, attributes, and FDs for calculating the candidate key
     */
    public Relation(MVDSet mvds, Set<String> attrs, MVDSet fds){
        this.mvds = mvds;
        this.attributes = attrs;
        this.fds = fds;
    }
    
    /**
     * Add specified MVD to MVD set
     * 
     * @param mvd MVD to be added to set
     */
    public void addMVD(MVD mvd) {
        mvds.add(mvd);
    }
    
    /**
     * Add specified FD to FD set. Since every FD is an MVD we also add to the MVD set for safety
     * 
     * @param fd FD to be added to set
     */
    public void addFD(MVD fd) {
        mvds.add(fd);
        fds.add(fd);
    }

    /**
     * Removes specified MVD from MVD set. Also removes specified MVD from the FD set if it exists.
     * 
     * @param mvd MVD to be removed from set
     */
    public void removeMVD(MVD mvd) {
        mvds.remove(mvd);
        fds.remove(mvd);
    }
    
    /**
     * Removes a specified FD from the FD set while keeping it as an MVD. If you want to remove an FD completely,
     * use the removeMVD method.
     * 
     * @param fd FD to be changed to an MVD
     */
    public void revertFD(MVD fd) {
        mvds.remove(fd);
        fds.remove(fd);
    }

    /**
     * Accessor for relation's set of MVDs
     * 
     * @return set of MVDs
     */
    public MVDSet getMVDs() {
        return mvds;
    }
    
    /**
     * Accessor for relation's set of FDs
     * 
     * @return set of FDs
     */
    public MVDSet getFDs() {
        return fds;
    }

    /**
     * Accessor for relation's attributes set
     * 
     * @return set of attributes
     */
    public Set<String> getAttributes() {
        return attributes;
    }

    /**
     * Returns size of attribute set
     * 
     * @return number of attributes
     */
    public int numAttributes() {
        return attributes.size();
    }

    /**
     * Removes all MVDs from the MVD set and FD set
     */
    public void clearMVDs() {
        mvds.clear();
        fds.clear();
    }

    /**
     * Creates and returns relation as a string of MVDs and attributes
     * 
     * @return string represenation of relation
     */
    @Override
    public String toString() {
        return "MVDs: " + mvds.toString(false) + "\nAttributes: " + attributes.toString();
    }

}