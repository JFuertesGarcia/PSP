import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

boolean finalizado = false;

void main() {
    Caballo c1 = new Caballo();
    Caballo c2 = new Caballo();
    Caballo c3 = new Caballo();

    c1.start();
    c2.start();
    c3.start();

    SwingUtilities.invokeLater(new Runnable() {
        @Override
        public void run() {
            JFrame frame = new JFrame("Carrera caballos");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(600, 500);
            frame.setLocationRelativeTo(null);
            frame.setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));

            JPanel panelFila1 = new JPanel(new BorderLayout(25, 0));
            panelFila1.setBorder(new EmptyBorder(15, 15, 15, 15));
            JLabel caballo1 = new JLabel("Caballo 1");
            JLabel prioridad1 = new JLabel("Prioridad: " + c1.getPrioridad());

            JSlider slider1 = new JSlider(JSlider.HORIZONTAL, 1, 10, 5);
            slider1.setMajorTickSpacing(1);
            slider1.setPaintTicks(true);
            slider1.setPaintLabels(true);
            slider1.setSnapToTicks(true);

            panelFila1.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

            JProgressBar barra1 = new JProgressBar();
            barra1.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));

            JPanel panelFila2 = new JPanel(new BorderLayout(25, 0));
            panelFila2.setBorder(new EmptyBorder(15, 15, 15, 15));
            JLabel caballo2 = new JLabel("Caballo 2");
            JLabel prioridad2 = new JLabel("Prioridad: " + c2.getPrioridad());

            JSlider slider2 = new JSlider(JSlider.HORIZONTAL, 1, 10, 5);
            slider2.setMajorTickSpacing(1);
            slider2.setPaintTicks(true);
            slider2.setPaintLabels(true);
            slider2.setSnapToTicks(true);

            panelFila2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

            JProgressBar barra2 = new JProgressBar();
            barra2.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));

            JPanel panelFila3 = new JPanel(new BorderLayout(25, 0));
            panelFila3.setBorder(new EmptyBorder(15, 15, 15, 15));
            JLabel caballo3 = new JLabel("Caballo 3");
            JLabel prioridad3 = new JLabel("Prioridad: " + c3.getPrioridad());

            JSlider slider3 = new JSlider(JSlider.HORIZONTAL, 1, 10, 5);
            slider3.setMajorTickSpacing(1);
            slider3.setPaintTicks(true);
            slider3.setPaintLabels(true);
            slider3.setSnapToTicks(true);

            panelFila3.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

            JProgressBar barra3 = new JProgressBar();
            barra3.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));

            JLabel textoFinal = new JLabel();

            slider1.addChangeListener(new ChangeListener() {
                @Override
                public void stateChanged(ChangeEvent e) {
                    c1.setPrioridad(slider1.getValue());
                    prioridad1.setText("Prioridad: " + slider1.getValue());
                }
            });

            slider2.addChangeListener(new ChangeListener() {
                @Override
                public void stateChanged(ChangeEvent e) {
                    c2.setPrioridad(slider2.getValue());
                    prioridad2.setText("Prioridad: " + slider2.getValue());
                }
            });

            slider3.addChangeListener(new ChangeListener() {
                @Override
                public void stateChanged(ChangeEvent e) {
                    c3.setPrioridad(slider3.getValue());
                    prioridad3.setText("Prioridad: " + slider3.getValue());
                }
            });

            Timer timer1 = new Timer(50, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    barra1.setValue(c1.getProgreso());
                    if (c1.getProgreso() >= 100) {
                        ((Timer) e.getSource()).stop();
                        if (!finalizado) {
                            textoFinal.setText("Ganador: 1");
                            finalizado = true;
                        }
                    }
                }
            });

            Timer timer2 = new Timer(50, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    barra2.setValue(c2.getProgreso());
                    if (c2.getProgreso() >= 100) {
                        ((Timer) e.getSource()).stop();
                        if (!finalizado) {
                            textoFinal.setText("Ganador: 2");
                            finalizado = true;
                        }
                    }
                }
            });

            Timer timer3 = new Timer(50, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    barra3.setValue(c3.getProgreso());
                    if (c3.getProgreso() >= 100) {
                        ((Timer) e.getSource()).stop();
                        if (!finalizado) {
                            textoFinal.setText("Ganador: 3");
                            finalizado = true;
                        }
                    }
                }
            });

            panelFila1.add(caballo1, BorderLayout.WEST);
            panelFila1.add(prioridad1, BorderLayout.EAST);
            panelFila1.add(slider1, BorderLayout.CENTER);

            panelFila2.add(caballo2, BorderLayout.WEST);
            panelFila2.add(prioridad2, BorderLayout.EAST);
            panelFila2.add(slider2, BorderLayout.CENTER);

            panelFila3.add(caballo3, BorderLayout.WEST);
            panelFila3.add(prioridad3, BorderLayout.EAST);
            panelFila3.add(slider3, BorderLayout.CENTER);

            timer1.start();
            timer2.start();
            timer3.start();

            frame.add(panelFila1);
            frame.add(barra1);
            frame.add(panelFila2);
            frame.add(barra2);
            frame.add(panelFila3);
            frame.add(barra3);
            frame.add(textoFinal);
            frame.setVisible(true);
        }
    });
}