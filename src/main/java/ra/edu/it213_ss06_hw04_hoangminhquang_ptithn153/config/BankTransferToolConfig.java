package ra.edu.it213_ss06_hw04_hoangminhquang_ptithn153.config;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.function.Function;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;
import ra.edu.it213_ss06_hw04_hoangminhquang_ptithn153.dto.TransferRequest;
import ra.edu.it213_ss06_hw04_hoangminhquang_ptithn153.dto.TransferResponse;

@Configuration
public class BankTransferToolConfig {
    @Bean
    @Description("Transfers VND only when senderAccountId, receiverAccountNumber, bankCode and amount are complete. Never use this tool for incomplete data.")
    Function<TransferRequest, TransferResponse> bankTransferTool() {
        return request -> request.amount().compareTo(new BigDecimal("1000000")) > 0
                ? new TransferResponse(null, TransferResponse.TransferStatus.FAILED, "Insufficient balance")
                : new TransferResponse("TX-" + UUID.randomUUID(), TransferResponse.TransferStatus.SUCCESS,
                        "Transfer successful to " + request.receiverAccountNumber() + " at " + request.bankCode());
    }
}
