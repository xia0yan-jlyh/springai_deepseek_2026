package com.test.controller;

import com.test.model.ChatHistoryMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.memory.ChatMemoryRepository;
import org.springframework.ai.chat.messages.MessageType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/ai/history")
public class ChatHistoryController {

    private final ChatMemoryRepository chatMemoryRepository;

    /**
     * 获取所有普通对话 ID。
     */
    @GetMapping("/chat")
    public List<String> getChatIds() {
        return chatMemoryRepository.findConversationIds();
    }

    /**
     * 获取某个会话的消息。
     */
    @GetMapping("/chat/{chatId}")
    public List<ChatHistoryMessage> getMessages(
            @PathVariable String chatId
    ) {
        return chatMemoryRepository
                .findByConversationId(chatId)
                .stream()
                .filter(message ->
                        message.getMessageType() == MessageType.USER ||
                                message.getMessageType() == MessageType.ASSISTANT
                )
                .map(message -> new ChatHistoryMessage(
                        message.getMessageType().getValue(),
                        message.getText()
                ))
                .toList();
    }
}
