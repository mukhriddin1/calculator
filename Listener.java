import java.awt.event.*;
class Listener implements ActionListener {
    Controller calc;
    String first = "";
    String second = "";
    String temp = "";
    char op = '#';
    double result =0;

    Listener(Controller c) {
        this.calc = c;
    }

    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        if (cmd.equals("1")){
            this.temp=this.temp+1;
            calc.pole.setText(this.temp);
        }
        if (cmd.equals("2")){
            temp=temp+2;
            calc.pole.setText(temp);
        }
        if (cmd.equals("3")){
            temp=temp+3;
            calc.pole.setText(temp);
        }
        if (cmd.equals("4")){
            temp=temp+4;
            calc.pole.setText(temp);
        }
        if (cmd.equals("5")){
            temp=temp+5;
            calc.pole.setText(temp);
        }
        if (cmd.equals("6")){
            temp=temp+6;
            calc.pole.setText(temp);
        }
        if (cmd.equals("7")){
            temp=temp+7;
            calc.pole.setText(temp);
        }
        if (cmd.equals("8")){
            temp=temp+9;
            calc.pole.setText(temp);
        }
        if (cmd.equals("9")){
            temp=temp+9;
            calc.pole.setText(temp);
        }
        if (cmd.equals("0")){
            temp=temp+0;
            calc.pole.setText(temp);
        }
        if (cmd.equals(".")){
            temp=temp+".";
            calc.pole.setText(temp);
        }
        if (cmd.equals("C")){
            temp="";
            first="";
            second= "" ;
            calc.pole.setText(temp);
        }
        if (cmd.equals("+")){
            first=temp;
            temp="";
            op='+';
        }
        if (cmd.equals("-")){
            first=temp;
            temp="";
            op='-';
        }
        if (cmd.equals("*")){
            first=temp;
            temp="";
            op='*';
        }
        if (cmd.equals("/")){
            first=temp;
            temp="";
            op='/';
        }
        if (cmd.equals("=")){
            second=temp;
            temp="";
            double firstval = Double.parseDouble(first);
            double secondval = Double.parseDouble((second));
            switch (op){
                case '+': result=firstval+secondval;break;
                case  '-': result=firstval-secondval;break;
                case '*': result=firstval*secondval;break;
                case '/': result=firstval/secondval;break;
            }
            String otvet = result+"";
            calc.pole.setText(otvet);

        }

}}
