import java.applet.Applet;
import java.net.*;
import java.awt.*;
public class Example extends Applet {

    public void paint(Graphics g){

        URL docBace =getDocumentBase();
        URL CodeBace =getCodeBase();

        g.drawString(String.valueOf(docBace),10,20);
        g.drawString(String.valueOf(CodeBace),10,40);
    }
}
