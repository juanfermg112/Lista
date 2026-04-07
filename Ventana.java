import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Ventana {
    private JPanel panel1;
    private JTextField txtNumero;
    private JComboBox cboPlato;
    private JSpinner spiCantidad;
    private JButton btnHacerPedido;
    private JTextArea txtPedidos;
    private JButton btnCulminar;
    private JTextArea txtCulminados;
    Cola pedidos=new Cola();
    Cola culminados=new Cola();
    int contador=1;


    public Ventana() {
        txtNumero.setText("SN:"+contador);
        btnHacerPedido.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String plato=cboPlato.getSelectedItem().toString();
                int cantidad=Integer.parseInt(spiCantidad.getValue().toString());
                pedidos.encolar(new Pedido(txtNumero.getText(),
                                                    plato,
                                                    cantidad));
                txtPedidos.setText(pedidos.listarElementos());
                JOptionPane.showMessageDialog(null, "Se encolo el pedido");
                txtNumero.setText("SN:" + (++contador));

            }
        });
        btnCulminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Pedido culminado = pedidos.desencolar();
                    culminados.encolar(culminado);
                } catch (Exception ex){
                    JOptionPane.showMessageDialog(null, e);
                }
            }
        });
    }
}
