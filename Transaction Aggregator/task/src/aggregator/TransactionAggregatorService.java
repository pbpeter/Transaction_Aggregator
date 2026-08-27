package aggregator;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@Service
public class TransactionAggregatorService {

    private final TransactionService transactionService;

    public TransactionAggregatorService(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    public List<Account> aggregate(String account) {

        CompletableFuture<List<Account>> service1 =
                transactionService.getAccounts(account, "8888");

        CompletableFuture<List<Account>> service2 =
                transactionService.getAccounts(account, "8889");

        return Stream.concat(
                service1.join().stream(),
                service2.join().stream()
        ).toList();
    }
}
