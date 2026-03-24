package cn.xpeanut.ai.test.api.model;

import cn.xpeanut.ai.test.TestConstants;
import lombok.extern.slf4j.Slf4j;
import org.junit.runner.RunWith;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.openai.api.OpenAiApi;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@Slf4j
@SpringBootTest
@RunWith(SpringRunner.class)
public class SpringAiApiTest {

    public static void main(String[] args) {

        OpenAiApi openAiApi = OpenAiApi.builder()
                .apiKey(TestConstants.TEST_API_KEY)
                .baseUrl(TestConstants.TEST_BASE_URL)
                .completionsPath("/v1/chat/completions")
                .embeddingsPath("/v1/embeddings")
                .build();

        ChatModel chatModel = OpenAiChatModel.builder()
                .openAiApi(openAiApi)
                .defaultOptions(OpenAiChatOptions.builder()
                        .model("qwen-plus")
                        .build())
                .build();

        String call = chatModel.call("生活的意义是什么？");

        log.info("call: {}", call);

    }


}
