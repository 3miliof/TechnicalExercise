package com.example.technicalexercise.Controllers;

import com.example.technicalexercise.DataTypes.Submission;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.SerializationFeature;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/audit")
public class AuditController {

    private final AtomicLong lastCallTime = new AtomicLong(0);

    @PostMapping("/submit")
    public void receiveSubmission(@RequestBody Submission submission) {

        try {
            ObjectMapper mapper = new ObjectMapper();
            mapper.isEnabled(SerializationFeature.INDENT_OUTPUT);

            List<Map<String, Object>> batches = new ArrayList<>();

            for (int b = 0; b < submission.getBinCount(); b++) {
                var bin = submission.getBins()[b];

                Map<String, Object> batch = new LinkedHashMap<>();
                batch.put("totalValueOfAllTransactions", bin.getTotal());
                batch.put("countOfTransactions", bin.getCount());

                batches.add(batch);
            }

            Map<String, Object> wrapper = new LinkedHashMap<>();
            wrapper.put("submission", Map.of("batches", batches));

            String json = mapper.writeValueAsString(wrapper);

            System.out.println(json);

        } catch (Exception e) {
            System.out.println("Failed to pretty print submission: " + e.getMessage());
        }
    }

}
