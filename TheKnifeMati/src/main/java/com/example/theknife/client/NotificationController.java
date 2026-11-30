package com.example.theknife.client;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;

public class NotificationController {
   @FXML
   private Label textOperazione;

   @FXML 
   private AnchorPane fxPopUp;

   private Color color = Color.web("#0d47a1");
   private String text = "Operazione avvenuta con successo!";

   public void setUp(){
      textOperazione.setTextFill(color);
      textOperazione.setText(text);
   }
   public void setText(String str){
      textOperazione.setText(str);
   }
   public void setColor(Color c){
      textOperazione.setTextFill(c);
   }

   @FXML
   public void initialize() {}
}
