package homeworkgui;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class StudentInfo extends JFrame implements ActionListener{
    JLabel header,sub, code, m_score, f_score, t_score, up_score, re_score;
    JTextField en_code, mid, fi,total,update, result;
    JButton add, find, clear, output, exit;
    public StudentInfo(){
        setLayout(new BorderLayout()); //default also BorderLayout();
        setTitle("Programmiing Java with GUI AWT Or Swing");
        Font f = new Font("Arial", Font.BOLD, 25);
        header = new JLabel("Input Information of Student(Id,Midterm,Final)", JLabel.CENTER);
        sub = new JLabel("And then Update 15% to your score< 50", JLabel.CENTER);
        JPanel head = new JPanel(new FlowLayout(FlowLayout.CENTER, 15,10));
        JPanel subT = new JPanel(new FlowLayout(FlowLayout.CENTER,15,5));
        JPanel topPanel = new JPanel(new BorderLayout());
        header.setFont(f);
        header.setForeground(Color.blue);
        head.add(header);
        subT.add(sub);
        topPanel.add(head, BorderLayout.NORTH);
        topPanel.add(subT, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);
        
        JPanel centerPanel = new JPanel(new BorderLayout());
        
        JPanel input = new JPanel(new GridLayout(3,2,10,10));
        code = new JLabel("Enter Code: ");
        en_code = new JTextField(25);
        m_score = new JLabel("Enter Midterm: ");
        mid = new JTextField(25);
        f_score = new JLabel("Enter Final: ");
        fi = new JTextField(25);
        
        code.setFont(f);
        code.setForeground(Color.blue);
        m_score.setFont(f);
        m_score.setForeground(Color.blue);
        f_score.setFont(f);
        f_score.setForeground(Color.blue);
        
        en_code.setFont(f);
        mid.setFont(f);
        fi.setFont(f);
        input.add(code);
        input.add(en_code);
        input.add(m_score);
        input.add(mid);
        input.add(f_score);
        input.add(fi);
        centerPanel.add(input, BorderLayout.NORTH);
        
        JPanel btn_input = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 10));
        add = new JButton("Add");
        find = new JButton("Find");
        clear = new JButton("Clear");
        add.setFont(f);
        find.setFont(f);
        clear.setFont(f);
        btn_input.add(add);
        btn_input.add(find);
        btn_input.add(clear);
        centerPanel.add(btn_input, BorderLayout.CENTER);
        
        JPanel show = new JPanel(new GridLayout(3,2,10,10));
        t_score = new JLabel("Total Score :");
        up_score = new JLabel("Update Score: ");
        re_score = new JLabel("Result Score: ");
        t_score.setFont(f);t_score.setForeground(Color.blue);
        up_score.setFont(f);up_score.setForeground(Color.blue);
        re_score.setFont(f);re_score.setForeground(Color.blue);
        total = new JTextField(25);
        update = new JTextField(25);
        result = new JTextField(25);
        total.setFont(f);
        update.setFont(f);
        result.setFont(f);
        show.add(t_score);
        show.add(total);
        show.add(up_score);
        show.add(update);
        show.add(re_score);
        show.add(result);
        centerPanel.add(show, BorderLayout.SOUTH);
        
        add(centerPanel, BorderLayout.CENTER);
        
        JPanel bottom = new JPanel();
        JPanel btnShow = new JPanel(new FlowLayout(FlowLayout.CENTER, 100, 10));
        output = new JButton("Output");
        exit = new JButton("Exit");
        output.setFont(f);
        exit.setFont(f);
        btnShow.add(output); 
        btnShow.add(exit);
        bottom.add(btnShow, BorderLayout.NORTH);
        add(bottom, BorderLayout.SOUTH);
        
        JPanel left = new JPanel();
        JPanel right = new JPanel();
        left.setPreferredSize(new Dimension(100,0));
        right.setPreferredSize(new Dimension(100,0));
        add(left, BorderLayout.WEST);
        add(right , BorderLayout.EAST);
        
        add.addActionListener(this);
        find.addActionListener(this);
        clear.addActionListener(this);
        output.addActionListener(this);
        exit.addActionListener(this);
        setSize(700,500);       
        setLocationRelativeTo(null);
        setVisible(true);
        
        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent e){
                System.exit(0);
            }
        } );
        
    }
    String lastAction = "";
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == add){
            sum();
            lastAction = "add";
        }
        else if(e.getSource() == find){
            findBonus(sum());
            lastAction = "find";
        }
        else if(e.getSource() == clear){
            clear();
        }
        else if(e.getSource() == output){
            output();
        }
        else if(e.getSource() == exit){
            exit();
        }
    }
    public double sum(){
        String mid_score = mid.getText().trim();
        String fi_score = fi.getText().trim();
        
        if(mid_score.isEmpty() || fi_score.isEmpty()){
            //this for showing on top of window
            JOptionPane.showMessageDialog(this,"please enter both midterm and final scores!",
                    "Input Error", JOptionPane.ERROR_MESSAGE);
            return -1;
        }
        try{
            double midterm = Double.parseDouble(mid_score);
            double final_score = Double.parseDouble(fi_score);
            return midterm + final_score;
        }
        catch(NumberFormatException e){
            JOptionPane.showMessageDialog(this,
                "Scores must be valid numbers!",
                "Input Error", JOptionPane.ERROR_MESSAGE);//red X for closing
            return -1;
        }
    }
    public double findBonus(double t){
        if(t < 50){
            return t*0.15;
        }
        else return 0;
    }
    public void clear(){
        en_code.setText("");
        mid.setText("");
        fi.setText("");
        total.setText("");
        update.setText("");
        result.setText("");
    }
    public double findResult(){
        double s = sum();
        double f = findBonus(s);
        return s+ f;
    }
    public void output() {
    double totalOutput = sum();
    if (totalOutput == -1) return;

    double bonus = findBonus(totalOutput);
    double resultOutput = totalOutput + bonus;

    if (lastAction.equals("add")) {
        total.setText(String.format("%.2f", totalOutput));
        update.setText("");   
        result.setText("");  

    } else if (lastAction.equals("find")) {
        total.setText(String.format("%.2f", totalOutput));
        update.setText(String.format("%.2f", bonus));
        result.setText(String.format("%.2f", resultOutput));
    }
}
    public void exit(){
        System.exit(0);
    }
}
