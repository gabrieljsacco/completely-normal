import java.util.HashSet;
import java.util.Set;

/**
 * Data structure to store information for a relation.
 * This version assumes that all FDs a trivial.
 * 
 * @author Nova Hargrove
 * @version 12/8/2026
 */
public class Relation {

    MVDSet mvds;
    Set<String> attributes;
        
    //TO-DO: figure out how to preserve candidate key as best possible
    //this might involve distinguishing FDs and MVDs
    /**
     * Creates a completely empty relation.
     */
    public Relation() {
        mvds = new MVDSet();
        attributes = new HashSet<>();
    }

    /**
     * Creates a relation with a set of MVDs and a set of attributes
     * Candidate key is assumed to be equal to the set of attributes
     */
    public Relation(MVDSet mvds, Set<String> attrs) {
        this.mvds = mvds;
        this.attributes = attrs;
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
     * Removes specified MVD from MVD set
     * 
     * @param mvd MVD to be removed from set
     */
    public void removeMVD(MVD mvd) {
        mvds.remove(mvd);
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
     * Removes all MVDs from the MVD set
     */
    public void clearMVDs() {
        mvds.clear();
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