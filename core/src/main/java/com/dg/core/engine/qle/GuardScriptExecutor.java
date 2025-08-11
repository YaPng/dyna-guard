package com.dg.core.engine.qle;

import com.dg.core.engine.qle.operator.NotNullOperator;
import com.dg.domain.constants.QleConstants;
import com.ql.util.express.ExpressRunner;

/**
 * 熔断脚本执行器
 *
 * @author VD
 * @date 2025/8/10 22:02
 */
public class GuardScriptExecutor {

    /**
     * Qle解析引擎
     */
    public final static ExpressRunner EXPRESS_RUNNER = new ExpressRunner();

    static {
        EXPRESS_RUNNER.addFunction(QleConstants.NOT_NULL, new NotNullOperator());
    }
}
