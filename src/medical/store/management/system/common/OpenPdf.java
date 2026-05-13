/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package medical.store.management.system.common;

import java.io.File;
import javax.swing.JOptionPane;
import medical.store.management.system.dao.PharmacyUtils;

/**
 *
 * @author LENOVO
 */
public class OpenPdf {
    public static void openById(String id) {
        try {
            if(new File(PharmacyUtils.billPath + id + ".pdf").exists()){
                Process p = Runtime
                        .getRuntime()
                        .exec("rundll32 url.dll,FileProtocolHandler " + PharmacyUtils.billPath + "" + id + ".pdf");
            } else {
                JOptionPane.showMessageDialog(null, "File does not exist.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
        }
    }
}
