/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package User_info;

import javax.swing.text.StyledEditorKit;

/**
 *
 * @author khaledsar
 */
public class User {
    private String F_Name;
    private String L_Name;
    private  int Birth_day;
    private  String Gender;
    private  boolean  role ; // 
    private  String status ;

    public User(String F_Name, String L_Name, int Birth_day, String Gender) {
        this.F_Name = F_Name;
        this.L_Name = L_Name;
        this.Birth_day = Birth_day;
        this.Gender = Gender;
    }

    // gender Fmale or male 
    public void setGender(String Gender) {
        this.Gender = Gender;
    }

    public String getGender() {
        return Gender;
    }
    
    
   
   
    
    
    
    
    
    
    
    
    
    
}
