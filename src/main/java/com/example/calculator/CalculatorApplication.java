package com.example.calculator;

import javafx.animation.PauseTransition;
import javafx.application.Application;
//import javafx.fxml.FXMLLoader;
import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

import javax.swing.*;
import java.io.IOException;
import java.util.Arrays;
import java.util.Stack;

public class CalculatorApplication extends Application {
    final String styles =
                        "-fx-background-color: \n" +
                        "linear-gradient(#f2f2f2, #d6d6d6),\n" +
                        "linear-gradient(#fcfcfc 0%, #d9d9d9 20%, #d6d6d6 100%),\n" +
                        "linear-gradient(#dddddd 0%, #f6f6f6 50%);\n" +
                        "-fx-background-radius: 8,7,6;\n" +
                        "-fx-background-insets: 0,1,2;\n" +
                        "-fx-text-fill: black;\n" +
                        "-fx-effect: dropshadow( three-pass-box , rgba(0,0,0,0.6) , 5, 0.0 , 0 , 1 );" +
                        "-fx-max-width: Infinity;" +
                        "-fx-max-height: Infinity;" +
                        "-fx-font-size: 16;" +
                        "-fx-font-weight: bold";

    final String styles1 =
            "-fx-background-color: \n" +
                    "linear-gradient(#f2f2f2, #d6d6d6),\n" +
                    "linear-gradient(#fcfcfc 0%, #d9d9d9 20%, #d6d6d6 100%),\n" +
                    "linear-gradient(#dddddd 0%, #f6f6f6 50%);\n" +
                    "-fx-background-radius: 8,7,6;\n" +
                    "-fx-background-insets: 0,1,2;\n" +
                    "-fx-text-fill: red;\n" +
                    "-fx-effect: dropshadow( three-pass-box , rgba(0,0,0,0.6) , 5, 0.0 , 0 , 1 );" +
                    "-fx-max-width: Infinity;" +
                    "-fx-max-height: Infinity;" +
                    "-fx-font-size: 16;" +
                    "-fx-font-weight: bold";

    final String hBoxStyles = "-fx-max-width: Infinity;" +
                              "-fx-max-height: Infinity;" +
                              "-fx-font-size: 16;" +
                              "-fx-font-weight: bold";
    final String operators = "+-*/%";
    final String operands = "0123456789";
    String lastBtnAction;
    String infixExpr = "";
    Label output;
    Label expLbl;
    HBox hBox;
    HBox expBox;
    Button bt1;
    Button bt2;
    Button bt3;
    Button bt4;
    Button bt5;
    Button bt6;
    Button bt7;
    Button bt8;
    Button bt9;
    Button bt10;
    Button bt11;
    Button bt12;
    Button bt13;
    Button bt14;
    Button bt15;
    Button bt16;
    Button bt17;
    Button bt18;
    Button bt19;
    GridPane gridPane;
    Button[] buttons = new Button[19];

    private void setlastBtnAction(String val){
        lastBtnAction = val;
    }

    private String getlastBtnAction(){
        return lastBtnAction;
    }

    private Label getOutput() {
        return output;
    }

    private void setOutput(Label output) {
        //output = new Label("0");
        output.setFont(new Font(20));
        output.setTextFill(Color.BLACK);
        this.output = output;
    }

    private Label getExpLbl() {
        return expLbl;
    }

    private void setExpLbl(Label expLbl) {
        this.expLbl = expLbl;
    }

    private HBox getExp() {
        return this.expBox;
    }

    private void setExp() {
        Label output = new Label("");
        setExpLbl(output);
        HBox expBox = new HBox(getExpLbl());
        expBox.setStyle(hBoxStyles);
        HBox.setHgrow(getOutput(), Priority.SOMETIMES);
        expBox.setAlignment(Pos.BOTTOM_RIGHT);
        this.expBox = expBox;
    }

    private Button getBt1() {
        return bt1;
    }

    private void setBt1(Button bt1) {
        this.bt1 = bt1;
        buttons[0] = this.bt1;
        System.out.println(buttons[0]);
    }

    private Button getBt2() {
        return bt2;
    }

    private void setBt2(Button bt2) {
        this.bt2 = bt2;
        buttons[1] = this.bt2;
    }

    private Button getBt3() {
        return bt3;
    }

    private void setBt3(Button bt3) {
        this.bt3 = bt3;
        buttons[2] = this.bt3;
    }

    private Button getBt4() {
        return bt4;
    }

    private void setBt4(Button bt4) {
        this.bt4 = bt4;
        buttons[3] = this.bt4;
    }

    private Button getBt5() {
        return bt5;
    }

    private void setBt5(Button bt5) {
        this.bt5 = bt5;
        buttons[4] = this.bt5;
    }

    private Button getBt6() {
        return bt6;
    }

    private void setBt6(Button bt6) {
        this.bt6 = bt6;
        buttons[5] = this.bt6;
    }

    private Button getBt7() {
        return bt7;
    }

    private void setBt7(Button bt7) {
        this.bt7 = bt7;
        buttons[6] = this.bt7;
    }

    private Button getBt8() {
        return bt8;
    }

    private void setBt8(Button bt8) {
        this.bt8 = bt8;
        buttons[7] = this.bt8;
    }

    private Button getBt9() {
        return bt9;
    }

    private void setBt9(Button bt9) {
        this.bt9 = bt9;
        buttons[8] = this.bt9;
    }

    private Button getBt10() {
        return bt10;
    }

    private void setBt10(Button bt10) {
        this.bt10 = bt10;
        buttons[9] = this.bt10;
    }

    private Button getBt11() {
        return bt11;
    }

    private void setBt11(Button bt11) {
        this.bt11 = bt11;
        buttons[10] = this.bt11;
    }

    private Button getBt12() {
        return bt12;
    }

    private void setBt12(Button bt12) {
        this.bt12 = bt12;
        buttons[11] = this.bt12;
    }

    private Button getBt13() {
        return bt13;
    }

    private void setBt13(Button bt13) {
        this.bt13 = bt13;
        buttons[12] = this.bt13;
    }

    private Button getBt14() {
        return bt14;
    }

    private void setBt14(Button bt14) {
        this.bt14 = bt14;
        buttons[13] = this.bt14;
    }

    private Button getBt15() {
        return bt15;
    }

    private void setBt15(Button bt15) {
        this.bt15 = bt15;
        buttons[14] = this.bt15;
    }

    private Button getBt16() {
        return bt16;
    }

    private void setBt16(Button bt16) {
        this.bt16 = bt16;
        buttons[15] = this.bt16;
    }

    private Button getBt17() {
        return bt17;
    }

    private void setBt17(Button bt17) {
        this.bt17 = bt17;
        buttons[16] = this.bt17;
    }

    private Button getBt18() {
        return bt18;
    }

    private void setBt18(Button bt18) {
        this.bt18 = bt18;
        buttons[17] = this.bt18;
    }

    private Button getBt19() {
        return bt19;
    }

    private void setBt19(Button bt19) {
        this.bt19 = bt19;
        buttons[18] = this.bt19;
    }

    private HBox gethBox() {
        return this.hBox;
    }

    private void sethBox() {
        Label output = new Label("0");
        setOutput(output);
        this.hBox = new HBox(getOutput());
        this.hBox.setStyle(hBoxStyles);
        HBox.setHgrow(getOutput(), Priority.SOMETIMES);
        this.hBox.setAlignment(Pos.BOTTOM_RIGHT);
    }

    private int comparePrecedence(String operator1, String operator2){

        /* return 0  : when both operators have equal precedence
        *  return -1 : when stack peek element has higher precedence than current operator in input.
        *  return 1  : when stack peek element has lesser precedence than current operator in input.*/

        if (operator1.equals(operator2) ||
                (operator1.equals("+") && (operator2.equals("-"))) ||
                (operator1.equals("-") && (operator2.equals("+"))) ||
                (operator1.equals("*") && (operator2.equals("/") || operator2.equals("%"))) ||
                (operator1.equals("/") && (operator2.equals("*") || operator2.equals("%"))) ||
                (operator1.equals("%") && (operator2.equals("*") || operator2.equals("/")))){
            return 0;
        }
        else if ((operator1.equals("+") || operator1.equals("-")) &&
                 ((operator2.equals("*")) || operator2.equals("-") || operator1.equals("%"))){
            return -1;
        }
        else {
            return 1;
        }
    }
    private String convertToPostFixExpr(String expr){
        StringBuilder postFixExpr = new StringBuilder();
        Stack<String> stack = new Stack<>();
        int n = 1, i = 0;

        for (int j = 0; j < expr.length(); j++){
            if (expr.charAt(j) == ' '){
                n++;
            }
        }
        System.out.println("n : " + n);
        String[] exprArr = new String[n];

        exprArr = expr.split(" ");
        while (i < n){
            if (exprArr[i].equals("+") || exprArr[i].equals("-") ||
                exprArr[i].equals("*") || exprArr[i].equals("/") ||
                exprArr[i].equals("%")){
                if ((stack.isEmpty()) ||
                     ((!stack.isEmpty()) && (comparePrecedence(exprArr[i], stack.peek()) == 1))){
                    stack.push(exprArr[i]);
                }
                else { //operator on top of stack has higher precedence or equal precedence.
                    while (!stack.isEmpty() &&
                            ((comparePrecedence(exprArr[i], stack.peek()) == 0) ||
                             (comparePrecedence(exprArr[i], stack.peek()) == -1))){
                        String str = stack.pop();
                        postFixExpr.append(str + " ");
                    }
                    stack.push(exprArr[i]);
                }
            }
            else {
                postFixExpr.append(exprArr[i] + " ");
            }
            i++;
        }
        while (!stack.isEmpty()){
            String str = stack.pop();
            postFixExpr.append(str + " ");
        }
        return postFixExpr.toString().stripTrailing();
    }

    private String calculate(String expr) throws ArithmeticException{
        try {
            Stack<Double> stack = new Stack<>();
            int count = 1;
            double result1 = 0.0;
            long result2 = 0L;

            for (int j = 0; j < expr.length(); j++) {
                if (expr.charAt(j) == ' ') {
                    count++;
                }
            }
            String[] exprArr = new String[count];
            exprArr = expr.split(" ");
            System.out.println(Arrays.toString(exprArr));
            for (int i = 0; i < exprArr.length; i++) {

                if (operators.contains(exprArr[i])) {
                    Double value2 = stack.pop();
                    Double value1 = stack.pop();
                    Double res = 0.0;
                    String op = exprArr[i];

                    switch (op) {
                        case "+":
                            res = value1 + value2;
                            break;
                        case "-":
                            res = value1 - value2;
                            break;
                        case "*":
                            res = value1 * value2;
                            break;
                        case "/":
                            res = value1 / value2;
                            break;
                        case "%":
                            res = value1 % value2;
                            break;
                    }
                    stack.push(res);
                } else {
                    stack.push(Double.valueOf(exprArr[i]));
                }
            }
            result1 = stack.pop();
            String[] temp = String.valueOf(result1).split("\\.");
            System.out.println(Arrays.toString(temp));
            return (expr.contains(".") || (Double.valueOf(temp[1]) > 0)) ? String.valueOf(result1) : String.valueOf((long) result1);
        }
        catch (ArithmeticException e){
            throw e;
        }
    }

    private void checkAndProcessButtonAction(Button bt){
        Label lbl = getExpLbl();
        String exp = lbl.getText();
        String buttonValue = bt.getText();
        String lastChar = null;
        String result = "";

        if (getlastBtnAction() == "="){
            expLbl.setText("");
            infixExpr = "";
            //System.out.println("result: " + result);
            Label output = getOutput();
            output.setText("0");
            setOutput(output);
            lbl = getExpLbl();
            exp = lbl.getText();
            setlastBtnAction("");
        }

        if (exp.length() != 0){
            lastChar = String.valueOf(exp.charAt(exp.length()-1));
        }

        if (exp.length() == 0){
            if (operands.contains(buttonValue)){
                System.out.println("CASE1");
                exp+=buttonValue;
                expLbl.setText(exp);
                infixExpr += buttonValue;
            }
        }
        else if ((lastChar != null) && (operators.contains(lastChar)) && (operands.contains(buttonValue))){ //1+2
            System.out.println("CASE2");
            exp+=buttonValue;
            expLbl.setText(exp);
            infixExpr += buttonValue;
        }
        else if ((lastChar != null) && (operands.contains(lastChar)) &&
                (operators.contains(buttonValue) || (buttonValue == ".") || (operands.contains(buttonValue))) ){ //1. or 1+ or 11
            System.out.println("CASE3");
            if ((buttonValue == ".") && (exp.contains("."))){
                return;
            }
            exp+=buttonValue;
            expLbl.setText(exp);
            if (operators.contains(buttonValue)){
                infixExpr = infixExpr + " " + buttonValue + " ";
            }
            else {
                infixExpr += buttonValue;
            }
        }
        else if ((lastChar != null) && (lastChar.equals(".")) && (operands.contains(buttonValue))){ //1.1
            System.out.println("CASE4");
            exp+=buttonValue;
            expLbl.setText(exp);
            infixExpr += buttonValue;
        }
        else if ((buttonValue.equals("=") && (lastChar != null) && (operands.contains(lastChar)))){ // 1+2=
            System.out.println("CASE5");
            System.out.println("do calc");
            System.out.println("infix expr: " + infixExpr);
            String postfixExpr = convertToPostFixExpr(infixExpr);
            System.out.println("postfix expr: " + postfixExpr);
            try {
                result = calculate(postfixExpr);
            }
            catch (ArithmeticException e){
                result = "Cannot divide by zero";
                postfixExpr = "";
                infixExpr = "";
            }
            //expLbl.setText("");
            //infixExpr = "";
            System.out.println("result: " + result);
            Label output = getOutput();
            output.setText(result);
            setOutput(output);
            //Set last button action
            setlastBtnAction(bt.getText());
        }
        else if (buttonValue.equals("CE")){ // removes current exp
            expLbl.setText("");
            infixExpr = "";
            Label output = getOutput();
            output.setText("0");
            setOutput(output);
        }
        else if (buttonValue.equals("C")) { //clear last given user input
            exp = exp.substring(0, exp.length()-1);
            expLbl.setText(exp);
            if (infixExpr.charAt(infixExpr.length()-1) == ' '){
                infixExpr = infixExpr.substring(0, infixExpr.length()-3);
            }
            else {
                System.out.println("before: " + infixExpr);
                infixExpr = infixExpr.substring(0, infixExpr.length()-1);
                System.out.println("after: " + infixExpr);
            }
        } else {
            //Invalid case. Do nothing
        }
    }

    private void changeButtonColourOnClick(){
        /*PauseTransition pause = new PauseTransition(
                Duration.seconds(0.5)
        );*/
        PauseTransition pause = new PauseTransition(
                Duration.seconds(0.1)
        );
        for (int i = 0; i < 19; i++){
            Button bt = buttons[i];
            bt.setOnAction((ActionEvent e) -> {
                bt.setStyle("");
                bt.setStyle(styles1);
                pause.setOnFinished(event -> {
                    bt.setStyle("");
                    bt.setStyle(styles);
                    checkAndProcessButtonAction(bt);
                });
                pause.play();
            });
        }
    }

    private GridPane createGridPane(){
        gridPane = new GridPane();
        gridPane.add(getExp(), 0, 0, 4, 1);
        GridPane.setHgrow(getExp(), Priority.ALWAYS);
        GridPane.setVgrow(getExp(), Priority.ALWAYS);
        gridPane.add(gethBox(), 0, 1, 4 ,1);
        GridPane.setHgrow(gethBox(), Priority.ALWAYS);
        GridPane.setVgrow(gethBox(), Priority.ALWAYS);
        gridPane.add(getBt19(), 3, 2, 1, 1);
        GridPane.setHgrow(getBt19(), Priority.ALWAYS);
        GridPane.setVgrow(getBt19(), Priority.ALWAYS);
        gridPane.add(getBt18(), 2, 2, 1, 1);
        GridPane.setHgrow(getBt18(), Priority.ALWAYS);
        GridPane.setVgrow(getBt8(), Priority.ALWAYS);
        gridPane.add(getBt17(), 1, 2, 1, 1);
        GridPane.setHgrow(getBt17(), Priority.ALWAYS);
        GridPane.setVgrow(getBt17(), Priority.ALWAYS);
        gridPane.add(getBt16(), 0, 2, 1, 1);
        GridPane.setHgrow(getBt16(), Priority.ALWAYS);
        GridPane.setVgrow(getBt16(), Priority.ALWAYS);
        gridPane.add(getBt15(), 3, 3, 1, 1);
        GridPane.setHgrow(getBt15(), Priority.ALWAYS);
        GridPane.setVgrow(getBt15(), Priority.ALWAYS);
        gridPane.add(getBt14(), 2, 3, 1, 1);
        GridPane.setHgrow(getBt14(), Priority.ALWAYS);
        GridPane.setVgrow(getBt14(), Priority.ALWAYS);
        gridPane.add(getBt13(), 1, 3, 1, 1);
        GridPane.setHgrow(getBt13(), Priority.ALWAYS);
        GridPane.setVgrow(getBt13(), Priority.ALWAYS);
        gridPane.add(getBt12(), 0, 3, 1, 1);
        GridPane.setHgrow(getBt12(), Priority.ALWAYS);
        GridPane.setVgrow(getBt12(), Priority.ALWAYS);
        gridPane.add(getBt11(), 3, 4, 1, 1);
        GridPane.setHgrow(getBt11(), Priority.ALWAYS);
        GridPane.setVgrow(getBt11(), Priority.ALWAYS);
        gridPane.add(getBt10(), 2, 4, 1, 1);
        GridPane.setHgrow(getBt10(), Priority.ALWAYS);
        GridPane.setVgrow(getBt10(), Priority.ALWAYS);
        gridPane.add(getBt9(), 1, 4, 1, 1);
        GridPane.setHgrow(getBt9(), Priority.ALWAYS);
        GridPane.setVgrow(getBt9(), Priority.ALWAYS);
        gridPane.add(getBt8(), 0, 4, 1, 1);
        GridPane.setHgrow(getBt8(), Priority.ALWAYS);
        GridPane.setVgrow(getBt8(), Priority.ALWAYS);
        gridPane.add(getBt7(), 3, 5, 1, 1);
        GridPane.setHgrow(getBt7(), Priority.ALWAYS);
        GridPane.setVgrow(getBt7(), Priority.ALWAYS);
        gridPane.add(getBt6(), 2, 5, 1, 1);
        GridPane.setHgrow(getBt6(), Priority.ALWAYS);
        GridPane.setVgrow(getBt6(), Priority.ALWAYS);
        gridPane.add(getBt5(), 1, 5, 1, 1);
        GridPane.setHgrow(getBt5(), Priority.ALWAYS);
        GridPane.setVgrow(getBt5(), Priority.ALWAYS);
        gridPane.add(getBt4(), 0, 5, 1, 1);
        GridPane.setHgrow(getBt4(), Priority.ALWAYS);
        GridPane.setVgrow(getBt4(), Priority.ALWAYS);
        gridPane.add(getBt3(), 3, 6, 1, 1);
        GridPane.setHgrow(getBt3(), Priority.ALWAYS);
        GridPane.setVgrow(getBt3(), Priority.ALWAYS);
        gridPane.add(getBt2(), 2, 6, 1, 1);
        GridPane.setHgrow(getBt2(), Priority.ALWAYS);
        GridPane.setVgrow(getBt2(), Priority.ALWAYS);
        gridPane.add(getBt1(), 0, 6, 2, 1);
        GridPane.setHgrow(getBt1(), Priority.ALWAYS);
        GridPane.setVgrow(getBt1(), Priority.ALWAYS);
        gridPane.setVgap(3);
        gridPane.setHgap(3);
        gridPane.setAlignment(Pos.CENTER);
        //gridPane.setGridLinesVisible(true);
        //System.out.println(buttons[0]);
        return gridPane;
    }

    private void createButton(){
        Button bt1 = new Button("0");
        bt1.setStyle(styles);
        setBt1(bt1);
        Button bt2 = new Button(".");
        bt2.setStyle(styles);
        setBt2(bt2);
        Button bt3 = new Button("=");
        bt3.setStyle(styles);
        setBt3(bt3);
        Button bt4 = new Button("1");
        bt4.setStyle(styles);
        setBt4(bt4);
        Button bt5 = new Button("2");
        bt5.setStyle(styles);
        setBt5(bt5);
        Button bt6 = new Button("3");
        bt6.setStyle(styles);
        setBt6(bt6);
        Button bt7 = new Button("+");
        bt7.setStyle(styles);
        setBt7(bt7);
        Button bt8 = new Button("4");
        bt8.setStyle(styles);
        setBt8(bt8);
        Button bt9 = new Button("5");
        bt9.setStyle(styles);
        setBt9(bt9);
        Button bt10 = new Button("6");
        bt10.setStyle(styles);
        setBt10(bt10);
        Button bt11 = new Button("-");
        bt11.setStyle(styles);
        setBt11(bt11);
        Button bt12 = new Button("7");
        bt12.setStyle(styles);
        setBt12(bt12);
        Button bt13 = new Button("8");
        bt13.setStyle(styles);
        setBt13(bt13);
        Button bt14 = new Button("9");
        bt14.setStyle(styles);
        setBt14(bt14);
        Button bt15 = new Button("*");
        bt15.setStyle(styles);
        setBt15(bt15);
        Button bt16 = new Button("%");
        bt16.setStyle(styles);
        setBt16(bt16);
        Button bt17 = new Button("CE");
        bt17.setStyle(styles);
        setBt17(bt17);
        Button bt18 = new Button("C");
        bt18.setStyle(styles);
        setBt18(bt18);
        Button bt19 = new Button("/");
        bt19.setStyle(styles);
        setBt19(bt19);
    }

    @Override
    public void start(Stage stage) throws IOException {
        createButton();
        sethBox();
        setExp();
        GridPane gridPane = createGridPane();
        changeButtonColourOnClick();
        Scene scene = new Scene(gridPane, 500, 375);
        scene.setCursor(Cursor.DEFAULT);
        stage.initStyle(StageStyle.DECORATED);
        stage.setTitle("Calculator");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}