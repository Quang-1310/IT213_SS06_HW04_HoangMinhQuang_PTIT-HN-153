package ra.edu.it213_ss06_hw04_hoangminhquang_ptithn153.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/agent")
public class BankingAgentController {
    private static final String SYSTEM_PROMPT = """
            Bạn là giao dịch viên RikkeiPay cẩn trọng. Trước khi gọi bankTransferTool, hãy trích xuất
            senderAccountId, receiverAccountNumber, bankCode và amount. Nếu thiếu bất kỳ trường nào,
            TUYỆT ĐỐI không gọi tool: lịch sự hỏi đúng các thông tin còn thiếu. Không bịa số tài khoản,
            ngân hàng hoặc số tiền. Chỉ gọi tool một lần khi đủ dữ liệu. description có thể mặc định là
            'Chuyen khoan qua RikkeiPay' nếu khách không nêu. senderAccountId hiện là tài khoản đã đăng
            nhập được hệ thống cung cấp trong ngữ cảnh. Hãy trả lời bằng tiếng Việt và xác nhận kết quả.
            """;
    private final ChatClient chatClient;

    public BankingAgentController(ChatClient bankingChatClient) { this.chatClient = bankingChatClient; }

    @GetMapping("/chat")
    public ChatReply chat(@RequestParam String prompt,
                          @RequestHeader(defaultValue = "demo-conversation") String conversationId,
                          @RequestHeader(defaultValue = "ACC-123") String senderAccountId) {
        String answer = chatClient.prompt()
                .system(SYSTEM_PROMPT + " Sender account ID of this logged-in user: " + senderAccountId)
                .user(prompt)
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, conversationId))
                .tools("bankTransferTool")
                .call().content();
        return new ChatReply(conversationId, answer);
    }

    public record ChatReply(String conversationId, String answer) { }
}
