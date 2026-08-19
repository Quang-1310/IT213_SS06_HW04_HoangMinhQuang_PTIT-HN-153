package ra.edu.it213_ss06_hw04_hoangminhquang_ptithn153.dto;
public record TransferResponse(String transactionId, TransferStatus status, String message) { public enum TransferStatus { SUCCESS, FAILED } }
