package homeworkgui;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class FindTax extends Frame{
    Label header,s, t, in;
    TextField salary, tax, income;
    Button find, clear,exit;
    public FindTax(){
        setLayout(new BorderLayout());
        setTitle("Form Employee");
        Font head = new Font("sans-serif", Font.BOLD, 25);
        Font input = new Font("sans-serif", Font.BOLD, 20);
        header = new Label(" Find Tax and Salary of Employee");
        header.setFont(head);
        Panel h = new Panel();
        h.add(header, BorderLayout.CENTER);
        add(h, BorderLayout.NORTH);
        
        Panel body = new Panel();
        body.setLayout(new GridLayout(3,2, 10, 20));
        s = new Label("Input Salary: ");
        t = new Label("Pay Tax: ");
        in = new Label("Income of Employee: ");
        s.setFont(input);t.setFont(input);in.setFont(input);
        salary = new TextField();
        tax = new TextField();
        income = new TextField();
        tax.setEditable(false);
        income.setEditable(false);
        salary.setFont(input);tax.setFont(input);income.setFont(input);
        body.add(s);
        body.add(salary);
        body.add(t);
        body.add(tax);
        body.add(in);
        body.add(income);
        add(body, BorderLayout.CENTER);
        
        Panel bottom = new Panel();
        bottom.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 20));
        find = new Button("Find");
        clear = new Button("Clear");
        exit = new Button("Exit");
        find.setFont(input);clear.setFont(input);exit.setFont(input);
        bottom.add(find);bottom.add(clear);bottom.add(exit);
        add(bottom, BorderLayout.SOUTH);
        
        Panel left = new Panel();
        left.setPreferredSize(new Dimension(40,0));
        Panel right = new Panel();
        right.setPreferredSize(new Dimension(40,0));
        add(left,BorderLayout.WEST);
        add(right,BorderLayout.EAST);
        
        setSize(500,300);
        setLocationRelativeTo(null);
        setVisible(true);
        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        });
        // if we don't implement the ActionLinstener after Frame
        find.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                try{
                    String sa = salary.getText().trim();
                    double salary_in = Double.parseDouble(sa);
                    double findTax = salary_in * 0.042;
                    double inc = salary_in - findTax;
                    String output_tax = String.format("%.2f", findTax);
                    String output_income = String.format("%.2f", inc);
                    tax.setText(output_tax);
                    income.setText(output_income);
                }
                    
                catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                        FindTax.this,
                        "Salary must be a valid number!",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });
        clear.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                salary.setText("");
                tax.setText("");
                income.setText("");
                salary.setBackground(Color.YELLOW);
                tax.setBackground(Color.YELLOW);
                income.setBackground(Color.YELLOW);
            }
        });
        exit.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                System.exit(0);
            }
        });
    }
    
}
