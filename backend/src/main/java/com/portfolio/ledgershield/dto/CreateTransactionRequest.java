package com.portfolio.ledgershield.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record CreateTransactionRequest(
 @NotBlank @Size(max=80) String reference,
 @NotBlank @Size(max=80) String accountId,
 @NotNull @DecimalMin("0.01") @Digits(integer=16,fraction=2) BigDecimal amount,
 @NotBlank @Pattern(regexp="[A-Z]{3}") String currency,
 @NotBlank @Pattern(regexp="CARD|UPI|NET_BANKING|WALLET") String channel,
 @DecimalMin("0.0") @DecimalMax("100.0") double velocity,
 @DecimalMin("0.0") @DecimalMax("100.0") double locationDeviation
) {}
