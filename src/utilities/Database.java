package utilities;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.User;
import model.CartDisplay;
import model.HolidayPackage;
import model.TransactionDetail;
import model.TransactionDisplay;

public class Database {

    private ResultSet rs;
    private PreparedStatement preparedStatement;
    private static Connection con;
    private static final String PORT = "3306";
    private static final String DATABASE = "dodo's database";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";
    private static final String URL = String.format("jdbc:mysql://localhost:%s/%s", PORT, DATABASE);

    public Database() {
        if (con == null) {
            establishCon();
        }
    }

    public static void establishCon() {
        try {
            con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("Database connection successful.");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Database Connection Failed caused by: " + e.getMessage());
        }
    }

    public String generateUserId() {
        int count = 0;
        try {
            String query = "SELECT COUNT(*) AS total FROM msuser";
            preparedStatement = con.prepareStatement(query);
            rs = preparedStatement.executeQuery();
            if (rs.next()) {
                count = rs.getInt("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return String.format("US%03d", count + 1);
    }

    public String generatePackageId() {
        int count = 0;
        try {
            String query = "SELECT COUNT(*) AS total FROM msholidaypackage";
            preparedStatement = con.prepareStatement(query);
            rs = preparedStatement.executeQuery();
            if (rs.next()) {
                count = rs.getInt("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return String.format("HP%03d", count + 1);
    }

    public String generateTransactionId() {
        int count = 0;
        try {
            String query = "SELECT COUNT(*) AS total FROM transactionheader";
            preparedStatement = con.prepareStatement(query);
            rs = preparedStatement.executeQuery();
            if (rs.next()) {
                count = rs.getInt("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return String.format("TR%03d", count + 1);
    }

    public boolean validateLogin(String email, String password) {
        try {
            String query = "SELECT * FROM msuser WHERE Email = ? AND Password = ?";
            preparedStatement = con.prepareStatement(query);
            preparedStatement.setString(1, email);
            preparedStatement.setString(2, password);
            rs = preparedStatement.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public User getUserByEmail(String email) {
        User user = null;
        try {
            String query = "SELECT * FROM msuser WHERE Email = ?";
            preparedStatement = con.prepareStatement(query);
            preparedStatement.setString(1, email);
            rs = preparedStatement.executeQuery();

            if (rs.next()) {
                user = new User();
                user.setuId(rs.getString("UserId"));
                user.setuUsername(rs.getString("Username"));
                user.setuEmail(rs.getString("Email"));
                user.setuPassword(rs.getString("Password"));
                user.setuGender(rs.getString("Gender"));
                user.setuCountry(rs.getString("Country"));
                user.setuRole(rs.getString("Role"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }

    //  Add New User Info
	public boolean createUser(User user) {
		boolean res = false;
		try {
			preparedStatement = con.
					prepareStatement("INSERT INTO `msuser`(`UserId`, `Username`, `Email`, `Password`, `Gender`, `Country`, `Role`) "
							+ "VALUES (?,?,?,?,?,?,?)");
			preparedStatement.setString(1, user.getuId());
			preparedStatement.setString(2, user.getuUsername());
			preparedStatement.setString(3, user.getuEmail());
			preparedStatement.setString(4, user.getuPassword());
			preparedStatement.setString(5, user.getuGender());
			preparedStatement.setString(6, user.getuCountry());
			preparedStatement.setString(7, user.getuRole());
			
			 res = preparedStatement.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return res;
	}

	public ObservableList<HolidayPackage> getAllHolidayPackages() {
	    ObservableList<HolidayPackage> packages = FXCollections.observableArrayList();
	    try {
	        String query = "SELECT * FROM msholidaypackage"; 
	        PreparedStatement ps = con.prepareStatement(query); 
	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            String id = rs.getString("PackageId");
	            String name = rs.getString("PackageName");
	            String desc = rs.getString("PackageDescription"); 
	            String dest = rs.getString("Destination");
	            int price = rs.getInt("Price");
	            
	            HolidayPackage hp = new HolidayPackage(id, name, desc, dest, price);
	            packages.add(hp);
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return packages;
	}

	public boolean addToCart(String uId, String pId, int qty) {
        try {
            String query = "INSERT INTO cart (UserId, PackageId, Quantity) VALUES (?, ?, ?)";
            preparedStatement = con.prepareStatement(query);
            preparedStatement.setString(1, uId);
            preparedStatement.setString(2, pId);
            preparedStatement.setInt(3, qty);
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
	
    public List<CartDisplay> getCartDisplayByUserId(String userId) {
        List<CartDisplay> cart = new ArrayList<>();
        try {
            String query = "SELECT hp.PackageName, hp.Price, c.Quantity " +
                           "FROM cart c JOIN msholidaypackage hp ON c.PackageId = hp.PackageId " +
                           "WHERE c.UserId = ?";
            preparedStatement = con.prepareStatement(query);
            preparedStatement.setString(1, userId);
            rs = preparedStatement.executeQuery();

            while (rs.next()) {
                String packageName = rs.getString("PackageName");
                int price = rs.getInt("Price");
                int qty = rs.getInt("Quantity");
                cart.add(new CartDisplay(packageName, price, qty));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cart;
    }
    
    public String getPackageIdByName(String packageName) {
        String packageId = null;
        try {
            String query = "SELECT PackageId FROM msholidaypackage WHERE PackageName = ?";
            preparedStatement = con.prepareStatement(query);
            preparedStatement.setString(1, packageName);
            rs = preparedStatement.executeQuery();

            if (rs.next()) {
                packageId = rs.getString("PackageId");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return packageId;
    }

    public boolean insertTransaction(String tId, String uId, List<TransactionDetail> details) {
        try {
            String headerQuery = "INSERT INTO transactionheader (TransactionId, UserId) VALUES (?, ?)";
            preparedStatement = con.prepareStatement(headerQuery);
            preparedStatement.setString(1, tId);
            preparedStatement.setString(2, uId);
            preparedStatement.executeUpdate();

            String detailQuery = "INSERT INTO transactiondetail (TransactionId, PackageId, Quantity) VALUES (?, ?, ?)";
            for (TransactionDetail td : details) {
                preparedStatement = con.prepareStatement(detailQuery);
                preparedStatement.setString(1, td.gettId());
                preparedStatement.setString(2, td.getpId());
                preparedStatement.setInt(3, td.getQty());
                preparedStatement.executeUpdate();
            }
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean clearCart(String uId) {
        try {
            String query = "DELETE FROM cart WHERE UserId = ?";
            preparedStatement = con.prepareStatement(query);
            preparedStatement.setString(1, uId);
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean addHolidayPackage(HolidayPackage p) {
        try {
            String query = "INSERT INTO msholidaypackage (PackageId, PackageName, PackageDescription, Destination, Price) VALUES (?, ?, ?, ?, ?)";
            preparedStatement = con.prepareStatement(query);
            preparedStatement.setString(1, p.getPId());
            preparedStatement.setString(2, p.getPName());
            preparedStatement.setString(3, p.getPDesc());
            preparedStatement.setString(4, p.getPDest());
            preparedStatement.setInt(5, p.getPPrice());
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateHolidayPackage(HolidayPackage p) {
        try {
            String query = "UPDATE msholidaypackage SET PackageName=?, PackageDescription=?, Destination=?, Price=? WHERE PackageId=?";
            preparedStatement = con.prepareStatement(query);
            preparedStatement.setString(1, p.getPName());
            preparedStatement.setString(2, p.getPDesc());
            preparedStatement.setString(3, p.getPDest());
            preparedStatement.setInt(4, p.getPPrice());
            preparedStatement.setString(5, p.getPId());
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteHolidayPackage(String pId) {
        try {
            String query = "DELETE FROM msholidaypackage WHERE PackageId = ?";
            preparedStatement = con.prepareStatement(query);
            preparedStatement.setString(1, pId);
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<TransactionDisplay> getAllTransactionDisplays() {
        List<TransactionDisplay> transactions = new ArrayList<>();
        try {
            String query = "SELECT th.TransactionId, th.UserId, td.PackageId, td.Quantity FROM transactionheader th JOIN transactiondetail td ON th.TransactionId = td.TransactionId";
            preparedStatement = con.prepareStatement(query);
            rs = preparedStatement.executeQuery();
            while (rs.next()) {
                transactions.add(new TransactionDisplay(
                    rs.getString("TransactionId"),
                    rs.getString("UserId"),
                    rs.getString("PackageId"),
                    rs.getInt("Quantity")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return transactions;
    }
} 
