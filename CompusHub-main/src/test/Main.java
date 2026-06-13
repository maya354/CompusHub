package test;

import Model.FileManager;
import View.LoginPage;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            e.printStackTrace();
        }

        FileManager fileManager = new FileManager();
        new LoginPage(fileManager);
    }
}