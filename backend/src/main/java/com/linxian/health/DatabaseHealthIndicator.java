package com.linxian.health;

import org.springframework.boot.actuate.health.AbstractHealthIndicator;
import org.springframework.boot.actuate.health.Health;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;

/**
 * 自定义数据库健康指示器。
 * 不仅检测连接可用，还会检测实际查询能力。
 */
@Component
public class DatabaseHealthIndicator extends AbstractHealthIndicator {

    private final DataSource dataSource;

    public DatabaseHealthIndicator(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    protected void doHealthCheck(Health.Builder builder) throws Exception {
        try (Connection conn = dataSource.getConnection()) {
            // 执行简单查询验证数据库真正可用
            conn.createStatement().execute("SELECT 1");
            builder.up()
                    .withDetail("database", conn.getCatalog())
                    .withDetail("url", conn.getMetaData().getURL());
        } catch (Exception e) {
            builder.down()
                    .withDetail("error", e.getMessage());
        }
    }
}
