package com.dg.utils;

/**
 * Bean容器
 *
 * @author VD
 * @date 2025/8/12 20:46
 */
public interface GlobalBeanContext {

    /**
     * 获取bean
     *
     * @param beanName bean名称
     * @return bean
     */
    Object getBean(String beanName);

    /**
     * 获取bean
     *
     * @param clazz 类
     * @return bean
     */
    Object getBean(Class<?> clazz);

    /**
     * 注册bean容器
     *
     * @param beanManager bean容器
     */
    void registerBeanManager(Object beanManager);

    /**
     * 获取bean容器名称
     *
     * @return bean容器名称
     */
    String getBeanContextName();
}
