import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BaiKiemTraDauGio {
    // liên kết
    private String url = "jdbc:mysql://localhost:3306/BaiTapDauGio";
    private String username = "root";
    private String password = "14102005";


    public static void main(String[] args) throws SQLException {
            // kiểm tra tài khoản, trước khi chuyển xem Account có tồn tại hay không
            BaiKiemTraDauGio baiKiemTraDauGio = new BaiKiemTraDauGio();
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                DriverManager.getConnection(baiKiemTraDauGio.url, baiKiemTraDauGio.username, baiKiemTraDauGio.password);
                System.out.println("Kết nối thành công!");
            } catch (ClassNotFoundException e) {
                System.out.println("Không tìm thấy driver MySQL: " + e.getMessage());
            } catch (SQLException e) {
                System.out.println("Lỗi kết nối : " + e.getMessage());
            }
// lấy dữ liệu trong mySQl kiểm tra xem có tồn tại và đủ số dư hay không
                String sql = "SELECT * FROM Account WHERE username = ? AND password = ?";
        Connection connection = null;
        PreparedStatement statement = connection.prepareStatement(sql);
        // kiểm tra tài khoản có tồn tại hay không
        statement.setString(1, "tên tài khoản");
        // thực thi câu lệnh SQL
        boolean accountExists = statement.executeQuery().next();
        if (accountExists) {
            // nếu tài khoản tồn tại, kiểm tra số dư
            String sqlBalance = "SELECT balance FROM Account WHERE username = ?";
            PreparedStatement balanceStatement = connection.prepareStatement(sqlBalance);
            balanceStatement.setString(1, "tên tài khoản");
            double balance = balanceStatement.executeQuery().getDouble("balance");
            if (balance >= 100) {
                System.out.println("tài khoản đủ số dư để thực hiện giao dịch.");
            } else {
                System.out.println("tài khoản không đủ số dư để thực hiện giao dịch.");
            }
        } else {
            System.out.println("tài khoản không tồn tại");
        }
// quản lí giao dịch nếu lỗi sẽ rollback lại
        try {
            connection.setAutoCommit(false);
            // giao dịch
            connection.commit();
        } catch (SQLException e) {
            connection.rollback();
            System.out.println("giao dịch thất bại, đã rollback: " + e.getMessage());
        } finally {
            if (connection != null) {
                connection.close();
            }
        }


    }
}
