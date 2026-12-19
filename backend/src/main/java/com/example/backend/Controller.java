package com.example.backend;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties.Json;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RestController;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.print.attribute.HashAttributeSet;

import org.json.JSONArray;
import org.json.JSONObject;

@RestController
//@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class Controller {

    @PostMapping("/input") 
    public Set<Relation> getRelationData(@RequestBody String dataString) {

        JSONArray fullArray = new JSONArray(dataString);
        Set<String> attrs = new HashSet<>();
        JSONArray attArray = fullArray.getJSONArray(0);

        for (int i = 0; i < attArray.length(); i++) {
            attrs.add(attArray.getString(i));
        }

        MVDSet fds = parseMVDSet(fullArray.getJSONArray(1));
        MVDSet mvds = parseMVDSet(fullArray.getJSONArray(2));

        Relation relation = new Relation(mvds, attrs, fds);
        Set<Relation> splitRelation = Splitter.split4NF(relation);

        return splitRelation;

    }

    private MVDSet parseMVDSet(JSONArray array){
        MVDSet result = new MVDSet();

        for (int i = 0; i < array.length(); i++) {
            JSONArray dependency = array.getJSONArray(i);

            Set<String> lset = new HashSet<>();
            Set<String> rset = new HashSet<>();

            JSONArray lArray = dependency.getJSONArray(0);
            JSONArray rArray = dependency.getJSONArray(1);

            for (int j = 0; j < lArray.length(); j++) {
                lset.add(lArray.getString(j));
            }

            for (int j = 0; j < rArray.length(); j++) {
                rset.add(rArray.getString(j));
            }

            result.add(new MVD(lset, rset));
        }

        return result;
    }
}