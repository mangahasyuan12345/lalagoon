/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mypack;

/**
 *
 * @author andre
 */


import javax.swing.JFrame;

public class main {
    public static void main(String[] args) {

        JFrame frame = new JFrame("PUP LALAGOON");

        frame.setContentPane(new loginpage());
        frame.setSize(1200, 750);
        frame.setMinimumSize(new java.awt.Dimension(900, 600));
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(true);
        frame.setVisible(true);
    }
}



