import java.awt.EventQueue;
import java.util.InputMismatchException;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Font;
import java.awt.Color;

public class ViewTest {

	private JFrame frame;
	private JTextField num1Txt;
	private JTextField num2Txt;
	private JTextField result;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ViewTest window = new ViewTest();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public ViewTest() {
		initialize();
	}

	private void initialize() {
		frame = new JFrame();
		frame.setResizable(false);
		frame.getContentPane().setFont(new Font("Segoe UI", Font.PLAIN, 11));
		frame.setBounds(100, 100, 478, 270);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		frame.setTitle("calculadora basiquissima");
		
		JLabel num1Label = new JLabel("Número 1");
		num1Label.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		num1Label.setBounds(39, 53, 56, 14);
		frame.getContentPane().add(num1Label);
		
		JLabel num2Label = new JLabel("Número 2");
		num2Label.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		num2Label.setBounds(39, 84, 56, 14);
		frame.getContentPane().add(num2Label);
		
		num1Txt = new JTextField();
		num1Txt.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		num1Txt.setBounds(105, 50, 86, 20);
		frame.getContentPane().add(num1Txt);
		num1Txt.setColumns(10);
		
		num2Txt = new JTextField();
		num2Txt.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		num2Txt.setBounds(105, 81, 86, 20);
		frame.getContentPane().add(num2Txt);
		num2Txt.setColumns(10);
		
		JButton soma = new JButton("Somar");
		soma.setBackground(new Color(228, 71, 131));
		soma.setForeground(new Color(255, 255, 255));
		soma.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		soma.setBounds(242, 49, 89, 23);
		frame.getContentPane().add(soma);
		soma.addActionListener(e -> {
			try {
				double num1 = Double.parseDouble(num1Txt.getText());
				double num2 = Double.parseDouble(num2Txt.getText());
				
				double sum = num1 + num2;
				
				result.setText(String.format("%.1f", sum));
				
				clear();
			}
			catch (NumberFormatException e1) {
				JOptionPane.showMessageDialog(null, "Erro: Insira números válidos");
				clear();
			}
		});
		
		JButton subtract = new JButton("Subtrair");
		subtract.setForeground(new Color(40, 40, 40));
		subtract.setBackground(new Color(156, 244, 77));
		subtract.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		subtract.setBounds(341, 49, 89, 23);
		frame.getContentPane().add(subtract);
		subtract.addActionListener(e -> {
			try {
				double num1 = Double.parseDouble(num1Txt.getText());
				double num2 = Double.parseDouble(num2Txt.getText());
				
				double subtraction = num1 - num2;
				
				result.setText(String.format("%.1f", subtraction));
				
				clear();
			}
			catch (NumberFormatException e1) {
				JOptionPane.showMessageDialog(null, "Erro: Insira números válidos");
				clear();
			}
		});
		
		result = new JTextField();
		result.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		result.setEditable(false);
		result.setBounds(105, 171, 328, 20);
		frame.getContentPane().add(result);
		result.setColumns(10);
		
		JButton multiply = new JButton("Multiplicar");
		multiply.setBackground(new Color(228, 228, 228));
		multiply.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		multiply.setBounds(242, 80, 89, 23);
		frame.getContentPane().add(multiply);
		multiply.addActionListener(e -> {
			try {
				double num1 = Double.parseDouble(num1Txt.getText());
				double num2 = Double.parseDouble(num2Txt.getText());
				
				double multiplication = num1 * num2;
				
				result.setText(String.format("%.1f", multiplication));
				
				clear();
			}
			catch (NumberFormatException e1) {
				JOptionPane.showMessageDialog(null, "Erro: Insira números válidos");
				clear();
			}
		});
		
		JButton divide = new JButton("Dividir");
		divide.setForeground(new Color(228, 228, 228));
		divide.setBackground(new Color(128, 128, 192));
		divide.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		divide.setBounds(341, 80, 89, 23);
		frame.getContentPane().add(divide);
		divide.addActionListener(e -> {
			try {
				double num1 = Double.parseDouble(num1Txt.getText());
				double num2 = Double.parseDouble(num2Txt.getText());
				
				double dividing = num1 / num2;
				
				result.setText(String.format("%.1f", dividing));
				
				clear();
			}
			catch (NumberFormatException e1) {
				JOptionPane.showMessageDialog(null, "Erro: Insira números válidos");
				clear();
			}
			catch (ArithmeticException e1) {
				JOptionPane.showMessageDialog(null, "Erro: Operação inválida");
				clear();
			}
		});
		
		JLabel resultLabel = new JLabel("Resultado");
		resultLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		resultLabel.setBounds(39, 175, 56, 14);
		frame.getContentPane().add(resultLabel);
		
		JButton potencia = new JButton("Potenciar");
		potencia.setForeground(new Color(49, 49, 49));
		potencia.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		potencia.setBackground(new Color(255, 255, 128));
		potencia.setBounds(242, 114, 89, 23);
		frame.getContentPane().add(potencia);
		potencia.addActionListener(e -> {
			try {
				double num1 = Double.parseDouble(num1Txt.getText());
				double num2 = Double.parseDouble(num2Txt.getText());
				
				double power = Math.pow(num1, num2);
				
				result.setText(String.format("%.1f", power));
				
				clear();
			}
			catch (NumberFormatException e1) {
				JOptionPane.showMessageDialog(null, "Erro: Insira números válidos");
				clear();
			}
			catch (ArithmeticException e1) {
				JOptionPane.showMessageDialog(null, "Erro: Operação inválida");
				clear();
			}
		});
		
	}
	
	public void clear() {
		num1Txt.setText("");
		num2Txt.setText("");
	}
}
