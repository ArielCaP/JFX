package ec.edu.epn.primerainterfazjfx.controlador;

import ec.edu.epn.primerainterfazjfx.dao.UsuarioDAO;
import ec.edu.epn.primerainterfazjfx.modelo.Usuario;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class LoginController {

    @FXML
    private Button btnIngresar;

    @FXML
    private Label lblMensaje;

    @FXML
    private TextField txtClave;

    @FXML
    private TextField txtUsuario;
    private final UsuarioDAO usuarioDAO= new UsuarioDAO();

    @FXML
    void onIngresarClick(ActionEvent event) {
        try{
            Usuario u= usuarioDAO.login(txtUsuario.getText(), txtClave.getText());

            if(u!=null){
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/bienvenida-view.fxml"));
                Parent root = loader.load();

                Stage stage = (Stage) txtUsuario.getScene().getWindow();
                Scene scene = new Scene(root);
                stage.setTitle("Bienvenida");
                stage.setScene(scene);
                stage.show();
                lblMensaje.setText("Bienvenido, "+u.getNombre());
            }else{
                lblMensaje.setText("Usuario o contraseña incorrectos");
            }
        }catch (SQLException e) {
            lblMensaje.setText("Error de conexion: " + e.getMessage());
        }catch (IOException e){
            lblMensaje.setText("Error "+ e.getMessage());
        }
    }

}

