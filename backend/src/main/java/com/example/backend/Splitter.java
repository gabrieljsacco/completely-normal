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
                
                Set<String> violatorAttrs = new HashSet<>();
                violatorAttrs.addAll(mvd.getLeft());
                violatorAttrs.addAll(mvd.getRight());
                
                MVDSet violatorMVD = new MVDSet(mvd);
                MVDSet violatorFD = new MVDSet();
                
                for(MVD othermvd : mvds){
                    //if the mvd relies on attributes that no longer exist, it fizzles
                    if(violatorAttrs.containsAll(othermvd.getLeft())){
                        
                        Set<String> newRHS = othermvd.getRight();
                        newRHS.retainAll(violatorAttrs); //mvd cannot determine attrs that do not exist
                        
                        MVD newmvd = new MVD(othermvd.getLeft(), newRHS);
                        
                        //if the mvd no longer determines anything, it fizzles
                        if(!newmvd.getRight().isEmpty()){
                            violatorMVD.add(newmvd);
                        }
                        
                    }
                }
                
                for(MVD fd : r.getFDs()){
                    //if the fd relies on attributes that no longer exist, it fizzles
                    if(violatorAttrs.containsAll(fd.getLeft())){
                        
                        Set<String> newRHS = fd.getRight();
                        newRHS.retainAll(violatorAttrs); //fd cannot determine attrs that do not exist
                        
                        MVD newfd = new MVD(fd.getLeft(), newRHS);
                        
                        //if the fd no longer determines anything, it fizzles
                        if(!newfd.getRight().isEmpty()){
                            violatorFD.add(newfd);
                        }
                        
                    }
                }
                
                Relation violator = new Relation(violatorMVD, violatorAttrs, violatorFD);
                if (violator.numAttributes() <= 2) { // No MVDs for relations with less than 3 attributes
                    violator.clearMVDs();
                }
                
                
                // Make relation for remaining MVDs
                
                Set<String> remainderAttrs = new HashSet<>();
                remainderAttrs.addAll(r.getAttributes());
                remainderAttrs.removeAll(mvd.getRight());
                
                MVDSet remainderMVD = new MVDSet();
                MVDSet remainderFD = new MVDSet();
                
                for(MVD othermvd : mvds){
                    //if the mvd relies on attributes that no longer exist, it fizzles
                    if(remainderAttrs.containsAll(othermvd.getLeft())){
                        
                        Set<String> newRHS = othermvd.getRight();
                        newRHS.retainAll(remainderAttrs); //mvd cannot determine attrs that do not exist
                        
                        MVD newmvd = new MVD(othermvd.getLeft(), newRHS);
                        
                        //if the mvd no longer determines anything, it fizzles
                        if(!newmvd.getRight().isEmpty()){
                            remainderMVD.add(newmvd);
                        }
                        
                    }
                }
                
                for(MVD fd : r.getFDs()){
                    //if the fd relies on attributes that no longer exist, it fizzles
                    if(remainderAttrs.containsAll(fd.getLeft())){
                        
                        Set<String> newRHS = fd.getRight();
                        newRHS.retainAll(remainderAttrs); //fd cannot determine attrs that do not exist
                        
                        MVD newfd = new MVD(fd.getLeft(), newRHS);
                        
                        //if the fd no longer determines anything, it fizzles
                        if(!newfd.getRight().isEmpty()){
                            remainderFD.add(newfd);
                        }
                        
                    }
                }
                
                Relation remainder = new Relation(remainderMVD, remainderAttrs, remainderFD);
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