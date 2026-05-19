import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// JPanel'den extend ediyorum
public class ProjectFormPanel extends JPanel {

    // Arayüz elemanlarını tanımlama
    private JTextField txtProjectName, txtTeamLeader, txtStartDate;
    private JComboBox<String> cbTeamSize, cbProjectType;
    private JButton btnSave, btnClear;

    public ProjectFormPanel() {
        // Layout olarak GridLayout seçtim, alt alta hizalaması en kolayı
        // 6 satır, 2 sütun (etiketler ve kutular), biraz da aralarına boşluk ekledim.
        setLayout(new GridLayout(6, 2, 10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Componentleri PDF'teki tabloya göre oluşturuyoruz
        txtProjectName = new JTextField();
        txtTeamLeader = new JTextField();
        txtStartDate = new JTextField(); // Format: DD/MM/YYYY

        // Combo box seçenekleri
        String[] sizeOptions = {"1-3", "4-6", "7-10", "10+"};
        cbTeamSize = new JComboBox<>(sizeOptions);

        String[] typeOptions = {"Web", "Mobile", "Desktop", "API"};
        cbProjectType = new JComboBox<>(typeOptions);

        // Butonlar
        btnSave = new JButton("Save");
        btnClear = new JButton("Clear");

        // Ekrana ekleme sırası önemli, sırayla yapıştırıyorum
        add(new JLabel("Project Name:"));
        add(txtProjectName);

        add(new JLabel("Team Leader:"));
        add(txtTeamLeader);

        add(new JLabel("Team Size:"));
        add(cbTeamSize);

        add(new JLabel("Project Type:"));
        add(cbProjectType);

        add(new JLabel("Start Date (DD/MM/YYYY):"));
        add(txtStartDate);

        add(btnSave);
        add(btnClear);


        // Save butonuna tıklanınca olacaklar
        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveData();
            }
        });

        // Clear butonuna tıklanınca temizleyen kod
        btnClear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Bütün textleri sıfırla
                txtProjectName.setText("");
                txtTeamLeader.setText("");
                txtStartDate.setText("");

                // Comboları ilk elemana döndür
                cbTeamSize.setSelectedIndex(0);
                cbProjectType.setSelectedIndex(0);
            }
        });
    }

    // Save metodunu karmaşık olmasın diye buraya ayırdım.
    private void saveData() {
        // Alanlar boş mu diye kontrol ediliyor
        if (txtProjectName.getText().trim().isEmpty() || 
            txtTeamLeader.getText().trim().isEmpty() || 
            txtStartDate.getText().trim().isEmpty()) {
            
            // Boşsa uyarı dialogu
            JOptionPane.showMessageDialog(this, "Tüm alanları doldurmanız lazım!", "Hata", JOptionPane.ERROR_MESSAGE);
            return; // Kod aşağı inip boş dosyaya yazmasın diye return koyuyoruz
        }

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String formattedNow = now.format(formatter);

        
        try (FileWriter fw = new FileWriter("projects.txt", true)) {
            
            fw.write("=== Project Entry ===\n");
            fw.write("Project Name : " + txtProjectName.getText() + "\n");
            fw.write("Team Leader  : " + txtTeamLeader.getText() + "\n");
            fw.write("Team Size    : " + cbTeamSize.getSelectedItem() + "\n");
            fw.write("Project Type : " + cbProjectType.getSelectedItem() + "\n");
            fw.write("Start Date   : " + txtStartDate.getText() + "\n");
            fw.write("Record Time  : " + formattedNow + "\n");
            fw.write("======\n\n");

            // Kayıt başarılıysa başarı mesajı
            JOptionPane.showMessageDialog(this, "Projeniz kaydedildi!", "Başarılı", JOptionPane.INFORMATION_MESSAGE);

        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Dosyaya yazarken bir şeyler ters gitti: " + ex.getMessage(), "Hata", JOptionPane.ERROR_MESSAGE);
        }
    }
}