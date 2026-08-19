import java.awt.*;
import java.awt.event.*;

public class MutiTableApp extends Frame implements ActionListener {

    TextField   tf;
    TextArea    ta;
    Button      btn;

    MutiTableApp() {
         setTitle("Mom Muti");
         setSize(350, 300);
         setLayout(new FlowLayout());
         
         tf = new TextField(5);
         ta   = new TextArea(12, 30);
         btn =  new Button("Show");
         ta.setEditable(false);

         add(new Label("Mom Muti"));
         add(tf);
         add(btn);
         add(ta);

        btn.addActionListener(this);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {System.exit(0);}
        });

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        
    }

     public static void main(String[] args) { new MutiTableApp(); }
}