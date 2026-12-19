package com.example.backend;
import java.util.HashSet;
import java.util.Set;

/**
 * Class containing methods to split relations
 * Currently only contains 4NF
 * 
 * @author Nova Hargrove
 * @version 12/8/2026
 */

public class Splitter {
    
    /**
     * Takes a relation and recursively splits it
     * into smaller relations obeying 4NF
     * 
     * @param r relation to split
     * @return set of all split relations in 4NF
     */
    public static Set<Relation> split4NF(Relation r) {
        MVDSet mvds = r.getMVDs();
        Set<String> candKey = r.getAttributes();
        for (MVD mvd : mvds) {
            if (!isSuperkey(r,mvd.getLeft()) && !isTrivial(r, mvd)) { // LHS is not a superkey, and mvd is not trivial

                // Make relation for violating MVD
                MVDSet violatorMVD = new MVDSet(mvd);
                Set<String> violatorCandKey = new HashSet<>();
                violatorCandKey.addAll(mvd.getLeft());
                violatorCandKey.addAll(mvd.getRight());
                Relation violator = new Relation(violatorMVD, violatorCandKey);
                if (violator.numAttributes() <= 2) { // No MVDs for relations with less than 3 attributes
                    violator.clearMVDs();
                }

                // Make relation for remaining MVDs
                MVDSet remainderMVDs = new MVDSet(mvds);
                remainderMVDs.remove(mvd);
                Set<String> remainderCandKey = new HashSet<>(candKey);
                remainderCandKey.removeAll(mvd.getRight());
                Relation remainder = new Relation(remainderMVDs, remainderCandKey);
                if (remainder.numAttributes() <= 2) { // No MVDs for relations with less than 3 attributes
                    remainder.clearMVDs();
                }

                // Recurse to enforce 4NF on each sub relation
                Set<Relation> relations = new HashSet<>();
                relations.addAll(split4NF(violator));
                relations.addAll(split4NF(remainder));
                return relations;
            }
        }

        // Original relation satisfies 4NF (base case)
        Set<Relation> relation = new HashSet<>();
        relation.add(r);
        return relation;
    }
    
    private static boolean isSuperkey(Relation r, Set<String> key){
        Set<String> attrClosure = new HashSet<String>(key);
        Set<String> prev = null;
        
        while(!attrClosure.equals(prev)){
            prev = new HashSet<String>(attrClosure);
            for(MVD fd : r.getFDs()){
                if(attrClosure.containsAll(fd.getLeft())){
                    attrClosure.addAll(fd.getRight());
                    if(attrClosure.equals(r.getAttributes())){
                        return true; // key must be a superkey
                    }
                }
            }
        }
        
        return false;
    }

    private static boolean isTrivial(Relation r, MVD mvd){
        Set<String> left = mvd.getLeft();
        Set<String> right = mvd.getRight();
        
        //right is a subset of left
        if(left.containsAll(right)){
            return true;
        }

        //left union right = r
        Set<String> combined = new HashSet<>(left);
        combined.addAll(right);

        return combined.equals(r.getAttributes());
    }

}