package ru.tech.adapter.rest.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.tech.core.domain.Bank;
import ru.tech.core.service.BankServicePort;


@RestController
@RequestMapping("/banks")
public class BankController {

    private final BankServicePort bankService;

    public BankController(BankServicePort bankService) {
        this.bankService = bankService;
    }

    @PostMapping
    public Bank createBank(@RequestParam("bik") String bik, @RequestParam("name") String name) {
        return bankService.createBank(bik, name);
    }
}
