package com.example.technicalexercise.Services;

import com.example.technicalexercise.DataTypes.Transaction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransactionPublisherServiceTest {

    @Mock
    private WebClient.Builder builder;

    @Mock
    private WebClient webClient;

    @Mock
    private WebClient.RequestBodyUriSpec uriSpec;

    @Mock
    private WebClient.RequestBodySpec bodySpec;

    @Mock
    private WebClient.RequestHeadersSpec<?> headersSpec;

    @Mock
    private WebClient.ResponseSpec responseSpec;

    private TransactionPublisherService service;

    @BeforeEach
    void setup() {
        when(builder.baseUrl(anyString())).thenReturn(builder);
        when(builder.build()).thenReturn(webClient);

        service = new TransactionPublisherService(builder);
    }

    @Test
    void sendsTransaction() {
        when(webClient.post()).thenReturn(uriSpec);
        when(uriSpec.uri(anyString())).thenReturn(bodySpec);
        doReturn(headersSpec)
                .when(bodySpec)
                .bodyValue(any());
        when(headersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(Void.class)).thenReturn(Mono.empty());
        service.sendTransaction(true).block();

        verify(webClient).post();
        verify(uriSpec).uri("/transactions");
        verify(bodySpec).bodyValue(any());
        verify(headersSpec).retrieve();
    }

    @Test
    void createsPositiveValueForCredit() {
        assert service.produceTransaction(true).getTransactionValue().compareTo(BigDecimal.ZERO) > 0;
    }

    @Test
    void createsNegativeValueForDebit() {
        Transaction tx = service.produceTransaction(false);

        assert tx.getTransactionValue().compareTo(BigDecimal.ZERO) < 0;
    }

    @Test
    void sendTransactionPassesRealObject() {
        when(webClient.post()).thenReturn(uriSpec);
        when(uriSpec.uri(anyString())).thenReturn(bodySpec);
        doReturn(headersSpec)
                .when(bodySpec)
                .bodyValue(any());
        when(headersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(Void.class)).thenReturn(Mono.empty());

        ArgumentCaptor<Transaction> captor = ArgumentCaptor.forClass(Transaction.class);

        service.sendTransaction(true).block();

        verify(bodySpec).bodyValue(captor.capture());

        Transaction sent = captor.getValue();

        assert sent.getTransactionID() > 0;
        assert sent.getTransactionValue().compareTo(BigDecimal.ZERO) > 0;
    }

    @Test
    void produceValueWithinRange() {
        Transaction tx = service.produceTransaction(true);

        BigDecimal value = tx.getTransactionValue();
        assert value.compareTo(BigDecimal.valueOf(200)) >= 0;
        assert value.compareTo(BigDecimal.valueOf(500000)) <= 0;
    }

}
