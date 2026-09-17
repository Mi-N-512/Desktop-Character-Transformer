/*Contributor 06/08/21
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package convertchars;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class ConvertChars {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
          char ch = JOptionPane.showInputDialog ("Enter a character").toUpperCase().charAt(0);
         while (Character.isLetterOrDigit(ch) || Character.isWhitespace(ch))
         {
            if (Character.isLetter (ch))
            {
                System.out.println ("Character in upper case: " + Character.toUpperCase(ch));
            } 
            else
            if (Character.isDigit (ch))
            {              int num = Character.getNumericValue(ch);  
            System.out.println ("Square root of the number: "+Math.sqrt(num)); 
            }  
         else
                  if (Character.isWhitespace(ch))
                  {
                      System.out.println ("Unicode value:" +(int) ch );  
                  }     
            ch = JOptionPane.showInputDialog ("Enter a character").toLowerCase().charAt(0);
        
        
    }
    
    }
}