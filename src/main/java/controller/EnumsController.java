package controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import enums.ContractType;

@RestController
public class EnumsController {

	@GetMapping("/api/contracts/types")
    public ContractType[] getContractTypes() {
        return ContractType.values();
    }
}
