package newpackage;


import View.Helicopters;
import View.MainController;
import View.Submarine;
import View.Tank;
import com.formdev.flatlaf.FlatLightLaf;
import java.util.ArrayList;
import java.util.Set;

public class Runner {

    private ArrayList<superClass> frameList = new ArrayList<>();
    public superClass tank;
    public superClass helicopters;
    public superClass submarine;

    public void setVisible(boolean b) {
        for (superClass sClass : frameList) {
            sClass.setVisible(b);
        }
    }
    
    public void setChangeValue(int value) {
        for (superClass sClass : frameList) {
            sClass.valueChange(value);       
        }
    }
    
    public void setChangeStrength(int value) {
        for (superClass sClass : frameList) {
            sClass.strengthChange(value);
        }
    }
    

    public void setMessage(String s){
        for (superClass aClass : frameList) {
            aClass.setText(s);
        }
    }
    
    public void changeStatus(boolean b) {
        for (superClass sClass : frameList) {
            sClass.changeClearstatus(b);
        }
    }
    

    public static void main(String[] args) {
        Runner r = new Runner();
        FlatLightLaf.setup();
        
        MainController mainController = new MainController(r);
        r.tank =new Tank(r,mainController);
        r.helicopters = new Helicopters(r,mainController);
        r.submarine = new Submarine(r,mainController);
        
        r.frameList.add(r.tank);
        r.frameList.add(r.helicopters);
        r.frameList.add(r.submarine);
        
        mainController.setVisible(true);
         
        r.setVisible(true);
             

    }
}
