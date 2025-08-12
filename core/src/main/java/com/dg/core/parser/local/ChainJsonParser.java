package com.dg.core.parser.local;

import com.dg.core.chain.ValidationChain;
import com.dg.domain.config.ValidationChainConfig;
import com.dg.domain.enums.ParserTypeEnum;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

/**
 * json文件解析器
 *
 * @author VD
 * @date 2025/8/3 10:59
 */
public class ChainJsonParser extends LocalChainFileParser {

    private final static ObjectMapper objectMapper = new ObjectMapper();

    static {
        objectMapper.enable(DeserializationFeature.FAIL_ON_READING_DUP_TREE_KEY);
    }

    /**
     * 初始化
     *
     * @param config 配置
     */
    @Override
    public void init(ValidationChainConfig config) {

    }

    /**
     * 解析
     *
     * @param config 配置
     * @return 验证链
     */
    @Override
    public List<ValidationChain> parse(ValidationChainConfig config) {

    }

    /**
     * 解析文件
     *
     * @param fileInfoList 文件信息
     * @return 验证链
     */
    @Override
    protected List<ValidationChain> parseFile(List<String> fileInfoList) {

        for (String fileInfo : fileInfoList) {
            JsonNode jsonNode = objectMapper.readTree(fileInfo);
            jsonNode.iterator().forEachRemaining(jsonNodeElement -> {
                jsonNodeElement.get("").elements()
                // 获取验证链id
                String chainId = jsonNodeElement.get(chainIdField).asText();
                // 获取验证链名称
                String chainName = jsonNodeElement.get(chainNameField).asText();
                // 获取验证链描述
                String chainDesc = jsonNodeElement.get(chainDescField).asText();
                // 获取验证链语言
                String chainLanguage = jsonNodeElement.get(chainLanguageField).asText();
                // 获取验证链执行顺序
            })
        }


        return null;
    }

    /**
     * 类型
     *
     * @return 类型
     */
    @Override
    public ParserTypeEnum type() {
        return ParserTypeEnum.JSON;
    }


}
