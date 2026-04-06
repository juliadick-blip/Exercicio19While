/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.exercicio19while;

import javax.swing.JOptionPane;

/**
 *
 * @author Julia
 */
public class Exercicio19while {

    public static void main(String[] args) {
        int i=0;
        int n = Integer.parseInt(JOptionPane.showInputDialog("Digite o número de vezes:"));
        String frase = JOptionPane.showInputDialog("Digite a frase:");
        
        while (i < n) {
            System.out.println("frase: " + frase);
            i++;
        }
    }
}
