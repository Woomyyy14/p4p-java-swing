
import java.awt.Graphics;
import java.awt.Image;
import javax.swing.JPanel;

public class PanneauImage extends JPanel{
    private Image img;
    
    public PanneauImage(){
        super(); //appel le constructeur de JPanel
        this.img = null;
    }

    public PanneauImage(Image im){
        super();
        this.img = im;
    }

    public Image getImage(){
        return this.img;
    }

    public void setImage(Image im){
        this.img = im;
        this.repaint(); //méthode héritée de la classe JPanel
    }

    @Override
public void paintComponent(Graphics g) {
    super.paintComponent(g);
    if (img != null) {
        g.drawImage(img, 0, 0, getWidth(), getHeight(), this);
    }
}


}
