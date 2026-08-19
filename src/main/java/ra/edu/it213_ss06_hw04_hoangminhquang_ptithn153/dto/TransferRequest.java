package ra.edu.it213_ss06_hw04_hoangminhquang_ptithn153.dto;
import java.math.BigDecimal;
public record TransferRequest(String senderAccountId, String receiverAccountNumber, String bankCode, BigDecimal amount, String description) { }
