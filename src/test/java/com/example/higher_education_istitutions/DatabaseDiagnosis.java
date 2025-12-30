import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;

@Component
public class DatabaseDiagnosis implements CommandLineRunner {

    private final DataSource dataSource;

    public DatabaseDiagnosis(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== 数据库诊断 ===");

        try (Connection conn = dataSource.getConnection()) {
            // 1. 显示连接的数据库
            System.out.println("连接的数据库URL: " + conn.getMetaData().getURL());
            System.out.println("连接的数据库: " + conn.getCatalog());

            // 2. 查看 user 表结构
            System.out.println("\n=== user 表实际结构 ===");
            ResultSet rs = conn.getMetaData().getColumns(
                    conn.getCatalog(),
                    null,
                    "user",
                    null
            );

            boolean hasUsername = false;
            while (rs.next()) {
                String columnName = rs.getString("COLUMN_NAME");
                String columnType = rs.getString("TYPE_NAME");
                System.out.println(columnName + " | " + columnType);

                if ("username".equalsIgnoreCase(columnName)) {
                    hasUsername = true;
                }
            }
            rs.close();

            if (!hasUsername) {
                System.out.println("\n❌ 错误：user 表中没有 username 列！");

                // 3. 查看实际有哪些表
                System.out.println("\n=== 数据库中的所有表 ===");
                ResultSet tables = conn.getMetaData().getTables(
                        conn.getCatalog(),
                        null,
                        null,
                        new String[]{"TABLE"}
                );
                while (tables.next()) {
                    System.out.println("表名: " + tables.getString("TABLE_NAME"));
                }
                tables.close();
            } else {
                System.out.println("\n✅ user 表中有 username 列");
            }

        } catch (Exception e) {
            System.out.println("诊断失败: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
