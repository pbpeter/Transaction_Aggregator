package aggregator;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class TransactionService {

    private final RestClient restClient = RestClient.create();

    @Async
    public CompletableFuture<List<Account>> getAccounts(
            String account,
            String port) {

        List<Account> transactions = query(account, port);

        return CompletableFuture.completedFuture(transactions);
    }

    private List<Account> query(String account, String port) {

        return restClient.get()
                .uri(
                        "http://localhost:" + port +
                                "/transactions?account={account}",
                        account
                )
                .retrieve()
                .body(new ParameterizedTypeReference<List<Account>>() {
                });
    }
}