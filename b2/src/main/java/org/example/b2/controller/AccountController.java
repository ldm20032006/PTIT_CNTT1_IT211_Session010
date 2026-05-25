package org.example.b2.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.b2.dto.AccountDto;
import org.example.b2.entity.UserAccount;
import org.example.b2.repository.UserAccountRepository;
import org.example.b2.service.UserAccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {
    private final UserAccountService userAccountService;
    @PostMapping
    public ResponseEntity<UserAccount>createAccount(@Valid @RequestBody AccountDto accountDto) {
        UserAccount userAccount=userAccountService.save(accountDto);
        if(userAccount==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(userAccount);
    }
}
