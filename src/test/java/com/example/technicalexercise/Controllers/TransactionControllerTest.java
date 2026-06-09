package com.example.technicalexercise.Controllers;

import com.example.technicalexercise.DataTypes.Transaction;
import com.example.technicalexercise.Services.BankAccountService;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TransactionController.class)
class TransactionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BankAccountService service;

    @Test
    void submitCallsServiceAndReturnsOk() throws Exception {
        String json = """
            {
              "transactionID": 999,
              "transactionValue": 250.0
            }
            """;

        doNothing().when(service).processTransaction(any(Transaction.class));

        mockMvc.perform(post("/transactions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk());

        verify(service).processTransaction(any(Transaction.class));
    }

    @Test
    void submitPassesCorrectTransactionObject() throws Exception {
        String json = """
            {
              "transactionID": 999,
              "transactionValue": 250.0
            }
            """;

        doNothing().when(service).processTransaction(any(Transaction.class));

        ArgumentCaptor<Transaction> captor = ArgumentCaptor.forClass(Transaction.class);

        mockMvc.perform(post("/transactions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk());

        verify(service).processTransaction(captor.capture());

        Transaction tx = captor.getValue();

        assertEquals(999, tx.getTransactionID());
        assertEquals(250.0, tx.getTransactionValue().doubleValue(), 0.001);
    }

    @Test
    void getBalanceReturnsCorrectValue() throws Exception {
        when(service.retrieveBalance()).thenReturn(1234.56);

        mockMvc.perform(get("/transactions/balance"))
                .andExpect(status().isOk())
                .andExpect(content().string("{\"balance\":1234.56}"));
    }

}
