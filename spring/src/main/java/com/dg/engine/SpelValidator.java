package com.dg.engine;

import com.dg.core.engine.BaseValidator;
import com.dg.domain.ValidationContext;
import com.dg.domain.enums.RuleEngineEnum;

/**
 * spel脚本验证
 *
 * @author VD
 * @date 2025/8/12 20:27
 */
public class SpelValidator extends BaseValidator {
    /**
     * 验证
     *
     * @param script  执行脚本
     * @param context 上下文
     * @return 是否成功
     */
    @Override
    protected Boolean validate(String script, ValidationContext context) {
        return null;
    }

    /**
     * 获取语言
     *
     * @return 语言
     */
    @Override
    public String getLanguage() {
        return RuleEngineEnum.SPEl.getLanguageName();
    }
}
