package bo.edu.ucb.ms.transfer.api;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transfer")
public class TransferAPI {

    @GetMapping
    public Map<String, String> getBalance() {
        System.out.println("Transfer API");
        return Map.of("destinyBank", "BMSC", "time", LocalDateTime.now().toString());
    }
    
}
