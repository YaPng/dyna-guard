package com.dg.domain.config;

import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 本地流程数据配置
 *
 * @author VD
 * @date 2025/8/10 15:34
 */
public class LocalChainDataConfig implements ChainDataConfig {

    /**
     * 是否启用监听
     */
    private Boolean enableListener = true;

    /**
     * 监听文件
     */
    private List<String> listenerFileList;

    /**
     * 监听间隔
     */
    private Long listenerInterval = TimeUnit.MILLISECONDS.toMillis(5);

    public Boolean getEnableListener() {
        return enableListener;
    }

    public void setEnableListener(Boolean enableListener) {
        this.enableListener = enableListener;
    }

    public List<String> getListenerFileList() {
        return listenerFileList;
    }

    public void setListenerFileList(List<String> listenerFileList) {
        this.listenerFileList = listenerFileList;
    }

    public Long getListenerInterval() {
        return listenerInterval;
    }

    public void setListenerInterval(Long listenerInterval) {
        this.listenerInterval = listenerInterval;
    }
}
