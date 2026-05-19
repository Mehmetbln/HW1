import javax.swing.JFrame;

public class ProjectFormApp {
    public static void main(String[] args) {
        // Frame oluşturma ve başlık verme
        JFrame frame = new JFrame("Software Project Registration Form");

        // Boyutlar 500x450 isteniyor
        frame.setSize(500, 450);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.add(new ProjectFormPanel());

        frame.setVisible(true);
    }
}