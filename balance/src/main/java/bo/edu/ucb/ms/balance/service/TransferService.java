package bo.edu.ucb.ms.balance.service;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "transfer")
public interface TransferService {
    @GetMapping("/transfer")
    public Map<String, String> getTransfer();
}
