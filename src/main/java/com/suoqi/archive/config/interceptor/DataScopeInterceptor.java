package com.suoqi.archive.config.interceptor;

import com.baomidou.mybatisplus.extension.plugins.inner.InnerInterceptor;
import com.suoqi.archive.common.security.SessionUser;
import com.suoqi.archive.common.security.UserContext;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.executor.Executor;
import org.apache.ibatis.mapping.BoundSql;
import org.apache.ibatis.mapping.MappedStatement;
import org.apache.ibatis.session.ResultHandler;
import org.apache.ibatis.session.RowBounds;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 数据权限拦截器
 *
 * @author shf
 * @since 2025-12-26
 */
@Slf4j
@Component
public class DataScopeInterceptor implements InnerInterceptor {

    private static final ThreadLocal<String> DATA_SCOPE_SQL = new ThreadLocal<>();

    public static void setDataScopeSql(String tableAlias, String column) {
        SessionUser user = UserContext.get();
        if (user == null || user.isAdmin()) {
            DATA_SCOPE_SQL.remove();
            return;
        }

        List<String> bizCodes = user.getAllowedBizCodes();
        if (bizCodes == null || bizCodes.isEmpty()) {
            DATA_SCOPE_SQL.set(" AND 1=0 ");
            return;
        }

        String prefix = (tableAlias != null && !tableAlias.isEmpty()) ? tableAlias + "." : "";
        String inClause = "'" + String.join("','", bizCodes) + "'";
        DATA_SCOPE_SQL.set(" AND " + prefix + column + " IN (" + inClause + ") ");
    }

    public static void clearDataScopeSql() {
        DATA_SCOPE_SQL.remove();
    }

    public static String getDataScopeSql() {
        return DATA_SCOPE_SQL.get();
    }

    @Override
    public void beforeQuery(Executor executor, MappedStatement ms, Object parameter,
                            RowBounds rowBounds, ResultHandler resultHandler, BoundSql boundSql) {
    }
}
