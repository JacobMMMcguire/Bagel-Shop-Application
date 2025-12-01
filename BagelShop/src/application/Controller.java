package application;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.*;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class Controller {
	
	@FXML
	RadioButton radBagelNone;
	@FXML
	RadioButton radWhite;
	@FXML
	RadioButton radWheat;
	@FXML
	RadioButton radCoffeeNone;
	@FXML
	RadioButton radCoffeeRegular;
	@FXML
	RadioButton radCappaccino;
	@FXML
	RadioButton radCafeAuLait;
	@FXML
	CheckBox chkCreamCheese;
	@FXML
	CheckBox chkButter;
	@FXML
	CheckBox chkBlueberryJam;
	@FXML
	CheckBox chkRaspberryJam;
	@FXML
	CheckBox chkPeachJelly;
	@FXML
	Label lblSubtotal;
	@FXML
	Label lblSalesTax;
	@FXML
	Label lblTotalSale;
	@FXML 
	Button btnCalculate;
	@FXML 
	Button btnReset;
	@FXML 
	Button btnExit;
	@FXML 
	Button btnPrintRecieptFile;
	@FXML 
	Button btnPrintRecieptPrinter;
	@FXML
	TextField whiteQuantity;
	@FXML
	TextField wheatQuantity;
	@FXML
	TextField regularCoffeeQuantity;
	@FXML
	TextField cappaccinoQuantity;
	@FXML
	TextField cafeAuLaitQuantity;
	@FXML
	ToggleGroup bagel;
	@FXML
	ToggleGroup coffee;
	@FXML
	AnchorPane scenePane;
	
	Stage stage;
	double bagelCost, coffeeCost, toppingCost, tax;
	String currentBagel, currentCoffee, currentToppings = "";
	
	public void btnExit_Click(ActionEvent e) {
		
		stage = (Stage) scenePane.getScene().getWindow();
		stage.close();
	}
	
	public void resetBagels() {
		
		whiteQuantity.setText("");
		wheatQuantity.setText("");
		
		radBagelNone.setSelected(true);
		currentBagel = "";
		
	}
	
	public void setWhiteQuantity() {
		
		wheatQuantity.setText("");
		whiteQuantity.setText("1");
		currentBagel = "White Bagel";
		
	}
	
	public void setWheatQuantity() {
		
		whiteQuantity.setText("");	
		wheatQuantity.setText("1");
		currentBagel = "Wheat Bagel";
	}
	
	
	public double bagelCost() {
		
		bagelCost = 0;
		
		if(radBagelNone.isSelected()) {
			
			bagelCost = 0;
			
		}else if(radWhite.isSelected()) {
			
			bagelCost = 1.25 * Integer.parseInt(whiteQuantity.getText());
			
		}else if(radWheat.isSelected()) {
			
			bagelCost = 1.50 * Integer.parseInt(wheatQuantity.getText());
			
		}
		
		return bagelCost;
		
	}
	
	public void resetCoffee() {
		
		regularCoffeeQuantity.setText("");
		cappaccinoQuantity.setText("");
		cafeAuLaitQuantity.setText("");
		currentCoffee = "";
		
		radCoffeeNone.setSelected(true);
		
	}
	
	public void setRegularCoffeeQuantity() {
		
		cappaccinoQuantity.setText("");
		cafeAuLaitQuantity.setText("");
		regularCoffeeQuantity.setText("1");
		currentCoffee = "Regular Coffee";
			
	}
	
	public void setCappaccinoQuantity() {
		
		regularCoffeeQuantity.setText("");
		cafeAuLaitQuantity.setText("");
		cappaccinoQuantity.setText("1");
		currentCoffee = "Cappaccino";
			
	}
	
	public void setCafeAuLaitQuantity() {
		
		regularCoffeeQuantity.setText("");
		cappaccinoQuantity.setText("");
		cafeAuLaitQuantity.setText("1");
		currentCoffee = "Cafe Au Lait";
	}
	
	public double coffeeCost() {
		
		if(radCoffeeNone.isSelected()) {
			
			coffeeCost = 0;
			
		}else if(radCoffeeRegular.isSelected()) {
			
			coffeeCost = 1.25 * Integer.parseInt(regularCoffeeQuantity.getText());
			
		}else if(radCappaccino.isSelected()) {
			
			coffeeCost = 2.00 * Integer.parseInt(cappaccinoQuantity.getText());
			
		}else if(radCafeAuLait.isSelected()) {
			
			coffeeCost = 1.75 * Integer.parseInt(cafeAuLaitQuantity.getText());
			
		}
		
		return coffeeCost;
		
	}
	
	public double toppingCost() {
		
		toppingCost = 0;
		
		if(chkCreamCheese.isSelected()) {
			
			toppingCost += .50;
			
		}
		if(chkButter.isSelected()) {
			
			toppingCost += .25;
			
		}
		if(chkBlueberryJam.isSelected()) {
	
			toppingCost += .75;	
			
		}
		if(chkRaspberryJam.isSelected()) {
			
			toppingCost += .75;	
			
		}
		if(chkPeachJelly.isSelected()) {
			
			toppingCost += .75;	
			
		}
		
		return toppingCost;
		
	}
	
	public String toppingList() {
		
		String toppingList = String.format(
				
			"""
				
			"""	
		
		);
		
		if(chkCreamCheese.isSelected()) {
			
			toppingList += "Cream Cheese		$.50\n";
			
		}
		if(chkButter.isSelected()) {
			
			toppingList += "Butter			$.25\n";
			
		}
		if(chkBlueberryJam.isSelected()) {
	
			toppingList += "Blueberry Jam		$.75\n";
			
		}
		if(chkRaspberryJam.isSelected()) {
			
			toppingList += "Raspberry Jam		$.75\n";
			
		}
		if(chkPeachJelly.isSelected()) {
			
			toppingList += "Peach Jelly			$.75\n";
			
		}
		
		return toppingList;
		
	}
	
	public void resetToppings() {
			
		chkButter.setSelected(false);
		chkCreamCheese.setSelected(false);
		chkBlueberryJam.setSelected(false);
		chkRaspberryJam.setSelected(false);
		chkPeachJelly.setSelected(false);
		
		
		
	}
	
	public void resetPrice() {
		
		bagelCost = 0;
		coffeeCost = 0;
		toppingCost = 0;
		tax = 0;
		
		
	}
	
	public void resetForm() {
		
		resetBagels();
		resetCoffee();
		resetToppings();
		resetPrice();
		
		lblSubtotal.setText("");
		lblSalesTax.setText("");
		lblTotalSale.setText("");
		
	}
	
	public void btnCalculate_Click() {
		
		double subtotal = Math.round((bagelCost() + coffeeCost() + toppingCost()) * 100.00) / 100.00;
		double salesTax = Math.round((subtotal*0.13) * 100.00) / 100.00;
		double totalSale = Math.round((subtotal + salesTax) * 100.00) / 100.00;
		
		lblSubtotal.setText("$" + String.valueOf(subtotal));
		lblSalesTax.setText("$" + String.valueOf(salesTax));
		lblTotalSale.setText("$" + String.valueOf(totalSale));
		
		
	}
	
	public String getCurrentBagelQuantity() {
		
		RadioButton selectedBagel = (RadioButton) bagel.getSelectedToggle();
		String selectedBagelName =  selectedBagel.getText(); 
		String currentQuantity = "";
		
		if(selectedBagelName.equals("White ($1.25)")) {
			
			currentQuantity = whiteQuantity.getText();
			
		}else if(selectedBagelName.equals("Whole Wheat ($1.50)")) {
			
			currentQuantity = whiteQuantity.getText();
			
		}
		
		return currentQuantity;
		
	}
	
	public double getCurrentBagelPrice() {
		
		RadioButton selectedBagel = (RadioButton) bagel.getSelectedToggle();
		String selectedBagelName =  selectedBagel.getText(); 
		double currentPrice = 0.00;
		double quantity = Double.parseDouble(getCurrentBagelQuantity());
		
		if(selectedBagelName.equals("White ($1.25)")) {
			
			currentPrice = quantity * 1.25;
			
		}else if(selectedBagelName.equals("Whole Wheat ($1.50)")) {
			
			currentPrice = quantity * 1.50;
			
		}
		
		
		return currentPrice;
		
	}
	
	public String getCurrentCoffeeQuantity() {
		
		RadioButton selectedCoffee = (RadioButton) coffee.getSelectedToggle();
		String selectedCoffeeName =  selectedCoffee.getText(); 
		String currentQuantity = "";
		
		if(selectedCoffeeName.equals("Regular ($1.25)")) {
			
			currentQuantity = regularCoffeeQuantity.getText();
			
		}else if(selectedCoffeeName.equals("Cappaccino ($2.00)")) {
			
			currentQuantity = cappaccinoQuantity.getText();
			
		}else if(selectedCoffeeName.equals("Cafe Au Lait ($1.75)")) {
			
			currentQuantity = cafeAuLaitQuantity.getText();
			
		}
		
		return currentQuantity;
		
	}
	
	public double getCurrentCoffeePrice() {
		
		RadioButton selectedCoffee = (RadioButton) coffee.getSelectedToggle();
		String selectedCoffeeName =  selectedCoffee.getText(); 
		double quantity = Double.parseDouble(getCurrentCoffeeQuantity());
		double currentPrice = 0.00;
		
		if(selectedCoffeeName.equals("Regular ($1.25)")) {
			
			currentPrice = quantity * 1.25;
			
		}else if(selectedCoffeeName.equals("Cappaccino ($2.00)")) {
			
			currentPrice = quantity * 2.00;
			
		}else if(selectedCoffeeName.equals("Cafe Au Lait ($1.75)")) {
			
			currentPrice = quantity * 1.75;
			
		}
		
		
		return currentPrice;
		
	}
	
	public void printRecieptFile() {
		
		LocalDateTime timestamp = LocalDateTime.now();
		
		String timestampString = timestamp.toString();
		
		String currentBagelQuantity = getCurrentBagelQuantity();
		double currentBagelPrice = getCurrentBagelPrice();
		String currentCoffeeQuantity = getCurrentCoffeeQuantity();
		double currentCoffeePrice = getCurrentCoffeePrice();
		String currentToppings = toppingList();
		
		double subtotal = Math.round((bagelCost() + coffeeCost() + toppingCost()) * 100.00) / 100.00;
		double salesTax = Math.round((subtotal*0.13) * 100.00) / 100.00;
		double totalSale = Math.round((subtotal + salesTax) * 100.00) / 100.00;
		
		String reciept = String.format(
				"""
				************* BAGEL SHOP*************
				%s
				Item:			Qty	Amount
				%s		%s	%.2f
				%s		%s	%.2f
				
				Toppings:
				%s

								-----------
				Pretax Total		%.2f	
				Sales Tax 13%%		%.2f	
				Total Sale   		%.2f	
				*********THANK YOU FOR YOUR ORDER*********
				""", timestampString, 
				currentBagel, currentBagelQuantity, currentBagelPrice,
				currentCoffee, currentCoffeeQuantity, currentCoffeePrice,
				currentToppings,
				subtotal,
				salesTax,
				totalSale);
	
		
		try {
			
			BufferedWriter writer = new BufferedWriter(new FileWriter("Reciept.txt"));
			writer.write(reciept);
			writer.close();
		} catch (IOException e) {
	
			e.printStackTrace();
			
		}
		
	}
	
	
	public void printRecieptPrinter() {
		
		try {
			
			BufferedReader reader = new BufferedReader(new FileReader("Reciept.txt"));
			
			String line;
			
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            
            reader.close();
            
		} catch (FileNotFoundException fnfe) {

			fnfe.printStackTrace();
		}catch (IOException ioe) {

			ioe.printStackTrace();
		}
		
	}
	
}
