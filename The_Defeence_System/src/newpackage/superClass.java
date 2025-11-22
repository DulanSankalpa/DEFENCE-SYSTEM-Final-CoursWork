/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newpackage;

import java.awt.Color;
import javax.swing.JFrame;


public abstract class superClass extends JFrame{
    abstract public void changeClearstatus(boolean b);
    abstract public void setText(String text);
    abstract public void valueChange(int value);
    abstract public void strengthChange(int value);
    abstract public String sSpinner1Value();
    abstract public String sSpinner2Value();
}
