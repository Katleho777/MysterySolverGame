/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.javadetect;

import java.util.*;
import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.io.*;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author OEM
 */
public class JavaDetect {

    private static class Clue {

        public Clue() {
        }

        private String getDescription() {
            return null;
        }
    }
    
   public class JButtonWindow{
    public static void main(String[] args){
        var frame = new JFrame("Java Detective");
        var text = new JTextField(20);
        var button = new JButton("Click me");
        var panel = new JPanel();
        panel.add(text);
        panel.add(button);
        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
    
    interface OnSaveCallback{
      void onSuccess(String name); //Show message, updateUI
      void onFailure(String error); //Show alert entry, retry logic
    }
    
    interface OnReadCacllback{
       void onContactRead(String name, String[] args); //Print to console, add to table, export, etc
    }
    
    
    enum Difficulty {
       EASY, MEDIUM, HARD;
    }
    
    private List<Clue> clues;
    private Map<String, Boolean> suspectQuestioned;
    private Difficulty difficulty;
    
    public JavaDetect(){
      clues = new ArrayList<>();
      suspectQuestioned = new HashMap<>();
      difficulty = Difficulty.MEDIUM; //default
    }
    
    public void loadCluesFromFile(String filePath){
      try (BufferedReader reader = new BufferedReader(new FileReader(filePath))){
        String line;
        while((line = reader.readLine()) != null){
          // TODO: Parse clue format, e.g., "Clue description|true"
          // Split and create Clue object, then add to clues list
        }
      }catch (IOException e){
        System.out.println("Error reading clues file: " + e.getMessage());
      }
    }
    
    public void showClues(){
      for (Clue clue : clues){
          System.out.println("-" + clue.getDescription());
      }
    }
    
    public void questionSuspect(String name){
      if(suspectQuestioned.containsKey(name)){
        suspectQuestioned.put(name,true);
         // TODO : Simulate suspect response
         System.out.println(name + "has been questioned.");
      }else{
         System.out.println(name + "was already questioned.");
      }
    }
    
    public void makeAccusation(String name){
        // TODO: Evaluate based on clues and suspect info
        System.out.println("You accused: " + name);
    }
    
    public void setDifficulty(Difficulty difficulty){
         this.difficulty = difficulty;
    }
    
    public static void main(String[] args){
        JavaDetect game = new JavaDetect();
        game.loadCluesFromFile("data/clues.txt");
        // TODO: Add menu loop with options to view cles,question suspects, make accusations and set difficulty.
    }

}
