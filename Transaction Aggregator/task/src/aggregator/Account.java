package aggregator;

import java.time.LocalDateTime;

record Account(String id, String serverId, String account, String amount, String timestamp) {

    public LocalDateTime instant() {
        return LocalDateTime.parse(timestamp);
    }

}
