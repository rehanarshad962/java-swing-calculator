package calculator;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextField;

public class calGUI {
	double num1;
	double num2;
	String operator;

	void calGUI() {
		JFrame frame = new JFrame();
		frame.setSize(350, 430);
		frame.setTitle("Calculator");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLocationRelativeTo(null);
		frame.setResizable(false);
		frame.setLayout(null);

		JTextField field = new JTextField();
		field.setBounds(20, 20, 290, 50);

		JButton b1 = new JButton("7");
		b1.setBounds(20, 100, 60, 50);

		JButton b2 = new JButton("8");
		b2.setBounds(90, 100, 60, 50);

		JButton b3 = new JButton("9");
		b3.setBounds(160, 100, 60, 50);

		JButton b4 = new JButton("/");
		b4.setBounds(230, 100, 60, 50);

		JButton b5 = new JButton("4");
		b5.setBounds(20, 170, 60, 50);

		JButton b6 = new JButton("5");
		b6.setBounds(90, 170, 60, 50);

		JButton b7 = new JButton("6");
		b7.setBounds(160, 170, 60, 50);

		JButton b8 = new JButton("x");
		b8.setBounds(230, 170, 60, 50);

		JButton b9 = new JButton("1");
		b9.setBounds(20, 240, 60, 50);

		JButton b10 = new JButton("2");
		b10.setBounds(90, 240, 60, 50);

		JButton b11 = new JButton("3");
		b11.setBounds(160, 240, 60, 50);

		JButton b12 = new JButton("-");
		b12.setBounds(230, 240, 60, 50);

		JButton b13 = new JButton("0");
		b13.setBounds(20, 310, 60, 50);

		JButton b14 = new JButton(".");
		b14.setBounds(90, 310, 60, 50);

		JButton b15 = new JButton("=");
		b15.setBounds(160, 310, 60, 50);

		JButton b16 = new JButton("+");
		b16.setBounds(230, 310, 60, 50);

		JButton b17 = new JButton("resest");
		b17.setBounds(20, 80, 60, 40);

		b1.addActionListener(e -> {
			field.setText(field.getText() + "7");
		});

		b2.addActionListener(e -> {
			field.setText(field.getText() + "8");
		});

		b3.addActionListener(e -> {
			field.setText(field.getText() + "9");
		});

		b4.addActionListener(e -> {
			num1 = Double.parseDouble(field.getText());
			operator = "/";
			field.setText("");
		});

		b5.addActionListener(e -> {
			field.setText(field.getText() + "4");
		});

		b6.addActionListener(e -> {
			field.setText(field.getText() + "5");
		});

		b7.addActionListener(e -> {
			field.setText(field.getText() + "6");
		});

		b8.addActionListener(e -> {
			num1 = Double.parseDouble(field.getText());
			operator = "*";
			field.setText("");
		});

		b9.addActionListener(e -> {
			field.setText(field.getText() + "1");
		});

		b10.addActionListener(e -> {
			field.setText(field.getText() + "2");
		});

		b11.addActionListener(e -> {
			field.setText(field.getText() + "3");
		});

		b12.addActionListener(e -> {
			num1 = Double.parseDouble(field.getText());
			operator = "-";
			field.setText("");
		});

		b13.addActionListener(e -> {
			field.setText(field.getText() + "0");
		});

		b14.addActionListener(e -> {
			field.setText(field.getText() + ".");
		});

		b15.addActionListener(e -> {
			if (operator == "+") {
				callogic logic = new callogic();
				num2 = Double.parseDouble(field.getText());
				double result = logic.add(num1, num2);
				field.setText(String.valueOf(result));
			} else if (operator == "-") {
				callogic logic = new callogic();
				num2 = Double.parseDouble(field.getText());
				double result = logic.sub(num1, num2);
				field.setText(String.valueOf(result));
			} else if (operator == "*") {
				callogic logic = new callogic();
				num2 = Double.parseDouble(field.getText());
				double result = logic.product(num1, num2);
				field.setText(String.valueOf(result));
			} else if (operator == "/") {
				callogic logic = new callogic();
				num2 = Double.parseDouble(field.getText());
				double result = logic.divide(num1, num2);
				field.setText(String.valueOf(result));
			}
		});

		b17.addActionListener(e -> {
			field.setText("");
			num1 = 0;
			num2 = 0;
			operator = null;
		});

		b16.addActionListener(e -> {
			num1 = Double.parseDouble(field.getText());
			operator = "+";
			field.setText("");
		});

		frame.add(field);
		frame.add(b1);
		frame.add(b16);
		frame.add(b2);
		frame.add(b3);
		frame.add(b4);
		frame.add(b5);
		frame.add(b6);
		frame.add(b7);
		frame.add(b8);
		frame.add(b9);
		frame.add(b10);
		frame.add(b11);
		frame.add(b12);
		frame.add(b13);
		frame.add(b14);
		frame.add(b15);
		frame.add(b17);

		frame.setVisible(true);

	}
}
