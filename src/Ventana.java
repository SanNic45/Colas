import javax.swing.*;
import java.time.LocalDateTime;

public class Ventana extends JFrame {

    private JPanel panel1;
    private JTextField textField1;
    private JComboBox<String> comboBox1;
    private JSpinner spinner1;
    private JButton HACERPEDIDOButton;
    private JTextArea textArea1;
    private JButton PEDIDOELABORADOButton;
    private JTextArea textArea2;

    private Cola cola = new Cola();

    public Ventana() {
        setContentPane(panel1);
        setTitle("Pedidos");
        setSize(600, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        comboBox1.addItem("SALCHIPAPA");
        comboBox1.addItem("PAPI POLLO");
        comboBox1.addItem("CPAPI CARNE");
        spinner1.setModel(new SpinnerNumberModel(1,1,20,1));

        HACERPEDIDOButton.addActionListener(e -> {
            if (textField1.getText().isEmpty()) return;
            cola.encolar(new Pedido(
                    textField1.getText(),
                    comboBox1.getSelectedItem().toString(),
                    LocalDateTime.now(),
                    (int) spinner1.getValue()
            ));
            textArea1.setText(cola.listarElementos());
            textField1.setText("");
        });

        PEDIDOELABORADOButton.addActionListener(e -> {
            try {
                textArea2.append(cola.desencolar() + "\n");
                textArea1.setText(cola.listarElementos());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
    }
}