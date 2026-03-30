import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class CalculatorGui implements ActionListener{
	JFrame f1;
	JPanel p1,p2;
	JButton btn1,btn2,btn3,btn4,btn5,btn6,btn7,btn8,btn9,btn10,btn11,btn12,btn13,btn14,btn15,btn16,btn17;
	JLabel l1;
	char opr;
	float a,b;
	CalculatorGui(){
		
		f1=new JFrame();
		f1.setSize(500,700);
		f1.setLayout(null);
		
		btn1=new JButton("1");
		btn2=new JButton("2");
		btn3=new JButton("3");
		btn4=new JButton("4");
		btn5=new JButton("5");
		btn6=new JButton("6");
		btn7=new JButton("7");
		btn8=new JButton("8");
		btn9=new JButton("9");
		btn10=new JButton("0");
		btn11=new JButton("+");
		btn12=new JButton("-");
		btn13=new JButton("*");
		btn14=new JButton("/");
		btn15=new JButton("="); 
		btn16=new JButton("Clear");
		btn17=new JButton("Exit");
		
		p1=new JPanel();
		f1.add(p1);
		p1.setLayout(null);
		p1.setBounds(20,20,450,80);
		l1=new JLabel("");
		l1.setBounds(10,10,430,60);
		p1.add(l1);
		p1.add(btn17);
		btn17.setBounds(370,10,70,50);
		
		p2=new JPanel();
		f1.add(p2);
		p2.setLayout(new GridLayout(4,4));
		p2.setBounds(20,100,450,550);
		p2.add(btn1);
		p2.add(btn2);
		p2.add(btn3);
		p2.add(btn11);
		p2.add(btn4);
		p2.add(btn5);
		p2.add(btn6);
		p2.add(btn12);
		p2.add(btn7);
		p2.add(btn8);
		p2.add(btn9);
		p2.add(btn13);
		p2.add(btn16);
		p2.add(btn10);
		p2.add(btn15);
		p2.add(btn14);
		
		
		btn1.addActionListener(this);
		btn2.addActionListener(this);
		btn3.addActionListener(this);
		btn4.addActionListener(this);
		btn5.addActionListener(this);
		btn6.addActionListener(this);
		btn7.addActionListener(this);
		btn8.addActionListener(this);
		btn9.addActionListener(this);
		btn10.addActionListener(this);
		btn11.addActionListener(this);
		btn12.addActionListener(this);
		btn13.addActionListener(this);
		btn14.addActionListener(this);
		btn15.addActionListener(this);
		btn16.addActionListener(this);
		btn17.addActionListener(this);
		
		f1.setVisible(true);
	}
	public void actionPerformed(ActionEvent e){
		if(e.getSource()==btn1){
			l1.setText(l1.getText()+"1");
		}
		else if(e.getSource()==btn2){
			l1.setText(l1.getText()+"2");
		}
		else if(e.getSource()==btn3){
			l1.setText(l1.getText()+"3");
		}
		else if(e.getSource()==btn4){
			l1.setText(l1.getText()+"4");
		}
		else if(e.getSource()==btn5){
			l1.setText(l1.getText()+"5");
		}
		else if(e.getSource()==btn6){
			l1.setText(l1.getText()+"6");
		}
		else if(e.getSource()==btn7){
			l1.setText(l1.getText()+"7");
		}
		else if(e.getSource()==btn8){
			l1.setText(l1.getText()+"8");
		}
		else if(e.getSource()==btn9){
			l1.setText(l1.getText()+"9");
		}
		else if(e.getSource()==btn10){
			l1.setText(l1.getText()+"0");
		}
		else if(e.getSource()==btn11){
			a=Integer.parseInt(l1.getText());
			opr='+';
			l1.setText("");
		}
		else if(e.getSource()==btn12){
			a=Integer.parseInt(l1.getText());
			opr='-';
			l1.setText("");
		}
		else if(e.getSource()==btn13){
			a=Integer.parseInt(l1.getText());
			opr='*';
			l1.setText("");
		}
		else if(e.getSource()==btn14){
			a=Integer.parseInt(l1.getText());
			opr='/';
			l1.setText("");
		}
		else if(e.getSource()==btn15){
			if(opr=='+'){
				b=Integer.parseInt(l1.getText());
				float res=a+b;
				l1.setText(""+res);
			}
			else if(opr=='-'){
				b=Integer.parseInt(l1.getText());
				float res=a-b;
				l1.setText(""+res);
			}
			else if(opr=='*'){
				b=Integer.parseInt(l1.getText());
				float res=a*b;
				l1.setText(""+res);
			}
			else if(opr=='/'){
				b=Integer.parseInt(l1.getText());
				try{
					float res=a/b;
					l1.setText(""+res);
				}
				catch(Exception f){
					l1.setText("Error");
				}
			}
		}
		else if(e.getSource()==btn16){
			l1.setText("");
		}
		else if(e.getSource()==btn17){
			System.exit(0);
		}
	}
}
class Calculator{
	public static void main(String ar[]){
		new CalculatorGui();
	}
}