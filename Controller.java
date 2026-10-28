import javax.swing.*;



class Controller  {


    JTextField pole;
    Controller() {

        Listener con = new Listener(this);
        this.pole = new JTextField();


        this.pole.setBounds(10, 10, 340, 70);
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
        bir.addActionListener(con);
        eki.addActionListener(con);
        uch.addActionListener(con);
        tort.addActionListener(con);
        besh.addActionListener(con);
        alty.addActionListener(con);
        jeti.addActionListener(con);
        segiz.addActionListener(con);
        toguz.addActionListener(con);
        nol.addActionListener(con);
        C.addActionListener(con);
        plus.addActionListener(con);
        minus.addActionListener(con);
        del.addActionListener(con);
        umn.addActionListener(con);
        ravno.addActionListener(con);
        zap.addActionListener(con);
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
        border.setVisible(true);


    }}



