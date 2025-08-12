package com.dg.core.parser.local;

import com.dg.core.chain.ValidationChain;
import com.dg.core.holder.ChainConfigHolder;
import com.dg.domain.ValidationNode;
import com.dg.domain.config.ChainXmlConfig;
import com.dg.domain.config.ValidationChainConfig;
import com.dg.domain.enums.ParserTypeEnum;
import com.dg.utils.BeanMapUtils;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import org.apache.commons.lang3.StringUtils;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.DocumentHelper;
import org.dom4j.Element;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * xml文件解析器
 *
 * @author VD
 * @date 2025/8/3 10:59
 */
public class ChainXmlParser extends LocalChainFileParser {

    /**
     * 初始化
     *
     * @param config 配置
     */
    @Override
    public void init(ValidationChainConfig config) {
        Map<String, String> dataMap = config.getXmlChainDataMap();
        // 需要对监听文件路径进行分割
        Map<String, Function<String, Object>> converterMap = Maps.newHashMap();
        converterMap.put("listenerFileList", path -> {
            if (StringUtils.isNotBlank(path)) {
                return Lists.newArrayList(path.split(","));
            }
            return Lists.newArrayList();
        });
        ChainXmlConfig chainXmlConfig = BeanMapUtils.map2Bean(dataMap, converterMap, ChainXmlConfig.class);
        ChainConfigHolder.registerDataConfig(type().getType(), chainXmlConfig);
    }

    /**
     * 解析文件
     *
     * @param fileInfoList 文件信息
     * @return 验证链
     */
    @Override
    protected List<ValidationChain> parseFile(List<String> fileInfoList) {
        List<ValidationChain> resultList = Lists.newArrayList();
        for (String fileInfo : fileInfoList) {
            Document document;
            try {
                document = DocumentHelper.parseText(fileInfo);
            } catch (DocumentException e) {
                throw new RuntimeException("解析文件失败：" + fileInfo, e);
            }
            Element rootElement = document.getRootElement();
            List<Element> chainElementList = rootElement.elements("chain");
            chainElementList.forEach(chainElement -> {
                ValidationChain chain = new ValidationChain();
                String chainId = chainElement.attributeValue("id");
                List<Element> nodeElementList = chainElement.elements("node");
                chain.setChainId(chainId);
                chain.setGroup(type().getType());
                chain.setNodes(nodeElementList.stream().map(nodeElement -> {
                    ValidationNode node = new ValidationNode();
                    node.setLanguage(nodeElement.attributeValue("language"));
                    node.setScript(nodeElement.getText());
                    node.setOrder(Integer.parseInt(nodeElement.attributeValue("order")));
                    node.setMessage(nodeElement.attributeValue("message"));
                    node.setFastFail(Boolean.parseBoolean(nodeElement.attributeValue("fastFail")));
                    return node;
                }).collect(Collectors.toList()));
                resultList.add(chain);
            });
        }
        return resultList;
    }

    /**
     * 类型
     *
     * @return 类型
     */
    @Override
    public ParserTypeEnum type() {
        return ParserTypeEnum.XML;
    }
}
