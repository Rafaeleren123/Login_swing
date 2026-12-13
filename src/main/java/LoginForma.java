import javax.swing.*;

import com.formdev.flatlaf.FlatDarculaLaf;

public class LoginForma extends JFrame{
    private JPanel panelPrincipal;
    private JTextField usuarioTexto;
    private JPasswordField contraseñaTexto;
    private JButton enviarButton;

    private String USUARIO = "Tomas";
    private String CONTRASEÑA = "admin";

    public LoginForma(){
        enviarButton.addActionListener(e -> validar());
    }

    public void inicializar(){
        setContentPane(panelPrincipal);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setSize(900, 600);
        setLocationRelativeTo(null);
    }

    private void validar(){
        String usuarioTexto = this.usuarioTexto.getText();
        String contraseñaTexto = new String(this.contraseñaTexto.getPassword());

        if(usuarioTexto.equals(USUARIO) && contraseñaTexto.equals(CONTRASEÑA)){
            mostrarMensaje("Bienvenido");
        }else if(usuarioTexto.equals(USUARIO)){
            mostrarMensaje("Contraseña de usuario incorrecto.");
        } else if (contraseñaTexto.equals(CONTRASEÑA)) {
            mostrarMensaje("Nombre de usuario incorrecto.");
        }else{
            mostrarMensaje("Datos incorrectos.");
        }
    }

    private void mostrarMensaje(String mensaje){
        JOptionPane.showMessageDialog(this, mensaje);
    }

    public static void main(String[] args) {
        FlatDarculaLaf.setup(); // cambia el look and feel a modo oscuro
        LoginForma loginForma = new LoginForma();

        loginForma.inicializar();
    }
}
