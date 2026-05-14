/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gestorbancos;

import gestorbancos.vista.Login;
import gestorbancos.vista.Principal;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author mayno
 */
public class GestorBancos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Runnable mRun = () -> {
            Login mLogin = new Login();
            mLogin.setVisible(true);
            
            try {
                Thread.sleep(5000);
            } catch (InterruptedException ex) {
                Logger.getLogger(GestorBancos.class.getName()).log(Level.SEVERE, null, ex);
            }
            
            mLogin.dispose();
            
            Principal Principal = new Principal();
            Principal.setVisible(true);
            
        };
        
        Thread mHiloLogin = new Thread(mRun);
        mHiloLogin.start();
    }
    
}
