import javax.swing.*;
import java.awt.event.ActionEvent;

double first = 0;
String op ="";
void main() {
    JTextField pole = new JTextField();

    pole.setBounds(10, 10, 340, 70);
    JButton bir = new JButton("1");
    bir.setBounds(10, 88, 60, 60);
    JButton eki = new JButton("2");
    eki.setBounds(80, 88, 60, 60);
    JButton uch = new JButton("3");
    uch.setBounds(150, 88, 60, 60);
    JButton tort = new JButton("4");
    tort.setBounds(10, 158, 60, 60);
    JButton besh = new JButton("5");
    besh.setBounds(80, 158, 60, 60);
    JButton alty = new JButton("6");
    alty.setBounds(150, 158, 60, 60);
    JButton jeti = new JButton("7");
    jeti.setBounds(10, 228, 60, 60);
    JButton segiz = new JButton("8");
    segiz.setBounds(80, 228, 60, 60);
    JButton toguz = new JButton("9");
    toguz.setBounds(150, 228, 60, 60);
    JButton C = new JButton("C");
    C.setBounds(10, 298, 60, 60);
    JButton nol = new JButton("0");
    nol.setBounds(80, 298, 60, 60);
    JButton zap = new JButton(",");
    zap.setBounds(150, 298, 60, 60);
    JButton plus = new JButton("+");
    plus.setBounds(220, 88, 60, 130);
    JButton minus = new JButton("-");
    minus.setBounds(220, 228, 60, 130);
    JButton del = new JButton("/");
    del.setBounds(290, 88, 60, 60);
    JButton umn = new JButton("*");
    umn.setBounds(290, 158, 60, 60);
    JButton ravno = new JButton(("="));
    ravno.setBounds(290, 230, 60, 130);
    JFrame border = new JFrame();
    border.add(pole);
    border.add(bir);
    border.add(eki);
    border.add(uch);
    border.add(tort);
    border.add(besh);
    border.add(alty);
    border.add(jeti);
    border.add(segiz);
    border.add(toguz);
    border.add(C);
    border.add(nol);
    border.add(zap);
    border.add(plus);
    border.add(minus);
    border.add(del);
    border.add(umn);
    border.add(ravno);
    border.setSize(370, 450);
    border.setTitle("calc by ivy-25");
    border.setLayout(null);
    bir.addActionListener(e  -> {
        pole.setText(pole.getText() + "1");
    });
    eki.addActionListener(e  -> {
        pole.setText(pole.getText() + "2");
    });
    uch.addActionListener(e -> {
        pole.setText(pole.getText()+"3");
    });
    tort.addActionListener(e -> {
        pole.setText(pole.getText()+"4");
    });
    besh.addActionListener(e -> {
        pole.setText(pole.getText()+"5");
    });
    alty.addActionListener(e -> {
        pole.setText(pole.getText()+"6");
    });
    jeti.addActionListener(e -> {
        pole.setText(pole.getText()+"7");
    });
    segiz.addActionListener(e -> {
        pole.setText(pole.getText()+"8");
    });
    toguz.addActionListener(e -> {
        pole.setText(pole.getText()+"9");
    });
    nol.addActionListener(e -> {
        pole.setText(pole.getText()+"0");
    });
    zap.addActionListener(e -> {
        pole.setText(pole.getText()+".");
    });
    C.addActionListener(e -> {
        pole.setText("");
        first =0;
        op = "";
    });
    plus.addActionListener(e -> {
        first = Double.parseDouble(pole.getText());
        op = "+";
        pole.setText("");
    });
    minus.addActionListener(e ->{
        first =Double.parseDouble(pole.getText());
        op = "-";
        pole.setText("");
    });
    del.addActionListener(e -> {
        first = Double.parseDouble(pole.getText());
        op ="/";
        pole.setText("");
    });
    umn.addActionListener(e -> {
        first =Double.parseDouble(pole.getText());
        op = "*";
        pole.setText("");
    });
    ravno.addActionListener(e -> {
        double second = Double.parseDouble(pole.getText());
        if(op.equals("+")){

            {pole.setText(""+(first+second));}
        }
        if(op.equals("-")){

            pole.setText(""+(first-second));
        }
        if(op.equals("*")){
            pole.setText(""+(first*second));
        }
        if(op.equals("/")){
            if(second==0){
                System.out.println("Ошибка");
            }
            else {pole.setText(""+(first/second));
        }
    }});
    border.setVisible(true);


}