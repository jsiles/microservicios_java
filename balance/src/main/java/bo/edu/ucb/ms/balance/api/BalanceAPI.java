package bo.edu.ucb.ms.balance.api;


import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import bo.edu.ucb.ms.balance.service.TransferService;

@RestController
@RequestMapping("/api/balance")
public class BalanceAPI {

    private final TransferService transferService;

    public BalanceAPI(TransferService transferService) {
        this.transferService = transferService;
    }

    @GetMapping
    public Map<String, String> getBalance() {
        System.out.println("Balance API");
        return Map.of("balance", "100", "time", LocalDateTime.now().toString());
    }


    @GetMapping("/transfer")
    public Map<String, String> goToTransfer() {
        System.out.println("Balance goToTransfer API");
        var result = transferService.getTransfer();
        return result;
    }
}
