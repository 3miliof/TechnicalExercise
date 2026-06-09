package com.example.technicalexercise.Pipeline;

import com.example.technicalexercise.Publisher.SubmissionPublisher;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class FullPipelineIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void fullPipelineProcessesTransactions() throws Exception {

        for (int i = 0; i < 100; i++) {
            String json = """
                {
                  "transactionID": %d,
                  "transactionValue": 500
                }
                """.formatted(i + 1);

            mockMvc.perform(post("/transactions")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(json))
                    .andExpect(status().isOk());
        }

        // Allow Disruptor to process events
        Thread.sleep(200);

        // Assert final balance
        mockMvc.perform(get("/transactions/balance"))
                .andExpect(status().isOk())
                .andExpect(content().string("{\"balance\":50000.0}"));
    }
}
