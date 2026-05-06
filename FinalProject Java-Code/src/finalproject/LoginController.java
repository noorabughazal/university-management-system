package finalproject;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.scene.control.CheckBox;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javax.swing.JOptionPane;

public class LoginController implements Initializable {
    // 
    public static String USER_ID;
    @FXML
    private TextField id_number_txt;
    @FXML
    private PasswordField password_txt;
    @FXML
    private CheckBox admin_login;
    @FXML
    private Button login_btn; 

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            Connection conn = DatabaseConnect.connDB();
            System.out.println(conn);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(LoginController.class.getName()).log(Level.SEVERE, null, ex);
        }
        //عملية ادخال بيانات بناخد من كل نوع ال اوبجكت تاعه 
        id_number_txt.setText("");
        password_txt.setText("");
        admin_login.setSelected(false);
        //هنا الفولس قيمة افتراضية 
    }
    /* بنشوف هل احنا عاملين صح في الاتشك بوكس انه يدخل ك ادمن او مانيجر
    لو مش عاملين صح على الاتشك بوكس معناها انه ادخل ع معيد */ 
    
    public void loginButtonClicked(ActionEvent actionEvent) throws ClassNotFoundException, IOException {
        Connection conn = DatabaseConnect.connDB();
        System.out.println(conn);
        //هاي اخدناها بالداتا بيز بكون داخلها عمليات السليكشن و الابديت و بنعمل تنفيذ للكويري
        PreparedStatement pst;
        ResultSet rs;
        boolean found = false;
        boolean isAdmin = false;
        String log = "";
        if (admin_login.isSelected()) {
            //لو محطوط صح في الاتشكبوكس معناها اعملي سلكت من المانيجر
            //الاستفهام انه جيبهم من جدولهم يعني من التكست فيلد الخاصة فيهم
            
            log = "select * from mang.manager where manager_number = ? and password = ?";
            try {
                pst = conn.prepareStatement(log);
                pst.setString(1, id_number_txt.getText());
                pst.setString(2, password_txt.getText());
                rs = pst.executeQuery();
                if (rs.next()) {
                    /* يعني هل في بيانات او ما في بيانات
                    لو كان مرجع بيانات يعني صحيح في بيانات بجدول المانيجر
                    ح يحكي  فاوند ترو و الادمن ترو
                    
                    */
                    USER_ID = id_number_txt.getText();
                    found = true;
                    isAdmin = true;//هنا ترو عشان يحولنا ع الصفحة الي وراها 
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, e);
            }
            
            /*هنا لو ما اتحقق الشرط الي فوق يعني انه ما في صح في الاتشكبوكس معناها ادخل ك معيد 
            و هات المعلومات من الجدول الخاص في المعيدين
            */
        } else {
            log = "select * from mang.assistants where assistant_number = ? and password = ?";
            try {
                pst = conn.prepareStatement(log);
                pst.setString(1, id_number_txt.getText());
                pst.setString(2, password_txt.getText());
                rs = pst.executeQuery();
                if (rs.next()) {
                    USER_ID = id_number_txt.getText();
                    found = true;
                }
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, e);
                System.out.println(e);
            }
        }
//هنا اذا كان الادمن ترو  و از ادمن ترو معناها ادخل ك ادمن على صفحة ادمن هوم
if (found && isAdmin) {
            System.out.println("Login Don Admin");
            Stage primaryStage = new Stage();
            Stage currentStage = (Stage) login_btn.getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("AdminHome.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);
            primaryStage.setScene(scene);
            primaryStage.setTitle("Attendance Management");
            primaryStage.setResizable(false);
            primaryStage.iconifiedProperty();
            Image icon = new Image(getClass().getResourceAsStream("img/icon.jpg"));
            primaryStage.getIcons().add(icon);
            currentStage.close();
            primaryStage.show();
//هنا لو الادمن ترو بس از ادمن منفية يعني معناها انه ح يدخل ك معيد ف ح يبعتني لشاشة اسستنت هوم
        } else if (found && !isAdmin) {
            System.out.println("Login Don User");
            System.out.println("Login Don Admin");
            Stage primaryStage = new Stage();
            Stage currentStage = (Stage) login_btn.getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("AssistantsHome.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);
            primaryStage.setScene(scene);
            primaryStage.setTitle("Attendance Management");
            primaryStage.setResizable(false);
            primaryStage.iconifiedProperty();
            Image icon = new Image(getClass().getResourceAsStream("img/icon.jpg"));
            primaryStage.getIcons().add(icon);
            currentStage.close();
            primaryStage.show();
        } else {
            JOptionPane.showMessageDialog(null, "Id Number or Password is not corrcet!");
        }
    }
;

}
