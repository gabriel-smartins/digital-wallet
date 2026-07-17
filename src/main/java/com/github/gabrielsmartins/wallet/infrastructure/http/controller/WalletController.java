package com.github.gabrielsmartins.wallet.infrastructure.http.controller;

import com.github.gabrielsmartins.wallet.application.useCase.*;
import com.github.gabrielsmartins.wallet.domain.valueObject.WalletId;
import com.github.gabrielsmartins.wallet.infrastructure.http.dto.request.DepositRequest;
import com.github.gabrielsmartins.wallet.infrastructure.http.dto.request.TransferRequest;
import com.github.gabrielsmartins.wallet.infrastructure.http.dto.request.WithdrawRequest;
import com.github.gabrielsmartins.wallet.infrastructure.http.dto.response.BalanceResponse;
import com.github.gabrielsmartins.wallet.infrastructure.http.dto.response.WalletTransactionsResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/wallets")
public class WalletController {

    private final DepositUseCase depositUseCase;
    private final WithdrawUseCase withdrawUseCase;
    private final TransferUseCase transferUseCase;
    private final GetWalletBalanceUseCase getWalletBalanceUseCase;
    private final GetWalletStatementUseCase getWalletStatementUseCase;

    public WalletController(DepositUseCase depositUseCase, WithdrawUseCase withdrawUseCase,
                            TransferUseCase transferUseCase, GetWalletBalanceUseCase getWalletBalanceUseCase,
                            GetWalletStatementUseCase getWalletStatementUseCase) {
        this.depositUseCase = depositUseCase;
        this.withdrawUseCase = withdrawUseCase;
        this.transferUseCase = transferUseCase;
        this.getWalletBalanceUseCase = getWalletBalanceUseCase;
        this.getWalletStatementUseCase = getWalletStatementUseCase;
    }

    @PostMapping("/deposit")
    public ResponseEntity<BalanceResponse> deposit(@RequestAttribute("walletId") UUID walletId,
                                                   @Valid @RequestBody DepositRequest request) {

        var balanceAfter = depositUseCase.execute(new WalletId(walletId), request.amount());

        return ResponseEntity.ok(BalanceResponse.toBalanceResponse(balanceAfter));
    }

    @PostMapping("/withdraw")
    public ResponseEntity<BalanceResponse> withdraw(@RequestAttribute("walletId") UUID walletId,
                                                    @Valid @RequestBody WithdrawRequest request) {

        var balanceAfter = withdrawUseCase.execute(new WalletId(walletId), request.amount());

        return ResponseEntity.ok(BalanceResponse.toBalanceResponse(balanceAfter));
    }

    @PostMapping("/transfer")
    public ResponseEntity<Void> transfer(@RequestAttribute("walletId") UUID payerWalletId,
                                         @Valid @RequestBody TransferRequest request) {

        transferUseCase.execute(new WalletId(request.recipientId()), new WalletId(payerWalletId), request.amount());

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/balance")
    public ResponseEntity<BalanceResponse> getWalletBalance(@RequestAttribute("walletId") UUID walletId) {

        var result = getWalletBalanceUseCase.execute(new WalletId(walletId));

        return ResponseEntity.ok(BalanceResponse.toBalanceResponse(result));
    }

    @GetMapping("/statement")
    public ResponseEntity<Page<WalletTransactionsResponse>> getWalletStatement(@RequestAttribute("walletId") UUID walletId,
                                                                               @PageableDefault(size = 10,
                                                                                       sort = "createdAt",
                                                                                       direction = Sort.Direction.DESC) Pageable pageable) {

        var result = getWalletStatementUseCase.execute(new WalletId(walletId), pageable);

        return ResponseEntity.ok(result.map(WalletTransactionsResponse::from));
    }
}
