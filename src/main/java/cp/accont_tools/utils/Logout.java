package cp.accont_tools.utils;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

//import java.util.Date;
import javax.swing.JOptionPane;

import org.springframework.stereotype.Service;

@Service
public class Logout {

    public Logout() {
    }
    
    
    public boolean listWriter(List<String> list, String fileName) {
    	
    	try {
			FileWriter writer = new FileWriter(fileName);
			for(String s : list) {
				writer.write(s+System.lineSeparator());
			}
			writer.close();
		} catch (IOException e) {			
			e.printStackTrace();
			return false;
		}
    	return true;
    }
    
    public void outList(List<String> list, String path){
        
        try {
            FileWriter writer = new FileWriter(path);
            for(String str : list){
                writer.write(str+System.lineSeparator());
            }
            writer.close();
        } catch (IOException ex) {
            Logger.getLogger(Logout.class.getName()).log(Level.SEVERE, null, ex);
        	
        }
        
    }    
    
    

    public void outLog(String text) {
        try (FileWriter writer = new FileWriter("log.txt", true)) {
            writer.append(System.getProperty("line.separator"));
            writer.append(" ");
            writer.write(text);
            writer.append(";");
            writer.flush();

        } catch (IOException ex) {
            System.out.println(ex.getMessage());
            this.outLog(ex.getMessage());
        }
    }

    public void outInfo(String info, String fileName) {
        try (FileWriter writer = new FileWriter(fileName, false)) {
            //Date date = new Date();
            writer.append(System.getProperty("line.separator"));
            //writer.append(date.toString());
            writer.append(new Give().getDateTime(new Date(), 2));
            writer.append(" ");
            writer.write(info);
            //writer.append(";");
            writer.flush();
        } catch (IOException ex) {
            this.outLog(ex.getMessage());
        }
    }
    
    public void messenger(String text){
        JOptionPane.showMessageDialog(null, text);
    }

    public Integer confirm(String text, String title, String[] buttons){
        
        int i = JOptionPane.showOptionDialog(null, text, title,JOptionPane.OK_CANCEL_OPTION, JOptionPane.INFORMATION_MESSAGE, null, buttons, buttons[0]);
        //int i = JOptionPane.showConfirmDialog(null, text, title, JOptionPane.OK_CANCEL_OPTION);
        System.out.println(i);
        return i;
    }
    
    public static void main(String[] args) {
        Logout l = new Logout();
        String[] buttons = null;
        l.confirm("sdfsdf", "аопавопл",buttons );
    }

}
