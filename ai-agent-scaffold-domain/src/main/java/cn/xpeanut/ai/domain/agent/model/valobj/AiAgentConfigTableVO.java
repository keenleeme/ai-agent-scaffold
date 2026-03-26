package cn.xpeanut.ai.domain.agent.model.valobj;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * AI代理配置表VO
 * @author <EMAIL>
 * @date 2026/3/26 16:00
 */
@Data
public class AiAgentConfigTableVO {

    /**
     * 应用名称
     */
    private String appName;

    /**
     * 智能体基础信息
     */
    private AiAgent aiAgent;

    /**
     * 功能模块配置
     */
    private AiModule aiModule;

    @Data
    private static class AiAgent {
        /**
         * 智能体ID
         */
        private String agentId;

        /**
         * 智能体名称
         */
        private String agentName;

        /**
         * 智能体描述
         */
        private String agentDesc;

    }

    @Data
    private static class AiModule {

        private AiApi aiApi;

        private ChatModel chatModel;

        private List<Agent> agents;

        private List<AgentWorkflow> agentWorkflows;

        @Data
        private static class AiApi {
            /**
             * 基础URL
             */
            private String baseUrl;

            /**
             * API密钥
             */
            private String apiKey;

            /**
             * 完整路径
             */
            private String completionsPath = "/v1/chat/completions";

            /**
             * 嵌入路径
             */
            private String embeddingsPath = "/v1/embeddings";
        }

        @Data
        private static class ChatModel {
            private String model;
            private List<ToolMcp> toolMcpList;

            @Data
            private static class ToolMcp {
                private SSEServerParameters sse;
                private StdioServerParameters stdio;

                @Data
                private static class SSEServerParameters {
                    private String name;
                    private String baseUri;
                    private String sseEndpoint;
                    private Integer requestTimeout = 3000;
                }

                @Data
                private static class StdioServerParameters {
                    private String name;
                    private Integer requestTimeout = 3000;
                    private ServerParameters serverParameters;

                    @Data
                    private static class ServerParameters {
                        private String command;
                        private List<String> args;
                        private Map<String, String> env;
                    }
                }

            }

        }

        @Data
        private static class Agent {
            private String name;
            private String instruction;
            private String description;
            private String outputKey;
        }

        @Data
        private static class AgentWorkflow {
            /**
             * 类型：loop, parallel, sequence
             */
            private String type;
            private String name;
            private List<String> subAgents;
            private String description;
            private Integer maxIterations = 3;
        }

    }

}
