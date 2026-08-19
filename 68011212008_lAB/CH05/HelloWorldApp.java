import java.awt.*;
import java.awt.event.*;

public class HelloWorldApp extends Frame implements ActionListener{
    
    TextField   tf;
    Button      btn;
    Label       lb;   

    HelloWorldApp() {
        setTitle("Arty Simulator");
        setSize(350, 150);
        setLayout(new FlowLayout());

        tf  = new TextField(20);
        btn = new Button("Click me bro");
        lb  = new Label();

        add(tf);
        add(btn);
        add(lb);
        

        btn.addActionListener(this);

        addWindowListener(new WindowAdapter() {
        public void windowClosing(WindowEvent e) { System.exit(0);
        }});

            setVisible(true);

        
    }

    

    @Override
    public void actionPerformed(ActionEvent e){

        if(e.getSource() == btn){
            System.out.println(tf.getText()); 
            String text = tf.getText();
            lb.setText(text);
        }

    }


    


    public  static  void main(String[] args) {new HelloWorldApp(); }
}