package aggregator;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;

@RestController
public class Endpoint {

    private final TransactionService transactionService;
    private final ObjectMapper objectMapper;

    public Endpoint(TransactionService transactionService,
                    ObjectMapper objectMapper) {
        this.transactionService = transactionService;
        this.objectMapper = objectMapper;
    }

    @GetMapping(
            value = "/aggregate",
            produces = MediaType.TEXT_PLAIN_VALUE
    )
    @Cacheable(cacheNames = "data", key = "#account")
    public String aggregate(
            @RequestParam("account") String account
    ) throws JsonProcessingException {

        CompletableFuture<List<Account>> accountOne =
                transactionService.getAccounts(account, "8888");

        CompletableFuture<List<Account>> accountTwo =
                transactionService.getAccounts(account, "8889");

        List<Account> accounts = Stream.concat(
                        accountOne.join().stream(),
                        accountTwo.join().stream()
                )
                .sorted(
                        Comparator.comparing(Account::instant)
                                .reversed()
                )
                .toList();

        return objectMapper.writeValueAsString(accounts);
    }
}