package HistoriaSO;

import java.awt.CardLayout;
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.Font;

public class LineaTiempoSO extends javax.swing.JFrame {

    //Declarar variables 
    private Panel1956 panel1956;
    private Panel1962 panel1962;
    private Panel1969 panel1969;
    private Panel1978 panel1978;
    private Panel1979 panel1979;
    private Panel1984 panel1984;
    private Panel1985 panel1985;
    private Panel1987 panel1987;
    private Panel1991 panel1991;
    private Panel1992 panel1992;
    private Panel1995 panel1995;
    private Panel2001 panel2001;
    private Panel2007 panel2007;
    private Panel2008 panel2008;
    private Panel2010 panel2010;
    private Panel2012 panel2012;
    private Panel2015 panel2015;
    private Panel2021 panel2021;
    private CardLayout cardLayout;

    // Lista para mantener el orden de las fechas
    private List<String> fechas;
    private int indiceActual;

    // Mapa de botones por año
    private java.util.Map<String, JButton> botonesPorAnio;

    public LineaTiempoSO() {
        initComponents();
        //Para que salga centrada la ventana
        setLocationRelativeTo(this);

        // Configurar colores personalizados INMEDIATAMENTE después de initComponents
        configurarColoresPersonalizados();

        // Inicializar el mapa de botones
        botonesPorAnio = new java.util.HashMap<>();

        botonesPorAnio.put("1956", Btn156); // Nota: Btn1960 muestra 1956
        botonesPorAnio.put("1962", Btn1962); // Btn1962 muestra 1962
        botonesPorAnio.put("1969", Btn1969);
        botonesPorAnio.put("1978", Btn1978);
        botonesPorAnio.put("1979", Btn1979);
        botonesPorAnio.put("1984", Btn1984);
        botonesPorAnio.put("1985", Btn1985);
        botonesPorAnio.put("1987", Btn1987);
        botonesPorAnio.put("1991", Btn1991);
        botonesPorAnio.put("1992", Btn1992);
        botonesPorAnio.put("1995", Btn1995);
        botonesPorAnio.put("2001", Btn2001);
        botonesPorAnio.put("2007", Btn1959);
        botonesPorAnio.put("2008", Btn2008);
        botonesPorAnio.put("2010", Btn2010);
        botonesPorAnio.put("2012", Btn2012);
        botonesPorAnio.put("2015", Btn2015);
        botonesPorAnio.put("2021", Btn2021);

        // Mostrar mensaje de bienvenida
        JOptionPane.showMessageDialog(this,
                "¡Bienvenido a la Línea de Tiempo de Sistemas Operativos!\n"
                + "Selecciona un evento para comenzar.",
                "Bienvenida",
                JOptionPane.INFORMATION_MESSAGE);

        // Configuramos CardLayout en el PanelContenido
        cardLayout = new CardLayout();
        PanelContenido.setLayout(cardLayout);

        // Inicializamos los paneles
        panel1956 = new Panel1956();
        panel1962 = new Panel1962();
        panel1969 = new Panel1969();
        panel1978 = new Panel1978();
        panel1979 = new Panel1979();
        panel1984 = new Panel1984();
        panel1985 = new Panel1985();
        panel1987 = new Panel1987();
        panel1991 = new Panel1991();
        panel1992 = new Panel1992();
        panel1995 = new Panel1995();
        panel2001 = new Panel2001();
        panel2007 = new Panel2007();
        panel2008 = new Panel2008();
        panel2010 = new Panel2010();
        panel2012 = new Panel2012();
        panel2015 = new Panel2015();
        panel2021 = new Panel2021();

        // Los agregamos con identificadores
        PanelContenido.add(panel1956, "1956");
        PanelContenido.add(panel1962, "1962");
        PanelContenido.add(panel1969, "1969");
        PanelContenido.add(panel1978, "1978");
        PanelContenido.add(panel1979, "1979");
        PanelContenido.add(panel1984, "1984");
        PanelContenido.add(panel1985, "1985");
        PanelContenido.add(panel1987, "1987");
        PanelContenido.add(panel1991, "1991");
        PanelContenido.add(panel1992, "1992");
        PanelContenido.add(panel1995, "1995");
        PanelContenido.add(panel2001, "2001");
        PanelContenido.add(panel2007, "2007");
        PanelContenido.add(panel2008, "2008");
        PanelContenido.add(panel2010, "2010");
        PanelContenido.add(panel2012, "2012");
        PanelContenido.add(panel2015, "2015");
        PanelContenido.add(panel2021, "2021");

        // Configurar la lista de fechas en orden cronológico
        fechas = new ArrayList<>();
        fechas.add("1956");
        fechas.add("1962");
        fechas.add("1969");
        fechas.add("1978");
        fechas.add("1979");
        fechas.add("1984");
        fechas.add("1985");
        fechas.add("1987");
        fechas.add("1991");
        fechas.add("1992");
        fechas.add("1995");
        fechas.add("2001");
        fechas.add("2007");
        fechas.add("2008");
        fechas.add("2010");
        fechas.add("2012");
        fechas.add("2015");
        fechas.add("2021");

        // Iniciar en el primer elemento
        indiceActual = 0;
        mostrarPanel(fechas.get(indiceActual));
        resaltarBotonActual(fechas.get(indiceActual));
    }

    // Método para mostrar el panel que quieras
    private void mostrarPanel(String nombre) {
        cardLayout.show(PanelContenido, nombre);
    }

    // Método para resaltar el botón del año actual
    private void resaltarBotonActual(String anio) {
        // Restablecer todos los bordes a su estado normal
        // Solo cambiar el borde, NO el fondo
        for (JButton boton : botonesPorAnio.values()) {
            boton.setBorder(BorderFactory.createLineBorder(new Color(204, 204, 204), 1));
            // NO restaurar el background aquí para mantener los colores personalizados
        }

        // Resaltar solo el borde del botón actual
        JButton botonActual = botonesPorAnio.get(anio);
        if (botonActual != null) {
            botonActual.setBorder(BorderFactory.createLineBorder(new Color(0, 120, 215), 3));
        }
    }

    private void configurarColoresPersonalizados() {
        // Configurar colores para cada botón
        Btn156.setBackground(new Color(204, 255, 204)); //Verde

        Btn1962.setBackground(new Color(255, 255, 153)); //Amarillo

        Btn1969.setBackground(new Color(153, 255, 204)); // Verde claro

        Btn1978.setBackground(new Color(255, 200, 200)); // Rojo claro

        Btn1979.setBackground(new Color(200, 200, 255)); // Azul claro

        Btn1984.setBackground(new Color(204, 204, 0)); // verde pasto

        Btn1985.setBackground(new Color(200, 255, 255)); // Cian claro

        Btn1987.setBackground(new Color(255, 200, 255)); // Rosa

        Btn1991.setBackground(new Color(255, 220, 180)); // Naranja claro

        Btn1992.setBackground(new Color(180, 255, 180)); // Verde más claro

        Btn1995.setBackground(new Color(0, 204, 204)); // Azul más claro

        Btn2001.setBackground(new Color(255, 180, 180)); // Rojo más claro

        Btn1959.setBackground(new Color(220, 255, 220)); // 2007 - Verde muy claro

        Btn2008.setBackground(new Color(220, 220, 255)); // Azul muy claro

        Btn2010.setBackground(new Color(255, 220, 220)); // Rojo muy claro

        Btn2012.setBackground(new Color(255, 255, 180)); // Amarillo claro

        Btn2015.setBackground(new Color(180, 255, 255)); // Cian

        Btn2021.setBackground(new Color(255, 180, 255)); // Rosa fuerte

        BtnAntes.setBackground(new Color(51, 255, 0)); //Verde Fuerte

        BtnDespues.setBackground(new Color(51, 204, 255));//Azul

        BtnSalir.setBackground(new Color(255, 0, 0));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PanelLineaTiempo = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        Btn1962 = new javax.swing.JButton();
        Btn1979 = new javax.swing.JButton();
        Btn1991 = new javax.swing.JButton();
        Btn1959 = new javax.swing.JButton();
        Btn156 = new javax.swing.JButton();
        Btn1984 = new javax.swing.JButton();
        Btn1992 = new javax.swing.JButton();
        Btn2010 = new javax.swing.JButton();
        Btn1969 = new javax.swing.JButton();
        Btn1995 = new javax.swing.JButton();
        Btn1978 = new javax.swing.JButton();
        Btn1985 = new javax.swing.JButton();
        Btn1987 = new javax.swing.JButton();
        Btn2001 = new javax.swing.JButton();
        Btn2008 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        PanelContenido = new javax.swing.JPanel();
        BtnDespues = new javax.swing.JButton();
        BtnAntes = new javax.swing.JButton();
        BtnSalir = new javax.swing.JButton();
        Btn2012 = new javax.swing.JButton();
        Btn2015 = new javax.swing.JButton();
        Btn2021 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("\"Evolucion Historica de los Sistemas Operativos\"");
        setResizable(false);

        PanelLineaTiempo.setBackground(new java.awt.Color(204, 229, 252));

        jLabel1.setFont(new java.awt.Font("Garamond", 1, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Línea del tiempo de los Sistemas Operativos.");

        Btn1962.setBackground(new java.awt.Color(255, 255, 153));
        Btn1962.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Btn1962.setText("1962");
        Btn1962.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Btn1962.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn1962ActionPerformed(evt);
            }
        });

        Btn1979.setBackground(new java.awt.Color(204, 204, 255));
        Btn1979.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Btn1979.setText("1979");
        Btn1979.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Btn1979.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn1979ActionPerformed(evt);
            }
        });

        Btn1991.setBackground(new java.awt.Color(255, 220, 180));
        Btn1991.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Btn1991.setText("1991");
        Btn1991.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Btn1991.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn1991ActionPerformed(evt);
            }
        });

        Btn1959.setBackground(new java.awt.Color(220, 255, 220));
        Btn1959.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Btn1959.setText("2007");
        Btn1959.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Btn1959.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn1959ActionPerformed(evt);
            }
        });

        Btn156.setBackground(new java.awt.Color(204, 255, 204));
        Btn156.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Btn156.setText("1956 ");
        Btn156.setBorder(null);
        Btn156.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Btn156.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn156ActionPerformed(evt);
            }
        });

        Btn1984.setBackground(new java.awt.Color(204, 204, 0));
        Btn1984.setText("1984");
        Btn1984.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Btn1984.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn1984ActionPerformed(evt);
            }
        });

        Btn1992.setBackground(new java.awt.Color(180, 255, 180));
        Btn1992.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Btn1992.setText("1992");
        Btn1992.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Btn1992.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn1992ActionPerformed(evt);
            }
        });

        Btn2010.setBackground(new java.awt.Color(255, 220, 220));
        Btn2010.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Btn2010.setText("2010");
        Btn2010.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Btn2010.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn2010ActionPerformed(evt);
            }
        });

        Btn1969.setBackground(new java.awt.Color(153, 255, 204));
        Btn1969.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Btn1969.setText("1969");
        Btn1969.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Btn1969.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn1969ActionPerformed(evt);
            }
        });

        Btn1995.setBackground(new java.awt.Color(0, 204, 204));
        Btn1995.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Btn1995.setText("1995");
        Btn1995.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Btn1995.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn1995ActionPerformed(evt);
            }
        });

        Btn1978.setBackground(new java.awt.Color(255, 200, 200));
        Btn1978.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Btn1978.setText("1978");
        Btn1978.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Btn1978.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn1978ActionPerformed(evt);
            }
        });

        Btn1985.setBackground(new java.awt.Color(200, 255, 255));
        Btn1985.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Btn1985.setText("1985");
        Btn1985.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Btn1985.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn1985ActionPerformed(evt);
            }
        });

        Btn1987.setBackground(new java.awt.Color(255, 200, 255));
        Btn1987.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Btn1987.setText("1987");
        Btn1987.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Btn1987.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn1987ActionPerformed(evt);
            }
        });

        Btn2001.setBackground(new java.awt.Color(255, 180, 180));
        Btn2001.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Btn2001.setText("2001");
        Btn2001.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Btn2001.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn2001ActionPerformed(evt);
            }
        });

        Btn2008.setBackground(new java.awt.Color(220, 220, 255));
        Btn2008.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Btn2008.setText("2008");
        Btn2008.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Btn2008.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn2008ActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Garamond", 1, 18)); // NOI18N
        jLabel2.setText("Información:");

        javax.swing.GroupLayout PanelContenidoLayout = new javax.swing.GroupLayout(PanelContenido);
        PanelContenido.setLayout(PanelContenidoLayout);
        PanelContenidoLayout.setHorizontalGroup(
            PanelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 701, Short.MAX_VALUE)
        );
        PanelContenidoLayout.setVerticalGroup(
            PanelContenidoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 280, Short.MAX_VALUE)
        );

        BtnDespues.setBackground(new java.awt.Color(51, 204, 255));
        BtnDespues.setText("Despues");
        BtnDespues.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnDespues.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnDespuesActionPerformed(evt);
            }
        });

        BtnAntes.setBackground(new java.awt.Color(51, 255, 0));
        BtnAntes.setText("Antes");
        BtnAntes.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnAntes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAntesActionPerformed(evt);
            }
        });

        BtnSalir.setBackground(new java.awt.Color(255, 0, 0));
        BtnSalir.setText("Salir");
        BtnSalir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        BtnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSalirActionPerformed(evt);
            }
        });

        Btn2012.setBackground(new java.awt.Color(255, 255, 180));
        Btn2012.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Btn2012.setText("2012");
        Btn2012.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Btn2012.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn2012ActionPerformed(evt);
            }
        });

        Btn2015.setBackground(new java.awt.Color(180, 255, 255));
        Btn2015.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Btn2015.setText("2015");
        Btn2015.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Btn2015.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn2015ActionPerformed(evt);
            }
        });

        Btn2021.setBackground(new java.awt.Color(255, 180, 255));
        Btn2021.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Btn2021.setText("2021");
        Btn2021.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        Btn2021.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btn2021ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout PanelLineaTiempoLayout = new javax.swing.GroupLayout(PanelLineaTiempo);
        PanelLineaTiempo.setLayout(PanelLineaTiempoLayout);
        PanelLineaTiempoLayout.setHorizontalGroup(
            PanelLineaTiempoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(PanelLineaTiempoLayout.createSequentialGroup()
                .addGroup(PanelLineaTiempoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelLineaTiempoLayout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 186, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(PanelLineaTiempoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, PanelLineaTiempoLayout.createSequentialGroup()
                            .addGap(31, 31, 31)
                            .addGroup(PanelLineaTiempoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(PanelLineaTiempoLayout.createSequentialGroup()
                                    .addComponent(BtnAntes, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(199, 199, 199)
                                    .addComponent(BtnDespues, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(BtnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(PanelContenido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(PanelLineaTiempoLayout.createSequentialGroup()
                            .addGap(33, 33, 33)
                            .addGroup(PanelLineaTiempoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(Btn156, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(Btn1985, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(Btn1959, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(PanelLineaTiempoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(PanelLineaTiempoLayout.createSequentialGroup()
                                    .addGap(48, 48, 48)
                                    .addComponent(Btn1962, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelLineaTiempoLayout.createSequentialGroup()
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addGroup(PanelLineaTiempoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(Btn1987, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(Btn2008, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                            .addGroup(PanelLineaTiempoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(Btn1991, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(Btn2010, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(Btn1969, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(43, 43, 43)
                            .addGroup(PanelLineaTiempoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(Btn1978, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(Btn1992, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(Btn2012, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(61, 61, 61)
                            .addGroup(PanelLineaTiempoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(Btn2015, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(Btn1995, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(Btn1979, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(53, 53, 53)
                            .addGroup(PanelLineaTiempoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(Btn1984, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(Btn2001, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(Btn2021, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(0, 44, Short.MAX_VALUE))))
                .addContainerGap(35, Short.MAX_VALUE))
        );
        PanelLineaTiempoLayout.setVerticalGroup(
            PanelLineaTiempoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelLineaTiempoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(PanelLineaTiempoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Btn1962, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn1969, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn1978, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn1979, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn156, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn1984, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(PanelLineaTiempoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Btn1985, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn1992, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn1987, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn1991, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn1995, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn2001, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(PanelLineaTiempoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Btn1959, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn2008, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn2010, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn2012, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn2015, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btn2021, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, Short.MAX_VALUE)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(PanelContenido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(PanelLineaTiempoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnAntes, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnDespues, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(PanelLineaTiempo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(PanelLineaTiempo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Btn156ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn156ActionPerformed
        mostrarPanel("1956");
        indiceActual = fechas.indexOf("1956");
        resaltarBotonActual("1956");
    }//GEN-LAST:event_Btn156ActionPerformed

    private void Btn1962ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn1962ActionPerformed
        // TODO add your handling code here:
        mostrarPanel("1962");
        indiceActual = fechas.indexOf("1962");
        resaltarBotonActual("1962");
    }//GEN-LAST:event_Btn1962ActionPerformed

    private void Btn1969ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn1969ActionPerformed
        // TODO add your handling code here:
        mostrarPanel("1969");
        indiceActual = fechas.indexOf("1969");
        resaltarBotonActual("1969");
    }//GEN-LAST:event_Btn1969ActionPerformed

    private void Btn1978ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn1978ActionPerformed
        // TODO add your handling code here:
        mostrarPanel("1978");
        indiceActual = fechas.indexOf("1978");
        resaltarBotonActual("1978");
    }//GEN-LAST:event_Btn1978ActionPerformed

    private void Btn1979ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn1979ActionPerformed
        // TODO add your handling code here:
        mostrarPanel("1979");
        indiceActual = fechas.indexOf("1979");
        resaltarBotonActual("1979");
    }//GEN-LAST:event_Btn1979ActionPerformed

    private void Btn1984ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn1984ActionPerformed
        // TODO add your handling code here:
        mostrarPanel("1984");
        indiceActual = fechas.indexOf("1984");
        resaltarBotonActual("1984");
    }//GEN-LAST:event_Btn1984ActionPerformed

    private void Btn1985ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn1985ActionPerformed
        // TODO add your handling code here:
        mostrarPanel("1985");
        indiceActual = fechas.indexOf("1985");
        resaltarBotonActual("1985");
    }//GEN-LAST:event_Btn1985ActionPerformed

    private void BtnDespuesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDespuesActionPerformed
        if (indiceActual < fechas.size() - 1) {
            indiceActual++;
            String anioActual = fechas.get(indiceActual);
            mostrarPanel(anioActual);
            resaltarBotonActual(anioActual);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Aquí termina la línea",
                    "Línea de Tiempo",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_BtnDespuesActionPerformed

    private void BtnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSalirActionPerformed
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Estás seguro de que quieres salir?",
                "Salir",
                JOptionPane.YES_NO_OPTION);

        if (respuesta == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }//GEN-LAST:event_BtnSalirActionPerformed

    private void BtnAntesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAntesActionPerformed
        if (indiceActual > 0) {
            indiceActual--;
            String anioActual = fechas.get(indiceActual);
            mostrarPanel(anioActual);
            resaltarBotonActual(anioActual);
        } else {
            JOptionPane.showMessageDialog(this,
                    "No hay eventos anteriores",
                    "Línea de Tiempo",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_BtnAntesActionPerformed

    private void Btn1987ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn1987ActionPerformed
        // TODO add your handling code here:
        mostrarPanel("1987");
        indiceActual = fechas.indexOf("1987");
        resaltarBotonActual("1987");
    }//GEN-LAST:event_Btn1987ActionPerformed

    private void Btn1991ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn1991ActionPerformed
        mostrarPanel("1991");
        indiceActual = fechas.indexOf("1991");
        resaltarBotonActual("1991");
    }//GEN-LAST:event_Btn1991ActionPerformed

    private void Btn1992ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn1992ActionPerformed
        mostrarPanel("1992");
        indiceActual = fechas.indexOf("1992");
        resaltarBotonActual("1992");
    }//GEN-LAST:event_Btn1992ActionPerformed

    private void Btn1995ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn1995ActionPerformed
        mostrarPanel("1995");
        indiceActual = fechas.indexOf("1995");
        resaltarBotonActual("1995");
    }//GEN-LAST:event_Btn1995ActionPerformed

    private void Btn2010ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn2010ActionPerformed
        mostrarPanel("2010");
        indiceActual = fechas.indexOf("2010");
        resaltarBotonActual("2010");
    }//GEN-LAST:event_Btn2010ActionPerformed

    private void Btn2001ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn2001ActionPerformed
        // TODO add your handling code here:
        mostrarPanel("2001");
        indiceActual = fechas.indexOf("2001");
        resaltarBotonActual("2001");
    }//GEN-LAST:event_Btn2001ActionPerformed

    private void Btn1959ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn1959ActionPerformed
        mostrarPanel("2007");
        indiceActual = fechas.indexOf("2007");
        resaltarBotonActual("2007");
    }//GEN-LAST:event_Btn1959ActionPerformed

    private void Btn2008ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn2008ActionPerformed
        mostrarPanel("2008");
        indiceActual = fechas.indexOf("2008");
        resaltarBotonActual("2008");
    }//GEN-LAST:event_Btn2008ActionPerformed

    private void Btn2012ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn2012ActionPerformed
        mostrarPanel("2012");
        indiceActual = fechas.indexOf("2012");
        resaltarBotonActual("2012");
    }//GEN-LAST:event_Btn2012ActionPerformed

    private void Btn2015ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn2015ActionPerformed
        mostrarPanel("2015");
        indiceActual = fechas.indexOf("2015");
        resaltarBotonActual("2015");
    }//GEN-LAST:event_Btn2015ActionPerformed

    private void Btn2021ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btn2021ActionPerformed
        mostrarPanel("2021");
        indiceActual = fechas.indexOf("2021");
        resaltarBotonActual("2021");
    }//GEN-LAST:event_Btn2021ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(LineaTiempoSO.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(LineaTiempoSO.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(LineaTiempoSO.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(LineaTiempoSO.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LineaTiempoSO().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Btn156;
    private javax.swing.JButton Btn1959;
    private javax.swing.JButton Btn1962;
    private javax.swing.JButton Btn1969;
    private javax.swing.JButton Btn1978;
    private javax.swing.JButton Btn1979;
    private javax.swing.JButton Btn1984;
    private javax.swing.JButton Btn1985;
    private javax.swing.JButton Btn1987;
    private javax.swing.JButton Btn1991;
    private javax.swing.JButton Btn1992;
    private javax.swing.JButton Btn1995;
    private javax.swing.JButton Btn2001;
    private javax.swing.JButton Btn2008;
    private javax.swing.JButton Btn2010;
    private javax.swing.JButton Btn2012;
    private javax.swing.JButton Btn2015;
    private javax.swing.JButton Btn2021;
    private javax.swing.JButton BtnAntes;
    private javax.swing.JButton BtnDespues;
    private javax.swing.JButton BtnSalir;
    private javax.swing.JPanel PanelContenido;
    private javax.swing.JPanel PanelLineaTiempo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    // End of variables declaration//GEN-END:variables
}
