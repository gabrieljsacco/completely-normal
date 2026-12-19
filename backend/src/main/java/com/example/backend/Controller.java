package com.example.backend;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

@RestController
//@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class Controller {

    @PostMapping("/input") //change to the actual user input url
    public String getRelationData(@RequestBody String dataString) {
        System.out.println(dataString);
        String[] relationData = dataString.substring(1, dataString.length()).split("[\\[\\]]");
        for (int i = 0; i < relationData.length; i++) {
            System.out.println(relationData[i]);
        }
        
        /* 
        System.out.println("\n attributes:");
        System.out.println(relationData[0]);
        System.out.println("\n fds:");
        System.out.println(relationData[1]);
        System.out.println("\n mvds:");
        System.out.println(relationData[2]);
        */
        //run the algo from here, pass in relationData
        return "recieved!";

    }
}