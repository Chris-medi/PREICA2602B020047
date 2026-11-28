package vista;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import modelo.Producto;
import modelo.ResultadoConexion;
import modelo.ResultadoDescuento;
import servicio.CalculadoraDescuento;

public class VentanaDescuento extends JFrame {

    private final CalculadoraDescuento calculadora;
    private final JTextField campoMonto = new JTextField(12);
    private final JButton botonCalcular = new JButton("Calcular Descuento");
    private final JTextArea areaResultado = new JTextArea(20, 58);

    public VentanaDescuento(CalculadoraDescuento calculadora) {
        super("Proyecto integrador - Calculadora de descuentos");
        this.calculadora = calculadora;
        construir();
    }

    private void construir() {
        JPanel entrada = new JPanel(new FlowLayout(FlowLayout.LEFT));
        entrada.add(new JLabel("Monto total $:"));
        entrada.add(campoMonto);
        entrada.add(botonCalcular);

        areaResultado.setEditable(false);
        areaResultado.setLineWrap(true);
        areaResultado.setWrapStyleWord(true);
        areaResultado.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(areaResultado);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultado y mensajes"));

        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(entrada, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        botonCalcular.addActionListener(evento -> calcularDescuento());
        getRootPane().setDefaultButton(botonCalcular);

        setContentPane(panel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    private void calcularDescuento() {
        try {
            double monto = Double.parseDouble(campoMonto.getText().trim().replace(",", "."));
            ResultadoDescuento resultado = calculadora.calcular(monto);
            agregar("--- Calculo ---\n" + resultado.comoTexto());
        } catch (NumberFormatException e) {
            agregar("[ERROR] Ingrese un monto numerico valido, por ejemplo 25.50");
        } catch (IllegalArgumentException e) {
            agregar("[ERROR] " + e.getMessage());
        }
        campoMonto.selectAll();
        campoMonto.requestFocus();
    }

    public void mostrarConexion(ResultadoConexion conexion) {
        agregar("--- Base de datos ---\n" + conexion.comoTexto());
    }

    public void mostrarCatalogo(List<Producto> productos) {
        StringBuilder texto = new StringBuilder("--- Catalogo de referencia ---\n");
        productos.forEach(p -> texto.append(p.describir()).append('\n'));
        agregar(texto.toString().trim());
    }

    private void agregar(String texto) {
        areaResultado.append(texto + "\n\n");
        areaResultado.setCaretPosition(areaResultado.getDocument().getLength());
    }
}
