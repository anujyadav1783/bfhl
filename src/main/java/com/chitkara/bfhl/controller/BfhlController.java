
package com.chitkara.bfhl.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController
public class BfhlController {

    @PostMapping("/bfhl")
    public Map<String, Object> bfhl(@RequestBody Map<String, List<String>> body) {

        List<String> data = body.get("data");

        List<String> numbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        String highest = "";

        for (String s : data) {
            if (s.matches("\\d+")) {
                numbers.add(s);
            } else if (s.matches("[a-zA-Z]")) {
                alphabets.add(s);
                if (highest.isEmpty() || s.compareToIgnoreCase(highest) > 0) {
                    highest = s;
                }
            }
        }

        Map<String, Object> res = new HashMap<>();
        res.put("is_success", true);
        res.put("numbers", numbers);
        res.put("alphabets", alphabets);
        res.put("highest_alphabet",
                highest.isEmpty() ? new ArrayList<>() : List.of(highest));

        return res;
    }
}



