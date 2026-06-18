package backend.message.controller;

import backend.message.dto.MessageRequestDto;
import backend.message.dto.MessageResponseDto;
import backend.message.MessageService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import java.security.Principal;

@Controller
@PreAuthorize("isAuthenticated()")
public class MessageSocketController {

    private final MessageService messageService;
    private final SimpMessagingTemplate messagingTemplate;

    public MessageSocketController(MessageService messageService, SimpMessagingTemplate messagingTemplate) {
        this.messageService = messageService;
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/chat")
    public void handleChat(MessageRequestDto dto, Principal principal) {
        String authenticatedFamilyEmail = requireAuthenticatedFamily(principal);
        MessageResponseDto response = messageService.saveMessage(dto, authenticatedFamilyEmail);
        messagingTemplate.convertAndSend("/topic/messages/" + authenticatedFamilyEmail, response);
    }

    private static String requireAuthenticatedFamily(Principal principal) {
        if (principal == null || principal.getName() == null || principal.getName().isBlank()) {
            throw new AccessDeniedException("Authentication required for chat");
        }
        return principal.getName();
    }
}