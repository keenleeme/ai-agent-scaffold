package cn.xpeanut.ai.test.api.model;

import dev.langchain4j.model.openai.OpenAiChatModel;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class LangChain4jApiTest {

    public static void main(String[] args) {
        log.info("LangChain4jApiTest");
        OpenAiChatModel chatModel = OpenAiChatModel.builder()
                .baseUrl("https://apis.itedus.cn/v1")
                .apiKey("sk-wtBOjyNviG9NtbYn7f2fF8A2203048Aa86Be6f0f0b824dB9")
                .modelName("gpt-4o")
                .build();

        String chat = chatModel.chat("你好哇~");
        log.info("测试结果: {}", chat);
    }

}
