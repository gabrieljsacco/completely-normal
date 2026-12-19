package com.example.backend;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<String> attribSet = new HashSet<>(Set.of("studentName", "major", "club"));
        MVD mvd1 = new MVD(Set.of("studentName"), Set.of("major"));
        MVD mvd2 = new MVD(Set.of("studentName"), Set.of("club"));
        MVDSet mvds = new MVDSet(mvd1, mvd2);
        Relation studentInterests = new Relation(mvds, attribSet);
        Set<Relation> relations = Splitter.split4NF(studentInterests);
        System.out.println("Input:\n" + studentInterests);
        System.out.println("\nOutput: ");
        for (Relation relation : relations) {
            System.out.println(relation);
        }

        Set<String> attribSetExt = new HashSet<>(attribSet);
        attribSetExt.add("extracurricular");
        MVD mvd3 = new MVD(Set.of("studentName"), Set.of("extracurricular"));
        MVDSet mvdsExt = new MVDSet(mvds);
        mvdsExt.add(mvd3);
        Relation studentInterestsExt = new Relation(mvdsExt, attribSetExt);
        Set<Relation> relationsExt = Splitter.split4NF(studentInterestsExt);
        System.out.println("Input:\n" + studentInterestsExt);
        System.out.println("\nOutput: ");
        for (Relation relation : relationsExt) {
            System.out.println(relation);
        }
    }
}