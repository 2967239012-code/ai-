package org.example.aiservice;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;
import reactor.core.publisher.Flux;

@AiService
public interface ConsultantService {
    //用于聊天的方法
    @SystemMessage(fromResource = "system.txt")
    Flux <String> chat(@MemoryId String memoryId, @UserMessage String message);
}
