# Bài 4 – System Prompt và Slot Filling

System prompt nằm trong `BankingAgentController` và bắt buộc agent thu thập `senderAccountId`, `receiverAccountNumber`, `bankCode`, `amount` trước khi được gọi `bankTransferTool`. Dữ liệu thiếu dẫn đến câu hỏi làm rõ, không phải tool call. Trong ứng dụng thật `senderAccountId` lấy từ đăng nhập; demo nhận nó qua header (mặc định `ACC-123`), vì vậy đúng với tình huống đề bài ở đó khách chỉ cung cấp tiếp số tài khoản và ngân hàng.

`MessageWindowChatMemory` dùng `InMemoryChatMemoryRepository`, giới hạn 20 messages. Client truyền cùng `conversationId` (header) để nhớ các slot đã có.

## Minh chứng hội thoại

```text
GET /api/v1/agent/chat?prompt=Chuyển giúp tôi 100k
X-Conversation-Id: demo-01
→ "Bạn vui lòng cung cấp số tài khoản nhận và ngân hàng nhận."

GET /api/v1/agent/chat?prompt=Tài khoản nhận là 123456 ngân hàng Techcombank
X-Conversation-Id: demo-01
→ Agent lấy 100k từ memory, sender ACC-123 từ phiên đăng nhập, gọi bankTransferTool
→ "Giao dịch TX-... thành công."
```
