package ventanas;

import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.MessageFormat;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class interface_torneo extends javax.swing.JFrame {

    public interface_torneo() {
        initComponents();

        setIconImage(new ImageIcon(getClass().getResource("/imagenes/Logo_mini.jpg")).getImage());
        this.setLocationRelativeTo(null);
        lbl_fondo_Crono_interno.setVisible(false);
        jp_menu.setVisible(true);
        jp_cronograma.setVisible(false);
        jpp_fixturys.setVisible(false);
        jp_configuracion.setVisible(false);
        jp_horarios.setVisible(false);
        jp_registro_nuevo.setVisible(false);
        //jp_fixtury1.setVisible(false);
        txt_Usuario.requestFocus();
        mostrarequipos("");

    }

    void mostrarequipos(String valor) {

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("CODIGO");
        modelo.addColumn("EQUIPO");
        jt_lista.setModel(modelo);

        String sql = "";
        if (valor.equals("")) {
            sql = "SELECT * FROM lista_de_equipos";
        } else {
            sql = "SELECT * FROM lista_de_equipos WHERE  Nombre=+valor";
        }
        String[] datos = new String[2];
        try {
            Statement st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {

                datos[0] = rs.getString(1);
                datos[1] = rs.getString(2);

                modelo.addRow(datos);
            }
        } catch (SQLException ex) {
            Logger.getLogger(interface_torneo.class.getName()).log(Level.SEVERE, null, ex);

        }
    }

    void mostrarCronograma(String valor) {

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("Equipos inscritos");
        jt_cronograma.setModel(modelo);

        String sql = "";
        if (valor.equals("")) {
            sql = "SELECT * FROM lista_de_equipos";
        } else {
            sql = "SELECT * FROM lista_de_equipos WHERE  Nombre=+valor";
        }
        String[] datos = new String[2];
        try {
            Statement st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {

                datos[0] = rs.getString(2);

                modelo.addRow(datos);
            }
        } catch (SQLException ex) {
            Logger.getLogger(interface_torneo.class.getName()).log(Level.SEVERE, null, ex);

        }
    }

    void mostrarHorarios(String valor) {
        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("HORA");
        modelo.addColumn("EQUIPO LOCAL");
        modelo.addColumn("VS");
        modelo.addColumn("EQUIPO VISITANTE");
        jt_horarios.setModel(modelo);

        String sql = "";
        if (valor.equals("")) {
            sql = "SELECT * FROM horarios";
        } else {
            sql = "SELECT * FROM horarios WHERE  Nombre=+valor";
        }
        String[] datos = new String[5];
        try {
            Statement st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {

                datos[0] = rs.getString(2);
                datos[1] = rs.getString(3);
                datos[2] = rs.getString(4);
                datos[3] = rs.getString(5);
                modelo.addRow(datos);
            }
        } catch (SQLException ex) {
            Logger.getLogger(interface_torneo.class.getName()).log(Level.SEVERE, null, ex);

        }

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jp_principal = new javax.swing.JPanel();
        jp_superior = new javax.swing.JPanel();
        lbl_slogan = new javax.swing.JLabel();
        lbl_minimizar = new javax.swing.JLabel();
        lbl_salir = new javax.swing.JLabel();
        lbl_nombre_app = new javax.swing.JLabel();
        lbl_logo = new javax.swing.JLabel();
        jSeparator4 = new javax.swing.JSeparator();
        jSeparator5 = new javax.swing.JSeparator();
        jp_ingreso = new javax.swing.JPanel();
        ingreso = new javax.swing.JPanel();
        lbl_tit_contraseña = new javax.swing.JLabel();
        lbl_tit_usuario = new javax.swing.JLabel();
        lbl_img_usuario = new javax.swing.JLabel();
        lbl_registro_nuevo = new javax.swing.JLabel();
        txt_Usuario = new javax.swing.JTextField();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        jpass_contraseña = new javax.swing.JPasswordField();
        lbl_img_Usuario = new javax.swing.JLabel();
        lbl_img_contraseña = new javax.swing.JLabel();
        btn_enter_ingreso = new javax.swing.JButton();
        lbl_fondo_registro = new javax.swing.JLabel();
        jp_registro_nuevo = new javax.swing.JPanel();
        lbl_tit_reg_nuevo = new javax.swing.JLabel();
        lbl_tit_reg_nombre = new javax.swing.JLabel();
        lbl_tit_reg_apellido = new javax.swing.JLabel();
        lbl_tit_reg_documento = new javax.swing.JLabel();
        lbl_tit_reg_correo = new javax.swing.JLabel();
        lbl_tit_reg_teléfono = new javax.swing.JLabel();
        lbl_tit_reg_usuario = new javax.swing.JLabel();
        lbl_tit_reg_contraseña = new javax.swing.JLabel();
        btn_enter_reg_nuevo = new javax.swing.JButton();
        txt_reg_nuevo_nombre = new javax.swing.JTextField();
        txt_reg_nuevo_apellido = new javax.swing.JTextField();
        txt_reg_nuevo_documento = new javax.swing.JTextField();
        txt_reg_nuevo_correo = new javax.swing.JTextField();
        txt_reg_nuevo_teléfono = new javax.swing.JTextField();
        txt_reg_nuevo_usuario = new javax.swing.JTextField();
        txt_reg_nuevo_contraseña = new javax.swing.JTextField();
        lbl_fondo_reg_nuevo = new javax.swing.JLabel();
        jp_menu = new javax.swing.JPanel();
        lbl_img_Cronograma = new javax.swing.JLabel();
        lbl_img_Horarios = new javax.swing.JLabel();
        lbl_img_configuracion = new javax.swing.JLabel();
        lbl_tit_Cronograma = new javax.swing.JLabel();
        lbl_tit_Horarios = new javax.swing.JLabel();
        lbl_tit_configuracion = new javax.swing.JLabel();
        lbl_calculadora = new javax.swing.JLabel();
        lbl_internet = new javax.swing.JLabel();
        lbl_musica = new javax.swing.JLabel();
        lbl_img_fondo = new javax.swing.JLabel();
        jp_configuracion = new javax.swing.JPanel();
        lbl_Config_interno = new javax.swing.JLabel();
        lbl_Volver_Config = new javax.swing.JLabel();
        txt_Nombre_equipos = new javax.swing.JTextField();
        nombre_equipo = new javax.swing.JLabel();
        btn_agregar_equipo = new javax.swing.JButton();
        btn_cronograma = new javax.swing.JButton();
        btn_horarios_desde_cronograma = new javax.swing.JButton();
        btn_vaciar_tabla = new javax.swing.JButton();
        btn_eliminar_campo = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jt_lista = new javax.swing.JTable();
        lbl_fondo_Config_interno = new javax.swing.JLabel();
        jp_cronograma = new javax.swing.JPanel();
        lbl_Crono_inter = new javax.swing.JLabel();
        lbl_Volver_Cronograma = new javax.swing.JLabel();
        lbl_tit_cronograma = new javax.swing.JLabel();
        btn_horarios = new javax.swing.JButton();
        btn_regersa_CONFIGURACION = new javax.swing.JButton();
        lbl_grupoA = new javax.swing.JLabel();
        lbl_equipo_1 = new javax.swing.JLabel();
        btn_equipo1 = new javax.swing.JButton();
        lbl_equipo_2 = new javax.swing.JLabel();
        btn_equipo2 = new javax.swing.JButton();
        lbl_equipo_3 = new javax.swing.JLabel();
        btn_equipo3 = new javax.swing.JButton();
        lbl_equipo_4 = new javax.swing.JLabel();
        btn_equipo4 = new javax.swing.JButton();
        lbl_grupoB = new javax.swing.JLabel();
        lbl_equipo_5 = new javax.swing.JLabel();
        btn_equipo5 = new javax.swing.JButton();
        lbl_equipo_6 = new javax.swing.JLabel();
        btn_equipo6 = new javax.swing.JButton();
        lbl_equipo_7 = new javax.swing.JLabel();
        btn_equipo7 = new javax.swing.JButton();
        lbl_equipo_8 = new javax.swing.JLabel();
        btn_equipo8 = new javax.swing.JButton();
        btn_fixtury = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jt_cronograma = new javax.swing.JTable();
        lbl_fondo_Crono_interno = new javax.swing.JLabel();
        jpp_fixturys = new javax.swing.JTabbedPane();
        jp_fixtury1 = new javax.swing.JPanel();
        lbl_llaveA = new javax.swing.JLabel();
        lbl_equipo1_fix = new javax.swing.JLabel();
        txt_horaA = new javax.swing.JTextField();
        lbl_equipo2_fix = new javax.swing.JLabel();
        lbl_llaveB = new javax.swing.JLabel();
        lbl_equipo3_fix = new javax.swing.JLabel();
        txt_horaB = new javax.swing.JTextField();
        lbl_equipo4_fix = new javax.swing.JLabel();
        lbl_llaveC = new javax.swing.JLabel();
        lbl_equipo5_fix = new javax.swing.JLabel();
        txt_horaC = new javax.swing.JTextField();
        lbl_equipo6_fix = new javax.swing.JLabel();
        lbl_llaveD = new javax.swing.JLabel();
        lbl_equipo7_fix = new javax.swing.JLabel();
        txt_horaD = new javax.swing.JTextField();
        lbl_equipo8_fix = new javax.swing.JLabel();
        btn_generar_reporte = new javax.swing.JButton();
        txt_GanadorA = new javax.swing.JTextField();
        txt_GanadorB = new javax.swing.JTextField();
        txt_GanadorC = new javax.swing.JTextField();
        txt_GanadorD = new javax.swing.JTextField();
        lbl_fondo_fixtury = new javax.swing.JLabel();
        jp_fixtury2 = new javax.swing.JPanel();
        lbl_tit_CruzadoA = new javax.swing.JLabel();
        lbl_tit_CruzadoB = new javax.swing.JLabel();
        txt_Ganador_llaveA = new javax.swing.JTextField();
        txt_HoraCruzadoA = new javax.swing.JTextField();
        txt_Ganador_llaveB = new javax.swing.JTextField();
        txt_Ganador_llaveC = new javax.swing.JTextField();
        txt_HoraCruzadoB = new javax.swing.JTextField();
        txt_Ganador_llaveD = new javax.swing.JTextField();
        txt_Ganador_CruzadoA = new javax.swing.JTextField();
        txt_Ganador_CruzadoB = new javax.swing.JTextField();
        lbl_tit_Campeon = new javax.swing.JLabel();
        btn_Generar_reporte_cruzados = new javax.swing.JButton();
        lbl_fonfo_fix_cruzados = new javax.swing.JLabel();
        jp_fixtury3 = new javax.swing.JPanel();
        lbl_Campeon = new javax.swing.JLabel();
        btn_Generar_reporte_final = new javax.swing.JButton();
        txt_GanadorCruzadoA = new javax.swing.JTextField();
        txt_Hora_final = new javax.swing.JTextField();
        txt_GanadorCruzadoB = new javax.swing.JTextField();
        lbl_fondoFinalFIX = new javax.swing.JLabel();
        jp_horarios = new javax.swing.JPanel();
        lbl_hor_interno = new javax.swing.JLabel();
        lbl_Volver_Horarios = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jt_horarios = new javax.swing.JTable();
        LBL_TIT_HORARIOS = new javax.swing.JLabel();
        btn_imprimir_horarios = new javax.swing.JButton();
        btn_regresa_cronograma = new javax.swing.JButton();
        btn_ira_fix = new javax.swing.JButton();
        lbl_fondo_Hora_interno = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(815, 660));
        setUndecorated(true);
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jp_principal.setBackground(new java.awt.Color(51, 51, 51));
        jp_principal.setForeground(new java.awt.Color(102, 102, 102));
        jp_principal.setPreferredSize(new java.awt.Dimension(750, 660));
        jp_principal.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jp_superior.setBackground(new java.awt.Color(0, 0, 0));
        jp_superior.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(238, 112, 82)));
        jp_superior.setForeground(new java.awt.Color(204, 204, 204));
        jp_superior.setMaximumSize(new java.awt.Dimension(815, 560));
        jp_superior.setMinimumSize(new java.awt.Dimension(815, 650));
        jp_superior.setPreferredSize(new java.awt.Dimension(815, 100));
        jp_superior.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_slogan.setBackground(new java.awt.Color(238, 112, 82));
        lbl_slogan.setFont(new java.awt.Font("Comic Sans MS", 3, 18)); // NOI18N
        lbl_slogan.setForeground(new java.awt.Color(238, 112, 82));
        lbl_slogan.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_slogan.setText("ADMINISTRADOR DE TORNEOS DE FÚTBOL DE SALÓN");
        jp_superior.add(lbl_slogan, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 820, -1));

        lbl_minimizar.setBackground(new java.awt.Color(238, 112, 82));
        lbl_minimizar.setForeground(new java.awt.Color(238, 112, 82));
        lbl_minimizar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_minimizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Expand_Arrow_32px.png"))); // NOI18N
        lbl_minimizar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lbl_minimizar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl_minimizarMouseClicked(evt);
            }
        });
        jp_superior.add(lbl_minimizar, new org.netbeans.lib.awtextra.AbsoluteConstraints(763, 50, 50, 50));

        lbl_salir.setBackground(new java.awt.Color(238, 112, 82));
        lbl_salir.setForeground(new java.awt.Color(238, 112, 82));
        lbl_salir.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_salir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Multiply_32px.png"))); // NOI18N
        lbl_salir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lbl_salir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl_salirMouseClicked(evt);
            }
        });
        jp_superior.add(lbl_salir, new org.netbeans.lib.awtextra.AbsoluteConstraints(763, 0, 50, 50));

        lbl_nombre_app.setBackground(new java.awt.Color(238, 112, 82));
        lbl_nombre_app.setFont(new java.awt.Font("Georgia", 3, 26)); // NOI18N
        lbl_nombre_app.setForeground(new java.awt.Color(238, 112, 82));
        lbl_nombre_app.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_nombre_app.setText("JAGA");
        jp_superior.add(lbl_nombre_app, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 820, 20));

        lbl_logo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Logo_mini_1.jpg"))); // NOI18N
        jp_superior.add(lbl_logo, new org.netbeans.lib.awtextra.AbsoluteConstraints(5, 5, 90, 90));

        jSeparator4.setBackground(new java.awt.Color(204, 204, 204));
        jSeparator4.setForeground(new java.awt.Color(238, 112, 82));
        jp_superior.add(jSeparator4, new org.netbeans.lib.awtextra.AbsoluteConstraints(365, 80, 90, 10));

        jSeparator5.setBackground(new java.awt.Color(204, 204, 204));
        jSeparator5.setForeground(new java.awt.Color(238, 112, 82));
        jp_superior.add(jSeparator5, new org.netbeans.lib.awtextra.AbsoluteConstraints(365, 70, 90, 10));

        jp_principal.add(jp_superior, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 815, 100));

        jp_ingreso.setBackground(new java.awt.Color(0, 0, 0));
        jp_ingreso.setForeground(new java.awt.Color(204, 204, 204));
        jp_ingreso.setMaximumSize(new java.awt.Dimension(815, 560));
        jp_ingreso.setMinimumSize(new java.awt.Dimension(815, 650));
        jp_ingreso.setPreferredSize(new java.awt.Dimension(815, 560));
        jp_ingreso.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        ingreso.setBackground(new java.awt.Color(0, 0, 0));
        ingreso.setMinimumSize(new java.awt.Dimension(815, 560));
        ingreso.setPreferredSize(new java.awt.Dimension(815, 560));
        ingreso.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                ingresoKeyPressed(evt);
            }
        });
        ingreso.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_tit_contraseña.setBackground(new java.awt.Color(238, 112, 82));
        lbl_tit_contraseña.setFont(new java.awt.Font("Comic Sans MS", 3, 18)); // NOI18N
        lbl_tit_contraseña.setForeground(new java.awt.Color(238, 112, 82));
        lbl_tit_contraseña.setText("Contraseña");
        ingreso.add(lbl_tit_contraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 150, -1, -1));

        lbl_tit_usuario.setBackground(new java.awt.Color(238, 112, 82));
        lbl_tit_usuario.setFont(new java.awt.Font("Comic Sans MS", 3, 18)); // NOI18N
        lbl_tit_usuario.setForeground(new java.awt.Color(238, 112, 82));
        lbl_tit_usuario.setText("Usuario");
        ingreso.add(lbl_tit_usuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 150, -1, -1));

        lbl_img_usuario.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_img_usuario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_User_96px_2.png"))); // NOI18N
        lbl_img_usuario.setPreferredSize(new java.awt.Dimension(90, 96));
        ingreso.add(lbl_img_usuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 80, 90, 90));

        lbl_registro_nuevo.setBackground(new java.awt.Color(238, 112, 82));
        lbl_registro_nuevo.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        lbl_registro_nuevo.setForeground(new java.awt.Color(238, 112, 82));
        lbl_registro_nuevo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_registro_nuevo.setText("REGISTRARSE");
        lbl_registro_nuevo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lbl_registro_nuevo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl_registro_nuevoMouseClicked(evt);
            }
        });
        ingreso.add(lbl_registro_nuevo, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 430, 150, 30));

        txt_Usuario.setBackground(new java.awt.Color(0, 0, 0));
        txt_Usuario.setFont(new java.awt.Font("Comic Sans MS", 0, 14)); // NOI18N
        txt_Usuario.setForeground(new java.awt.Color(255, 112, 82));
        txt_Usuario.setText("Ingrese Usuario");
        txt_Usuario.setBorder(null);
        txt_Usuario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                txt_UsuarioMouseClicked(evt);
            }
        });
        txt_Usuario.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txt_UsuarioKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txt_UsuarioKeyTyped(evt);
            }
        });
        ingreso.add(txt_Usuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 190, 150, 20));

        jSeparator1.setBackground(new java.awt.Color(204, 204, 204));
        jSeparator1.setForeground(new java.awt.Color(238, 112, 82));
        ingreso.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 220, 200, 20));

        jSeparator2.setBackground(new java.awt.Color(204, 204, 204));
        jSeparator2.setForeground(new java.awt.Color(238, 112, 82));
        ingreso.add(jSeparator2, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 220, 200, -1));

        jpass_contraseña.setBackground(new java.awt.Color(0, 0, 0));
        jpass_contraseña.setFont(new java.awt.Font("Comic Sans MS", 0, 14)); // NOI18N
        jpass_contraseña.setForeground(new java.awt.Color(255, 112, 82));
        jpass_contraseña.setText("****");
        jpass_contraseña.setBorder(null);
        jpass_contraseña.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jpass_contraseñaMouseClicked(evt);
            }
        });
        jpass_contraseña.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jpass_contraseñaKeyPressed(evt);
            }
        });
        ingreso.add(jpass_contraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 190, 150, 20));

        lbl_img_Usuario.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_img_Usuario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_user_32px_1.png"))); // NOI18N
        ingreso.add(lbl_img_Usuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 180, 40, 40));

        lbl_img_contraseña.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_img_contraseña.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Key_32px.png"))); // NOI18N
        ingreso.add(lbl_img_contraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 180, 40, 40));

        btn_enter_ingreso.setFont(new java.awt.Font("Comic Sans MS", 0, 18)); // NOI18N
        btn_enter_ingreso.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Enter_OFF.png"))); // NOI18N
        btn_enter_ingreso.setBorder(null);
        btn_enter_ingreso.setBorderPainted(false);
        btn_enter_ingreso.setContentAreaFilled(false);
        btn_enter_ingreso.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_enter_ingreso.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Enter_ON.png"))); // NOI18N
        btn_enter_ingreso.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Enter_ON.png"))); // NOI18N
        btn_enter_ingreso.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Enter_ON.png"))); // NOI18N
        btn_enter_ingreso.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_enter_ingresoMouseClicked(evt);
            }
        });
        btn_enter_ingreso.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_enter_ingresoActionPerformed(evt);
            }
        });
        btn_enter_ingreso.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                btn_enter_ingresoKeyPressed(evt);
            }
        });
        ingreso.add(btn_enter_ingreso, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 420, 120, 40));

        lbl_fondo_registro.setBackground(new java.awt.Color(238, 112, 82));
        lbl_fondo_registro.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        lbl_fondo_registro.setForeground(new java.awt.Color(238, 112, 82));
        lbl_fondo_registro.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_fondo_registro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/LOGO_TORNEO-.jpg"))); // NOI18N
        lbl_fondo_registro.setPreferredSize(new java.awt.Dimension(750, 530));
        ingreso.add(lbl_fondo_registro, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 30, 815, 530));

        jp_ingreso.add(ingreso, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 815, 560));

        jp_principal.add(jp_ingreso, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 815, 560));

        jp_registro_nuevo.setBackground(new java.awt.Color(0, 0, 0));
        jp_registro_nuevo.setMaximumSize(new java.awt.Dimension(815, 560));
        jp_registro_nuevo.setMinimumSize(new java.awt.Dimension(815, 650));
        jp_registro_nuevo.setPreferredSize(new java.awt.Dimension(815, 530));
        jp_registro_nuevo.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_tit_reg_nuevo.setBackground(new java.awt.Color(238, 112, 82));
        lbl_tit_reg_nuevo.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        lbl_tit_reg_nuevo.setForeground(new java.awt.Color(238, 112, 82));
        lbl_tit_reg_nuevo.setText("REGISTRO NUEVO USUARIO");
        jp_registro_nuevo.add(lbl_tit_reg_nuevo, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 90, -1, -1));

        lbl_tit_reg_nombre.setBackground(new java.awt.Color(238, 112, 82));
        lbl_tit_reg_nombre.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        lbl_tit_reg_nombre.setForeground(new java.awt.Color(238, 112, 82));
        lbl_tit_reg_nombre.setText("NOMBRE :");
        jp_registro_nuevo.add(lbl_tit_reg_nombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 180, -1, -1));

        lbl_tit_reg_apellido.setBackground(new java.awt.Color(238, 112, 82));
        lbl_tit_reg_apellido.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        lbl_tit_reg_apellido.setForeground(new java.awt.Color(238, 112, 82));
        lbl_tit_reg_apellido.setText("APELLIDO :");
        jp_registro_nuevo.add(lbl_tit_reg_apellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 180, -1, -1));

        lbl_tit_reg_documento.setBackground(new java.awt.Color(238, 112, 82));
        lbl_tit_reg_documento.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        lbl_tit_reg_documento.setForeground(new java.awt.Color(238, 112, 82));
        lbl_tit_reg_documento.setText("DOCUMENTO :");
        jp_registro_nuevo.add(lbl_tit_reg_documento, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 230, -1, -1));

        lbl_tit_reg_correo.setBackground(new java.awt.Color(238, 112, 82));
        lbl_tit_reg_correo.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        lbl_tit_reg_correo.setForeground(new java.awt.Color(238, 112, 82));
        lbl_tit_reg_correo.setText("CORREO ELECTRÓNICO :");
        jp_registro_nuevo.add(lbl_tit_reg_correo, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 280, -1, -1));

        lbl_tit_reg_teléfono.setBackground(new java.awt.Color(238, 112, 82));
        lbl_tit_reg_teléfono.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        lbl_tit_reg_teléfono.setForeground(new java.awt.Color(238, 112, 82));
        lbl_tit_reg_teléfono.setText("TELÉFONO :");
        jp_registro_nuevo.add(lbl_tit_reg_teléfono, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 230, -1, -1));

        lbl_tit_reg_usuario.setBackground(new java.awt.Color(238, 112, 82));
        lbl_tit_reg_usuario.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        lbl_tit_reg_usuario.setForeground(new java.awt.Color(238, 112, 82));
        lbl_tit_reg_usuario.setText("USUARIO :");
        jp_registro_nuevo.add(lbl_tit_reg_usuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 330, -1, -1));

        lbl_tit_reg_contraseña.setBackground(new java.awt.Color(238, 112, 82));
        lbl_tit_reg_contraseña.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        lbl_tit_reg_contraseña.setForeground(new java.awt.Color(238, 112, 82));
        lbl_tit_reg_contraseña.setText("CONTRASEÑA :");
        jp_registro_nuevo.add(lbl_tit_reg_contraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 330, -1, -1));

        btn_enter_reg_nuevo.setFont(new java.awt.Font("Comic Sans MS", 0, 18)); // NOI18N
        btn_enter_reg_nuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Enter_OFF.png"))); // NOI18N
        btn_enter_reg_nuevo.setBorder(null);
        btn_enter_reg_nuevo.setBorderPainted(false);
        btn_enter_reg_nuevo.setContentAreaFilled(false);
        btn_enter_reg_nuevo.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        btn_enter_reg_nuevo.setRolloverIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Enter_ON.png"))); // NOI18N
        btn_enter_reg_nuevo.setRolloverSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Enter_ON.png"))); // NOI18N
        btn_enter_reg_nuevo.setSelectedIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Enter_ON.png"))); // NOI18N
        btn_enter_reg_nuevo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btn_enter_reg_nuevoMouseClicked(evt);
            }
        });
        btn_enter_reg_nuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_enter_reg_nuevoActionPerformed(evt);
            }
        });
        jp_registro_nuevo.add(btn_enter_reg_nuevo, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 450, 120, 40));

        txt_reg_nuevo_nombre.setBackground(new java.awt.Color(204, 204, 204));
        txt_reg_nuevo_nombre.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        txt_reg_nuevo_nombre.setForeground(new java.awt.Color(238, 112, 82));
        txt_reg_nuevo_nombre.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_reg_nuevo_nombre.setOpaque(false);
        txt_reg_nuevo_nombre.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txt_reg_nuevo_nombreKeyTyped(evt);
            }
        });
        jp_registro_nuevo.add(txt_reg_nuevo_nombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 180, 210, -1));

        txt_reg_nuevo_apellido.setBackground(new java.awt.Color(204, 204, 204));
        txt_reg_nuevo_apellido.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        txt_reg_nuevo_apellido.setForeground(new java.awt.Color(238, 112, 82));
        txt_reg_nuevo_apellido.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_reg_nuevo_apellido.setOpaque(false);
        txt_reg_nuevo_apellido.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txt_reg_nuevo_apellidoKeyTyped(evt);
            }
        });
        jp_registro_nuevo.add(txt_reg_nuevo_apellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 180, 210, -1));

        txt_reg_nuevo_documento.setBackground(new java.awt.Color(204, 204, 204));
        txt_reg_nuevo_documento.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        txt_reg_nuevo_documento.setForeground(new java.awt.Color(238, 112, 82));
        txt_reg_nuevo_documento.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_reg_nuevo_documento.setOpaque(false);
        txt_reg_nuevo_documento.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txt_reg_nuevo_documentoKeyTyped(evt);
            }
        });
        jp_registro_nuevo.add(txt_reg_nuevo_documento, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 230, 140, -1));

        txt_reg_nuevo_correo.setBackground(new java.awt.Color(204, 204, 204));
        txt_reg_nuevo_correo.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        txt_reg_nuevo_correo.setForeground(new java.awt.Color(238, 112, 82));
        txt_reg_nuevo_correo.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_reg_nuevo_correo.setOpaque(false);
        txt_reg_nuevo_correo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txt_reg_nuevo_correoKeyTyped(evt);
            }
        });
        jp_registro_nuevo.add(txt_reg_nuevo_correo, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 280, 340, -1));

        txt_reg_nuevo_teléfono.setBackground(new java.awt.Color(204, 204, 204));
        txt_reg_nuevo_teléfono.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        txt_reg_nuevo_teléfono.setForeground(new java.awt.Color(238, 112, 82));
        txt_reg_nuevo_teléfono.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_reg_nuevo_teléfono.setOpaque(false);
        jp_registro_nuevo.add(txt_reg_nuevo_teléfono, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 230, 140, -1));

        txt_reg_nuevo_usuario.setBackground(new java.awt.Color(204, 204, 204));
        txt_reg_nuevo_usuario.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        txt_reg_nuevo_usuario.setForeground(new java.awt.Color(238, 112, 82));
        txt_reg_nuevo_usuario.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_reg_nuevo_usuario.setOpaque(false);
        jp_registro_nuevo.add(txt_reg_nuevo_usuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 330, 160, -1));

        txt_reg_nuevo_contraseña.setBackground(new java.awt.Color(204, 204, 204));
        txt_reg_nuevo_contraseña.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        txt_reg_nuevo_contraseña.setForeground(new java.awt.Color(238, 112, 82));
        txt_reg_nuevo_contraseña.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_reg_nuevo_contraseña.setOpaque(false);
        jp_registro_nuevo.add(txt_reg_nuevo_contraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 330, 150, -1));

        lbl_fondo_reg_nuevo.setBackground(new java.awt.Color(0, 0, 0));
        lbl_fondo_reg_nuevo.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_fondo_reg_nuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/LOGO_TORNEO-.jpg"))); // NOI18N
        lbl_fondo_reg_nuevo.setMaximumSize(new java.awt.Dimension(815, 530));
        lbl_fondo_reg_nuevo.setMinimumSize(new java.awt.Dimension(815, 530));
        lbl_fondo_reg_nuevo.setPreferredSize(new java.awt.Dimension(815, 530));
        jp_registro_nuevo.add(lbl_fondo_reg_nuevo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 30, 815, 530));

        jp_principal.add(jp_registro_nuevo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 815, 560));

        jp_menu.setBackground(new java.awt.Color(0, 0, 0));
        jp_menu.setForeground(new java.awt.Color(255, 255, 255));
        jp_menu.setMaximumSize(new java.awt.Dimension(815, 560));
        jp_menu.setMinimumSize(new java.awt.Dimension(815, 650));
        jp_menu.setName("jp_menu"); // NOI18N
        jp_menu.setPreferredSize(new java.awt.Dimension(815, 530));
        jp_menu.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_img_Cronograma.setBackground(new java.awt.Color(46, 154, 48));
        lbl_img_Cronograma.setForeground(new java.awt.Color(46, 154, 48));
        lbl_img_Cronograma.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_img_Cronograma.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Cronogrma_96px.png"))); // NOI18N
        lbl_img_Cronograma.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        lbl_img_Cronograma.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl_img_CronogramaMouseClicked(evt);
            }
        });
        jp_menu.add(lbl_img_Cronograma, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 230, 80, 80));

        lbl_img_Horarios.setForeground(new java.awt.Color(240, 240, 240));
        lbl_img_Horarios.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_img_Horarios.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Horarios_96px.png"))); // NOI18N
        lbl_img_Horarios.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        lbl_img_Horarios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl_img_HorariosMouseClicked(evt);
            }
        });
        jp_menu.add(lbl_img_Horarios, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 380, 80, 80));

        lbl_img_configuracion.setForeground(new java.awt.Color(240, 240, 240));
        lbl_img_configuracion.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_img_configuracion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Configuracion_96px.png"))); // NOI18N
        lbl_img_configuracion.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        lbl_img_configuracion.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl_img_configuracionMouseClicked(evt);
            }
        });
        jp_menu.add(lbl_img_configuracion, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 80, 80, 90));

        lbl_tit_Cronograma.setBackground(new java.awt.Color(238, 112, 82));
        lbl_tit_Cronograma.setFont(new java.awt.Font("Comic Sans MS", 1, 12)); // NOI18N
        lbl_tit_Cronograma.setForeground(new java.awt.Color(238, 112, 82));
        lbl_tit_Cronograma.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_tit_Cronograma.setText("CRONOGRAMA");
        jp_menu.add(lbl_tit_Cronograma, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 210, 110, 20));

        lbl_tit_Horarios.setBackground(new java.awt.Color(238, 112, 82));
        lbl_tit_Horarios.setFont(new java.awt.Font("Comic Sans MS", 1, 12)); // NOI18N
        lbl_tit_Horarios.setForeground(new java.awt.Color(238, 112, 82));
        lbl_tit_Horarios.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_tit_Horarios.setText("HORARIOS");
        jp_menu.add(lbl_tit_Horarios, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 350, 80, 20));

        lbl_tit_configuracion.setBackground(new java.awt.Color(238, 112, 82));
        lbl_tit_configuracion.setFont(new java.awt.Font("Comic Sans MS", 1, 12)); // NOI18N
        lbl_tit_configuracion.setForeground(new java.awt.Color(238, 112, 82));
        lbl_tit_configuracion.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_tit_configuracion.setText("CONFIGURACIÓN");
        jp_menu.add(lbl_tit_configuracion, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 50, 130, 20));

        lbl_calculadora.setBackground(new java.awt.Color(222, 222, 222));
        lbl_calculadora.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_calculadora.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Calculator_32px.png"))); // NOI18N
        lbl_calculadora.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jp_menu.add(lbl_calculadora, new org.netbeans.lib.awtextra.AbsoluteConstraints(-40, 0, 45, 40));

        lbl_internet.setBackground(new java.awt.Color(222, 222, 222));
        lbl_internet.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_internet.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Globe_32px.png"))); // NOI18N
        lbl_internet.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jp_menu.add(lbl_internet, new org.netbeans.lib.awtextra.AbsoluteConstraints(-40, 35, 45, 40));

        lbl_musica.setBackground(new java.awt.Color(222, 222, 222));
        lbl_musica.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_musica.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Musical_Notes_32px.png"))); // NOI18N
        lbl_musica.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jp_menu.add(lbl_musica, new org.netbeans.lib.awtextra.AbsoluteConstraints(-40, 70, 45, 40));

        lbl_img_fondo.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lbl_img_fondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/LOGO_TORNEO-.jpg"))); // NOI18N
        lbl_img_fondo.setFocusCycleRoot(true);
        lbl_img_fondo.setMaximumSize(new java.awt.Dimension(815, 530));
        lbl_img_fondo.setMinimumSize(new java.awt.Dimension(815, 530));
        lbl_img_fondo.setPreferredSize(new java.awt.Dimension(815, 530));
        jp_menu.add(lbl_img_fondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 30, 815, 530));

        jp_principal.add(jp_menu, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 815, 560));

        jp_configuracion.setBackground(new java.awt.Color(0, 0, 0));
        jp_configuracion.setForeground(new java.awt.Color(255, 255, 255));
        jp_configuracion.setAlignmentX(0.0F);
        jp_configuracion.setAlignmentY(0.0F);
        jp_configuracion.setMaximumSize(new java.awt.Dimension(815, 560));
        jp_configuracion.setMinimumSize(new java.awt.Dimension(815, 650));
        jp_configuracion.setName("jp_configuracion"); // NOI18N
        jp_configuracion.setPreferredSize(new java.awt.Dimension(815, 530));
        jp_configuracion.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_Config_interno.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Configuracion_96px.png"))); // NOI18N
        lbl_Config_interno.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jp_configuracion.add(lbl_Config_interno, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 100, 100));

        lbl_Volver_Config.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_Volver_Config.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Atras_64px.png"))); // NOI18N
        lbl_Volver_Config.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        lbl_Volver_Config.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl_Volver_ConfigMouseClicked(evt);
            }
        });
        jp_configuracion.add(lbl_Volver_Config, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 0, 60, 60));

        txt_Nombre_equipos.setBackground(new java.awt.Color(204, 204, 204));
        txt_Nombre_equipos.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        txt_Nombre_equipos.setForeground(new java.awt.Color(238, 112, 82));
        txt_Nombre_equipos.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_Nombre_equipos.setOpaque(false);
        jp_configuracion.add(txt_Nombre_equipos, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 40, 240, 30));

        nombre_equipo.setBackground(new java.awt.Color(238, 112, 82));
        nombre_equipo.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        nombre_equipo.setForeground(new java.awt.Color(238, 112, 82));
        nombre_equipo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        nombre_equipo.setText("Nombre Equipo:");
        jp_configuracion.add(nombre_equipo, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 40, -1, -1));

        btn_agregar_equipo.setBackground(new java.awt.Color(204, 204, 204));
        btn_agregar_equipo.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        btn_agregar_equipo.setForeground(new java.awt.Color(238, 112, 82));
        btn_agregar_equipo.setText("AGREGAR EQUIPO");
        btn_agregar_equipo.setMargin(new java.awt.Insets(5, 14, 5, 14));
        btn_agregar_equipo.setOpaque(false);
        btn_agregar_equipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_agregar_equipoActionPerformed(evt);
            }
        });
        jp_configuracion.add(btn_agregar_equipo, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 170, 210, -1));

        btn_cronograma.setBackground(new java.awt.Color(204, 204, 204));
        btn_cronograma.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        btn_cronograma.setForeground(new java.awt.Color(238, 112, 82));
        btn_cronograma.setText("CRONOGRAMA");
        btn_cronograma.setMargin(new java.awt.Insets(5, 14, 5, 14));
        btn_cronograma.setOpaque(false);
        btn_cronograma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_cronogramaActionPerformed(evt);
            }
        });
        jp_configuracion.add(btn_cronograma, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 230, 210, -1));

        btn_horarios_desde_cronograma.setBackground(new java.awt.Color(204, 204, 204));
        btn_horarios_desde_cronograma.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        btn_horarios_desde_cronograma.setForeground(new java.awt.Color(238, 112, 82));
        btn_horarios_desde_cronograma.setText("HORARIOS");
        btn_horarios_desde_cronograma.setMargin(new java.awt.Insets(5, 14, 5, 14));
        btn_horarios_desde_cronograma.setOpaque(false);
        btn_horarios_desde_cronograma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_horarios_desde_cronogramaActionPerformed(evt);
            }
        });
        jp_configuracion.add(btn_horarios_desde_cronograma, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 290, 210, -1));

        btn_vaciar_tabla.setBackground(new java.awt.Color(204, 204, 204));
        btn_vaciar_tabla.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        btn_vaciar_tabla.setForeground(new java.awt.Color(238, 112, 82));
        btn_vaciar_tabla.setText("VACIAR TABLA");
        btn_vaciar_tabla.setMargin(new java.awt.Insets(5, 14, 5, 14));
        btn_vaciar_tabla.setOpaque(false);
        btn_vaciar_tabla.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_vaciar_tablaActionPerformed(evt);
            }
        });
        jp_configuracion.add(btn_vaciar_tabla, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 340, 210, -1));

        btn_eliminar_campo.setBackground(new java.awt.Color(204, 204, 204));
        btn_eliminar_campo.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        btn_eliminar_campo.setForeground(new java.awt.Color(238, 112, 82));
        btn_eliminar_campo.setText("ELIMINAR CAMPO");
        btn_eliminar_campo.setMargin(new java.awt.Insets(5, 14, 5, 14));
        btn_eliminar_campo.setOpaque(false);
        btn_eliminar_campo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_eliminar_campoActionPerformed(evt);
            }
        });
        jp_configuracion.add(btn_eliminar_campo, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 390, 210, -1));

        jScrollPane2.setBackground(new java.awt.Color(102, 102, 102));
        jScrollPane2.setForeground(new java.awt.Color(102, 102, 102));
        jScrollPane2.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        jScrollPane2.setOpaque(false);

        jt_lista.setBackground(new java.awt.Color(204, 204, 204));
        jt_lista.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(238, 112, 8), 1, true));
        jt_lista.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        jt_lista.setForeground(new java.awt.Color(238, 112, 8));
        jt_lista.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jt_lista.setOpaque(false);
        jScrollPane2.setViewportView(jt_lista);

        jp_configuracion.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 100, 280, 410));

        lbl_fondo_Config_interno.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_fondo_Config_interno.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/LOGO_TORNEO-.jpg"))); // NOI18N
        lbl_fondo_Config_interno.setMaximumSize(new java.awt.Dimension(815, 542));
        lbl_fondo_Config_interno.setMinimumSize(new java.awt.Dimension(815, 542));
        lbl_fondo_Config_interno.setPreferredSize(new java.awt.Dimension(815, 530));
        jp_configuracion.add(lbl_fondo_Config_interno, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 30, 815, 530));

        jp_principal.add(jp_configuracion, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 815, 560));

        jp_cronograma.setBackground(new java.awt.Color(0, 0, 0));
        jp_cronograma.setForeground(new java.awt.Color(255, 255, 255));
        jp_cronograma.setMaximumSize(new java.awt.Dimension(815, 560));
        jp_cronograma.setMinimumSize(new java.awt.Dimension(815, 650));
        jp_cronograma.setName(""); // NOI18N
        jp_cronograma.setPreferredSize(new java.awt.Dimension(815, 530));
        jp_cronograma.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_Crono_inter.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_Crono_inter.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Cronogrma_96px.png"))); // NOI18N
        lbl_Crono_inter.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        lbl_Crono_inter.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl_Crono_interMouseClicked(evt);
            }
        });
        jp_cronograma.add(lbl_Crono_inter, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 80, 80));

        lbl_Volver_Cronograma.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_Volver_Cronograma.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Atras_64px.png"))); // NOI18N
        lbl_Volver_Cronograma.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        lbl_Volver_Cronograma.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl_Volver_CronogramaMouseClicked(evt);
            }
        });
        jp_cronograma.add(lbl_Volver_Cronograma, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 0, 60, 60));

        lbl_tit_cronograma.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        lbl_tit_cronograma.setForeground(new java.awt.Color(238, 112, 82));
        lbl_tit_cronograma.setText("ORGANIZAR LOS EQUIPOS EN SUS GRUPOS");
        jp_cronograma.add(lbl_tit_cronograma, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 50, -1, -1));

        btn_horarios.setBackground(new java.awt.Color(204, 204, 204));
        btn_horarios.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        btn_horarios.setForeground(new java.awt.Color(238, 112, 82));
        btn_horarios.setText("HORARIOS");
        btn_horarios.setToolTipText("Ir a horarios");
        btn_horarios.setOpaque(false);
        btn_horarios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_horariosActionPerformed(evt);
            }
        });
        jp_cronograma.add(btn_horarios, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 420, -1, -1));

        btn_regersa_CONFIGURACION.setBackground(new java.awt.Color(204, 204, 204));
        btn_regersa_CONFIGURACION.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        btn_regersa_CONFIGURACION.setForeground(new java.awt.Color(238, 112, 82));
        btn_regersa_CONFIGURACION.setText("CONFIGURACIÓN");
        btn_regersa_CONFIGURACION.setToolTipText("Ir a Configuración");
        btn_regersa_CONFIGURACION.setOpaque(false);
        btn_regersa_CONFIGURACION.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_regersa_CONFIGURACIONActionPerformed(evt);
            }
        });
        jp_cronograma.add(btn_regersa_CONFIGURACION, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 420, 200, -1));

        lbl_grupoA.setBackground(new java.awt.Color(238, 112, 82));
        lbl_grupoA.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_grupoA.setForeground(new java.awt.Color(238, 112, 82));
        lbl_grupoA.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_grupoA.setText("GRUPO A");
        jp_cronograma.add(lbl_grupoA, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 110, 190, -1));

        lbl_equipo_1.setBackground(new java.awt.Color(238, 112, 82));
        lbl_equipo_1.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_equipo_1.setForeground(new java.awt.Color(238, 112, 82));
        lbl_equipo_1.setToolTipText("Seleccione el equipo que quiere registra desde la lista a la derecha");
        lbl_equipo_1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(238, 112, 82), 1, true));
        jp_cronograma.add(lbl_equipo_1, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 150, 190, 30));

        btn_equipo1.setBackground(new java.awt.Color(0, 0, 0));
        btn_equipo1.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        btn_equipo1.setForeground(new java.awt.Color(238, 112, 82));
        btn_equipo1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Sign_Out_32px_1.png"))); // NOI18N
        btn_equipo1.setToolTipText("Haga clic para agregar el equipo que desea");
        btn_equipo1.setOpaque(false);
        btn_equipo1.setPressedIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Sign_Out_32px.png"))); // NOI18N
        btn_equipo1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_equipo1ActionPerformed(evt);
            }
        });
        jp_cronograma.add(btn_equipo1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 150, 40, 30));

        lbl_equipo_2.setBackground(new java.awt.Color(238, 112, 82));
        lbl_equipo_2.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_equipo_2.setForeground(new java.awt.Color(238, 112, 82));
        lbl_equipo_2.setToolTipText("Seleccione el equipo que quiere registra desde la lista a la derecha");
        lbl_equipo_2.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(238, 112, 82), 1, true));
        jp_cronograma.add(lbl_equipo_2, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 200, 190, 30));

        btn_equipo2.setBackground(new java.awt.Color(0, 0, 0));
        btn_equipo2.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        btn_equipo2.setForeground(new java.awt.Color(238, 112, 82));
        btn_equipo2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Sign_Out_32px_1.png"))); // NOI18N
        btn_equipo2.setToolTipText("Haga clic para agregar el equipo que desea");
        btn_equipo2.setOpaque(false);
        btn_equipo2.setPressedIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Sign_Out_32px.png"))); // NOI18N
        btn_equipo2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_equipo2ActionPerformed(evt);
            }
        });
        jp_cronograma.add(btn_equipo2, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 200, 40, 30));

        lbl_equipo_3.setBackground(new java.awt.Color(238, 112, 82));
        lbl_equipo_3.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_equipo_3.setForeground(new java.awt.Color(238, 112, 82));
        lbl_equipo_3.setToolTipText("Seleccione el equipo que quiere registra desde la lista a la derecha");
        lbl_equipo_3.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(238, 112, 82), 1, true));
        jp_cronograma.add(lbl_equipo_3, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 250, 190, 30));

        btn_equipo3.setBackground(new java.awt.Color(0, 0, 0));
        btn_equipo3.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        btn_equipo3.setForeground(new java.awt.Color(238, 112, 82));
        btn_equipo3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Sign_Out_32px_1.png"))); // NOI18N
        btn_equipo3.setToolTipText("Haga clic para agregar el equipo que desea");
        btn_equipo3.setOpaque(false);
        btn_equipo3.setPressedIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Sign_Out_32px.png"))); // NOI18N
        btn_equipo3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_equipo3ActionPerformed(evt);
            }
        });
        jp_cronograma.add(btn_equipo3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 250, 40, 30));

        lbl_equipo_4.setBackground(new java.awt.Color(238, 112, 82));
        lbl_equipo_4.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_equipo_4.setForeground(new java.awt.Color(238, 112, 82));
        lbl_equipo_4.setToolTipText("Seleccione el equipo que quiere registra desde la lista a la derecha");
        lbl_equipo_4.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(238, 112, 82), 1, true));
        jp_cronograma.add(lbl_equipo_4, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 300, 190, 30));

        btn_equipo4.setBackground(new java.awt.Color(0, 0, 0));
        btn_equipo4.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        btn_equipo4.setForeground(new java.awt.Color(238, 112, 82));
        btn_equipo4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Sign_Out_32px_1.png"))); // NOI18N
        btn_equipo4.setToolTipText("Haga clic para agregar el equipo que desea");
        btn_equipo4.setOpaque(false);
        btn_equipo4.setPressedIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Sign_Out_32px.png"))); // NOI18N
        btn_equipo4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_equipo4ActionPerformed(evt);
            }
        });
        jp_cronograma.add(btn_equipo4, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 300, 40, 30));

        lbl_grupoB.setBackground(new java.awt.Color(238, 112, 82));
        lbl_grupoB.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_grupoB.setForeground(new java.awt.Color(238, 112, 82));
        lbl_grupoB.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_grupoB.setText("GRUPO B");
        jp_cronograma.add(lbl_grupoB, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 110, 190, -1));

        lbl_equipo_5.setBackground(new java.awt.Color(238, 112, 82));
        lbl_equipo_5.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_equipo_5.setForeground(new java.awt.Color(238, 112, 82));
        lbl_equipo_5.setToolTipText("Seleccione el equipo que quiere registra desde la lista a la derecha");
        lbl_equipo_5.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(238, 112, 82), 1, true));
        jp_cronograma.add(lbl_equipo_5, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 150, 190, 30));

        btn_equipo5.setBackground(new java.awt.Color(0, 0, 0));
        btn_equipo5.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        btn_equipo5.setForeground(new java.awt.Color(238, 112, 82));
        btn_equipo5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Sign_Out_32px_1.png"))); // NOI18N
        btn_equipo5.setToolTipText("Haga clic para agregar el equipo que desea");
        btn_equipo5.setOpaque(false);
        btn_equipo5.setPressedIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Sign_Out_32px.png"))); // NOI18N
        btn_equipo5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_equipo5ActionPerformed(evt);
            }
        });
        jp_cronograma.add(btn_equipo5, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 150, 40, 30));

        lbl_equipo_6.setBackground(new java.awt.Color(238, 112, 82));
        lbl_equipo_6.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_equipo_6.setForeground(new java.awt.Color(238, 112, 82));
        lbl_equipo_6.setToolTipText("Seleccione el equipo que quiere registra desde la lista a la derecha");
        lbl_equipo_6.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(238, 112, 82), 1, true));
        jp_cronograma.add(lbl_equipo_6, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 200, 190, 30));

        btn_equipo6.setBackground(new java.awt.Color(0, 0, 0));
        btn_equipo6.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        btn_equipo6.setForeground(new java.awt.Color(238, 112, 82));
        btn_equipo6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Sign_Out_32px_1.png"))); // NOI18N
        btn_equipo6.setToolTipText("Haga clic para agregar el equipo que desea");
        btn_equipo6.setOpaque(false);
        btn_equipo6.setPressedIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Sign_Out_32px.png"))); // NOI18N
        btn_equipo6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_equipo6ActionPerformed(evt);
            }
        });
        jp_cronograma.add(btn_equipo6, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 200, 40, 30));

        lbl_equipo_7.setBackground(new java.awt.Color(238, 112, 82));
        lbl_equipo_7.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_equipo_7.setForeground(new java.awt.Color(238, 112, 82));
        lbl_equipo_7.setToolTipText("Seleccione el equipo que quiere registra desde la lista a la derecha");
        lbl_equipo_7.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(238, 112, 82), 1, true));
        jp_cronograma.add(lbl_equipo_7, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 250, 190, 30));

        btn_equipo7.setBackground(new java.awt.Color(0, 0, 0));
        btn_equipo7.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        btn_equipo7.setForeground(new java.awt.Color(238, 112, 82));
        btn_equipo7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Sign_Out_32px_1.png"))); // NOI18N
        btn_equipo7.setToolTipText("Haga clic para agregar el equipo que desea");
        btn_equipo7.setOpaque(false);
        btn_equipo7.setPressedIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Sign_Out_32px.png"))); // NOI18N
        btn_equipo7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_equipo7ActionPerformed(evt);
            }
        });
        jp_cronograma.add(btn_equipo7, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 250, 40, 30));

        lbl_equipo_8.setBackground(new java.awt.Color(238, 112, 82));
        lbl_equipo_8.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_equipo_8.setForeground(new java.awt.Color(238, 112, 82));
        lbl_equipo_8.setToolTipText("Seleccione el equipo que quiere registra desde la lista a la derecha");
        lbl_equipo_8.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(238, 112, 82), 1, true));
        jp_cronograma.add(lbl_equipo_8, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 300, 190, 30));

        btn_equipo8.setBackground(new java.awt.Color(0, 0, 0));
        btn_equipo8.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        btn_equipo8.setForeground(new java.awt.Color(238, 112, 82));
        btn_equipo8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Sign_Out_32px_1.png"))); // NOI18N
        btn_equipo8.setToolTipText("Haga clic para agregar el equipo que desea");
        btn_equipo8.setOpaque(false);
        btn_equipo8.setPressedIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Sign_Out_32px.png"))); // NOI18N
        btn_equipo8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_equipo8ActionPerformed(evt);
            }
        });
        jp_cronograma.add(btn_equipo8, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 300, 40, 30));

        btn_fixtury.setBackground(new java.awt.Color(204, 204, 204));
        btn_fixtury.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        btn_fixtury.setForeground(new java.awt.Color(238, 112, 82));
        btn_fixtury.setText("FIXTURE");
        btn_fixtury.setToolTipText("Ir a FIXTURE");
        btn_fixtury.setOpaque(false);
        btn_fixtury.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_fixturyActionPerformed(evt);
            }
        });
        jp_cronograma.add(btn_fixtury, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 420, -1, 40));

        jScrollPane1.setBackground(new java.awt.Color(0, 0, 0));
        jScrollPane1.setBorder(null);

        jt_cronograma.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        jt_cronograma.setForeground(new java.awt.Color(238, 112, 82));
        jt_cronograma.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(jt_cronograma);

        jp_cronograma.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 150, 170, 370));

        lbl_fondo_Crono_interno.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_fondo_Crono_interno.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/LOGO_TORNEO-.jpg"))); // NOI18N
        lbl_fondo_Crono_interno.setMaximumSize(new java.awt.Dimension(815, 542));
        lbl_fondo_Crono_interno.setMinimumSize(new java.awt.Dimension(815, 542));
        lbl_fondo_Crono_interno.setPreferredSize(new java.awt.Dimension(815, 530));
        jp_cronograma.add(lbl_fondo_Crono_interno, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 30, 815, 530));

        jp_principal.add(jp_cronograma, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 815, 560));

        jpp_fixturys.setBackground(new java.awt.Color(0, 0, 0));
        jpp_fixturys.setForeground(new java.awt.Color(238, 112, 82));
        jpp_fixturys.setTabPlacement(javax.swing.JTabbedPane.BOTTOM);
        jpp_fixturys.setFont(new java.awt.Font("Comic Sans MS", 1, 16)); // NOI18N
        jpp_fixturys.setMaximumSize(new java.awt.Dimension(815, 560));
        jpp_fixturys.setMinimumSize(new java.awt.Dimension(815, 650));
        jpp_fixturys.setPreferredSize(new java.awt.Dimension(815, 530));
        jpp_fixturys.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                jpp_fixturysFocusGained(evt);
            }
        });

        jp_fixtury1.setBackground(new java.awt.Color(0, 0, 0));
        jp_fixtury1.setMaximumSize(new java.awt.Dimension(815, 530));
        jp_fixtury1.setMinimumSize(new java.awt.Dimension(815, 530));
        jp_fixtury1.setPreferredSize(new java.awt.Dimension(815, 530));
        jp_fixtury1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_llaveA.setBackground(new java.awt.Color(238, 112, 82));
        lbl_llaveA.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_llaveA.setForeground(new java.awt.Color(238, 112, 82));
        lbl_llaveA.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_llaveA.setText("LLAVE A");
        jp_fixtury1.add(lbl_llaveA, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 20, 130, -1));

        lbl_equipo1_fix.setBackground(new java.awt.Color(238, 112, 82));
        lbl_equipo1_fix.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_equipo1_fix.setForeground(new java.awt.Color(238, 112, 82));
        lbl_equipo1_fix.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jp_fixtury1.add(lbl_equipo1_fix, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 50, 130, 40));

        txt_horaA.setBackground(new java.awt.Color(0, 0, 0));
        txt_horaA.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        txt_horaA.setForeground(new java.awt.Color(238, 112, 82));
        txt_horaA.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_horaA.setText("hora llave A");
        txt_horaA.setToolTipText("Ingrese la hora de la llave A");
        txt_horaA.setSelectionColor(new java.awt.Color(238, 112, 82));
        jp_fixtury1.add(txt_horaA, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 110, 130, 30));

        lbl_equipo2_fix.setBackground(new java.awt.Color(238, 112, 82));
        lbl_equipo2_fix.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_equipo2_fix.setForeground(new java.awt.Color(238, 112, 82));
        lbl_equipo2_fix.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jp_fixtury1.add(lbl_equipo2_fix, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 160, 130, 40));

        lbl_llaveB.setBackground(new java.awt.Color(238, 112, 82));
        lbl_llaveB.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_llaveB.setForeground(new java.awt.Color(238, 112, 82));
        lbl_llaveB.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_llaveB.setText("LLAVE B");
        jp_fixtury1.add(lbl_llaveB, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 330, 130, -1));

        lbl_equipo3_fix.setBackground(new java.awt.Color(238, 112, 82));
        lbl_equipo3_fix.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_equipo3_fix.setForeground(new java.awt.Color(238, 112, 82));
        lbl_equipo3_fix.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jp_fixtury1.add(lbl_equipo3_fix, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 360, 120, 40));

        txt_horaB.setBackground(new java.awt.Color(0, 0, 0));
        txt_horaB.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        txt_horaB.setForeground(new java.awt.Color(238, 112, 82));
        txt_horaB.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_horaB.setText("Hora llave B");
        txt_horaB.setToolTipText("Ingrese el horario de la llave B");
        txt_horaB.setOpaque(false);
        txt_horaB.setSelectionColor(new java.awt.Color(238, 112, 82));
        jp_fixtury1.add(txt_horaB, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 420, 130, 30));

        lbl_equipo4_fix.setBackground(new java.awt.Color(238, 112, 82));
        lbl_equipo4_fix.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_equipo4_fix.setForeground(new java.awt.Color(238, 112, 82));
        lbl_equipo4_fix.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jp_fixtury1.add(lbl_equipo4_fix, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 460, 130, 40));

        lbl_llaveC.setBackground(new java.awt.Color(238, 112, 82));
        lbl_llaveC.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_llaveC.setForeground(new java.awt.Color(238, 112, 82));
        lbl_llaveC.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_llaveC.setText("LLAVE C");
        jp_fixtury1.add(lbl_llaveC, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 30, 130, -1));

        lbl_equipo5_fix.setBackground(new java.awt.Color(238, 112, 82));
        lbl_equipo5_fix.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_equipo5_fix.setForeground(new java.awt.Color(238, 112, 82));
        lbl_equipo5_fix.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jp_fixtury1.add(lbl_equipo5_fix, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 60, 130, 30));

        txt_horaC.setBackground(new java.awt.Color(0, 0, 0));
        txt_horaC.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        txt_horaC.setForeground(new java.awt.Color(238, 112, 82));
        txt_horaC.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_horaC.setText("Hora llave C");
        txt_horaC.setToolTipText("Ingrese el horario de la llave C");
        txt_horaC.setSelectionColor(new java.awt.Color(238, 112, 82));
        jp_fixtury1.add(txt_horaC, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 110, 130, 30));

        lbl_equipo6_fix.setBackground(new java.awt.Color(238, 112, 82));
        lbl_equipo6_fix.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_equipo6_fix.setForeground(new java.awt.Color(238, 112, 82));
        lbl_equipo6_fix.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jp_fixtury1.add(lbl_equipo6_fix, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 160, 130, 40));

        lbl_llaveD.setBackground(new java.awt.Color(238, 112, 82));
        lbl_llaveD.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_llaveD.setForeground(new java.awt.Color(238, 112, 82));
        lbl_llaveD.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_llaveD.setText("LLAVE D");
        jp_fixtury1.add(lbl_llaveD, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 330, 130, -1));

        lbl_equipo7_fix.setBackground(new java.awt.Color(238, 112, 82));
        lbl_equipo7_fix.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_equipo7_fix.setForeground(new java.awt.Color(238, 112, 82));
        lbl_equipo7_fix.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jp_fixtury1.add(lbl_equipo7_fix, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 360, 130, 40));

        txt_horaD.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        txt_horaD.setForeground(new java.awt.Color(238, 112, 82));
        txt_horaD.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_horaD.setText("Hora llave D");
        txt_horaD.setToolTipText("Ingrese el horario de la llave D");
        txt_horaD.setOpaque(false);
        txt_horaD.setSelectionColor(new java.awt.Color(238, 112, 82));
        jp_fixtury1.add(txt_horaD, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 420, 140, -1));

        lbl_equipo8_fix.setBackground(new java.awt.Color(238, 112, 82));
        lbl_equipo8_fix.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_equipo8_fix.setForeground(new java.awt.Color(238, 112, 82));
        lbl_equipo8_fix.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jp_fixtury1.add(lbl_equipo8_fix, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 460, 130, 40));

        btn_generar_reporte.setBackground(new java.awt.Color(0, 0, 0));
        btn_generar_reporte.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        btn_generar_reporte.setForeground(new java.awt.Color(238, 112, 82));
        btn_generar_reporte.setText("GENERAR HORARIOS");
        btn_generar_reporte.setToolTipText("Imprime el horario de los encuentros de la fase de eliminación");
        btn_generar_reporte.setName(""); // NOI18N
        btn_generar_reporte.setOpaque(false);
        btn_generar_reporte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_generar_reporteActionPerformed(evt);
            }
        });
        jp_fixtury1.add(btn_generar_reporte, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 460, -1, -1));

        txt_GanadorA.setBackground(new java.awt.Color(0, 0, 0));
        txt_GanadorA.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        txt_GanadorA.setForeground(new java.awt.Color(238, 112, 82));
        txt_GanadorA.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_GanadorA.setText("Ganador llave A");
        txt_GanadorA.setToolTipText("Ganador llave A");
        txt_GanadorA.setOpaque(false);
        txt_GanadorA.setSelectedTextColor(new java.awt.Color(238, 112, 82));
        txt_GanadorA.setSelectionColor(new java.awt.Color(255, 255, 255));
        jp_fixtury1.add(txt_GanadorA, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 210, 120, 40));

        txt_GanadorB.setBackground(new java.awt.Color(0, 0, 0));
        txt_GanadorB.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        txt_GanadorB.setForeground(new java.awt.Color(238, 112, 82));
        txt_GanadorB.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_GanadorB.setText("Ganador llave B");
        txt_GanadorB.setToolTipText("Ganador llave B");
        txt_GanadorB.setOpaque(false);
        txt_GanadorB.setSelectedTextColor(new java.awt.Color(238, 112, 82));
        txt_GanadorB.setSelectionColor(new java.awt.Color(255, 255, 255));
        jp_fixtury1.add(txt_GanadorB, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 320, 120, 40));

        txt_GanadorC.setBackground(new java.awt.Color(0, 0, 0));
        txt_GanadorC.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        txt_GanadorC.setForeground(new java.awt.Color(238, 112, 82));
        txt_GanadorC.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_GanadorC.setText("Ganador llave C");
        txt_GanadorC.setToolTipText("Ganador llave C");
        txt_GanadorC.setOpaque(false);
        txt_GanadorC.setSelectedTextColor(new java.awt.Color(238, 112, 82));
        txt_GanadorC.setSelectionColor(new java.awt.Color(255, 255, 255));
        jp_fixtury1.add(txt_GanadorC, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 210, 124, 40));

        txt_GanadorD.setBackground(new java.awt.Color(0, 0, 0));
        txt_GanadorD.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        txt_GanadorD.setForeground(new java.awt.Color(238, 112, 82));
        txt_GanadorD.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_GanadorD.setText("Ganador llave D");
        txt_GanadorD.setToolTipText("Ganador llave D");
        txt_GanadorD.setOpaque(false);
        txt_GanadorD.setSelectedTextColor(new java.awt.Color(238, 112, 82));
        txt_GanadorD.setSelectionColor(new java.awt.Color(255, 255, 255));
        jp_fixtury1.add(txt_GanadorD, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 315, 120, 30));

        lbl_fondo_fixtury.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_fondo_fixtury.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondo_fixtury.jpg"))); // NOI18N
        lbl_fondo_fixtury.setMaximumSize(new java.awt.Dimension(815, 530));
        lbl_fondo_fixtury.setMinimumSize(new java.awt.Dimension(815, 530));
        lbl_fondo_fixtury.setPreferredSize(new java.awt.Dimension(815, 529));
        jp_fixtury1.add(lbl_fondo_fixtury, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 815, 530));

        jpp_fixturys.addTab("RONDA ELIMINACIÓN", jp_fixtury1);

        jp_fixtury2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_tit_CruzadoA.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        lbl_tit_CruzadoA.setForeground(new java.awt.Color(238, 112, 82));
        lbl_tit_CruzadoA.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_tit_CruzadoA.setText("CRUZADO A");
        jp_fixtury2.add(lbl_tit_CruzadoA, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 150, -1));

        lbl_tit_CruzadoB.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        lbl_tit_CruzadoB.setForeground(new java.awt.Color(238, 112, 82));
        lbl_tit_CruzadoB.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_tit_CruzadoB.setText("CRUZADO B");
        jp_fixtury2.add(lbl_tit_CruzadoB, new org.netbeans.lib.awtextra.AbsoluteConstraints(597, 70, 140, -1));

        txt_Ganador_llaveA.setBackground(new java.awt.Color(0, 0, 0));
        txt_Ganador_llaveA.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        txt_Ganador_llaveA.setForeground(new java.awt.Color(238, 112, 82));
        txt_Ganador_llaveA.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_Ganador_llaveA.setText("Ganador llave A");
        txt_Ganador_llaveA.setToolTipText("Ingrese el nombre del equipo que gano la llave A");
        txt_Ganador_llaveA.setOpaque(false);
        jp_fixtury2.add(txt_Ganador_llaveA, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 135, 170, -1));

        txt_HoraCruzadoA.setBackground(new java.awt.Color(0, 0, 0));
        txt_HoraCruzadoA.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        txt_HoraCruzadoA.setForeground(new java.awt.Color(238, 122, 82));
        txt_HoraCruzadoA.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_HoraCruzadoA.setText("Hora Cruzado A");
        txt_HoraCruzadoA.setToolTipText("Ingrese la hora para el cruzado A");
        txt_HoraCruzadoA.setCaretColor(new java.awt.Color(238, 112, 82));
        txt_HoraCruzadoA.setOpaque(false);
        txt_HoraCruzadoA.setSelectedTextColor(new java.awt.Color(238, 112, 82));
        jp_fixtury2.add(txt_HoraCruzadoA, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 200, -1, -1));

        txt_Ganador_llaveB.setBackground(new java.awt.Color(0, 0, 0));
        txt_Ganador_llaveB.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        txt_Ganador_llaveB.setForeground(new java.awt.Color(238, 112, 82));
        txt_Ganador_llaveB.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_Ganador_llaveB.setText("Ganador llave B");
        txt_Ganador_llaveB.setToolTipText("Ingrese el nombre del equipo que gano la llave B");
        txt_Ganador_llaveB.setOpaque(false);
        jp_fixtury2.add(txt_Ganador_llaveB, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 379, 170, 30));

        txt_Ganador_llaveC.setBackground(new java.awt.Color(0, 0, 0));
        txt_Ganador_llaveC.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        txt_Ganador_llaveC.setForeground(new java.awt.Color(238, 112, 82));
        txt_Ganador_llaveC.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_Ganador_llaveC.setText("Ganador llave C");
        txt_Ganador_llaveC.setToolTipText("Ingrese el nombre del equipo que gano la llave C");
        txt_Ganador_llaveC.setOpaque(false);
        jp_fixtury2.add(txt_Ganador_llaveC, new org.netbeans.lib.awtextra.AbsoluteConstraints(611, 135, 180, 30));

        txt_HoraCruzadoB.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        txt_HoraCruzadoB.setForeground(new java.awt.Color(238, 112, 82));
        txt_HoraCruzadoB.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_HoraCruzadoB.setText("Hora Cruzado B");
        txt_HoraCruzadoB.setCaretColor(new java.awt.Color(238, 112, 82));
        txt_HoraCruzadoB.setOpaque(false);
        txt_HoraCruzadoB.setSelectedTextColor(new java.awt.Color(238, 112, 82));
        jp_fixtury2.add(txt_HoraCruzadoB, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 200, 120, -1));

        txt_Ganador_llaveD.setBackground(new java.awt.Color(0, 0, 0));
        txt_Ganador_llaveD.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        txt_Ganador_llaveD.setForeground(new java.awt.Color(238, 112, 82));
        txt_Ganador_llaveD.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_Ganador_llaveD.setText("Ganador llave D");
        txt_Ganador_llaveD.setToolTipText("Ingrese el nombre del equipo que gano la llave D");
        txt_Ganador_llaveD.setOpaque(false);
        jp_fixtury2.add(txt_Ganador_llaveD, new org.netbeans.lib.awtextra.AbsoluteConstraints(612, 385, 180, 30));

        txt_Ganador_CruzadoA.setBackground(new java.awt.Color(0, 0, 0));
        txt_Ganador_CruzadoA.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        txt_Ganador_CruzadoA.setForeground(new java.awt.Color(238, 112, 82));
        txt_Ganador_CruzadoA.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_Ganador_CruzadoA.setText("Ganador Cruzado A");
        txt_Ganador_CruzadoA.setOpaque(false);
        jp_fixtury2.add(txt_Ganador_CruzadoA, new org.netbeans.lib.awtextra.AbsoluteConstraints(125, 250, 170, -1));

        txt_Ganador_CruzadoB.setBackground(new java.awt.Color(0, 0, 0));
        txt_Ganador_CruzadoB.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        txt_Ganador_CruzadoB.setForeground(new java.awt.Color(238, 112, 82));
        txt_Ganador_CruzadoB.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_Ganador_CruzadoB.setText("Ganador Cruzado B");
        txt_Ganador_CruzadoB.setToolTipText("Ingrese la hora para el cruzado B");
        txt_Ganador_CruzadoB.setOpaque(false);
        jp_fixtury2.add(txt_Ganador_CruzadoB, new org.netbeans.lib.awtextra.AbsoluteConstraints(535, 250, 170, -1));

        lbl_tit_Campeon.setBackground(new java.awt.Color(0, 0, 0));
        lbl_tit_Campeon.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_tit_Campeon.setForeground(new java.awt.Color(238, 112, 82));
        lbl_tit_Campeon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_tit_Campeon.setText("!!! CAMPEON ¡¡¡");
        jp_fixtury2.add(lbl_tit_Campeon, new org.netbeans.lib.awtextra.AbsoluteConstraints(334, 165, 170, 20));

        btn_Generar_reporte_cruzados.setBackground(new java.awt.Color(0, 0, 0));
        btn_Generar_reporte_cruzados.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        btn_Generar_reporte_cruzados.setForeground(new java.awt.Color(238, 112, 82));
        btn_Generar_reporte_cruzados.setText("GENERAR HORARIOS");
        btn_Generar_reporte_cruzados.setToolTipText("Imprime el horario de los Cruzados");
        btn_Generar_reporte_cruzados.setOpaque(false);
        btn_Generar_reporte_cruzados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Generar_reporte_cruzadosActionPerformed(evt);
            }
        });
        jp_fixtury2.add(btn_Generar_reporte_cruzados, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 430, -1, -1));

        lbl_fonfo_fix_cruzados.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        lbl_fonfo_fix_cruzados.setForeground(new java.awt.Color(238, 112, 82));
        lbl_fonfo_fix_cruzados.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_fonfo_fix_cruzados.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fixtury_cruzados.jpg"))); // NOI18N
        lbl_fonfo_fix_cruzados.setMaximumSize(new java.awt.Dimension(815, 542));
        lbl_fonfo_fix_cruzados.setMinimumSize(new java.awt.Dimension(815, 542));
        lbl_fonfo_fix_cruzados.setPreferredSize(new java.awt.Dimension(815, 542));
        jp_fixtury2.add(lbl_fonfo_fix_cruzados, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 815, 530));

        jpp_fixturys.addTab("CRUZADOS", jp_fixtury2);

        jp_fixtury3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_Campeon.setBackground(new java.awt.Color(0, 0, 0));
        lbl_Campeon.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_Campeon.setForeground(new java.awt.Color(238, 112, 82));
        lbl_Campeon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_Campeon.setText("!!! CAMPEON ¡¡¡");
        jp_fixtury3.add(lbl_Campeon, new org.netbeans.lib.awtextra.AbsoluteConstraints(349, 160, 130, 30));

        btn_Generar_reporte_final.setBackground(new java.awt.Color(0, 0, 0));
        btn_Generar_reporte_final.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        btn_Generar_reporte_final.setForeground(new java.awt.Color(238, 112, 82));
        btn_Generar_reporte_final.setText("GENERAR HORARIOS");
        btn_Generar_reporte_final.setToolTipText("Imprime el horario de la final en la tabla");
        btn_Generar_reporte_final.setOpaque(false);
        btn_Generar_reporte_final.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_Generar_reporte_finalActionPerformed(evt);
            }
        });
        jp_fixtury3.add(btn_Generar_reporte_final, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 430, -1, -1));

        txt_GanadorCruzadoA.setBackground(new java.awt.Color(0, 0, 0));
        txt_GanadorCruzadoA.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        txt_GanadorCruzadoA.setForeground(new java.awt.Color(238, 112, 82));
        txt_GanadorCruzadoA.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_GanadorCruzadoA.setText("Ganador Cruzado A");
        txt_GanadorCruzadoA.setToolTipText("Ingrese el nombre del equipo que gano el cruzado A");
        txt_GanadorCruzadoA.setOpaque(false);
        jp_fixtury3.add(txt_GanadorCruzadoA, new org.netbeans.lib.awtextra.AbsoluteConstraints(195, 270, 140, 30));

        txt_Hora_final.setBackground(new java.awt.Color(0, 0, 0));
        txt_Hora_final.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        txt_Hora_final.setForeground(new java.awt.Color(238, 112, 82));
        txt_Hora_final.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_Hora_final.setText("Hora final");
        txt_Hora_final.setOpaque(false);
        jp_fixtury3.add(txt_Hora_final, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 320, -1, -1));

        txt_GanadorCruzadoB.setBackground(new java.awt.Color(0, 0, 0));
        txt_GanadorCruzadoB.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        txt_GanadorCruzadoB.setForeground(new java.awt.Color(238, 112, 82));
        txt_GanadorCruzadoB.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        txt_GanadorCruzadoB.setText("Ganador Cruzado B");
        txt_GanadorCruzadoB.setToolTipText("Ingrese el nombre del equipo que gano el cruzado B");
        txt_GanadorCruzadoB.setOpaque(false);
        jp_fixtury3.add(txt_GanadorCruzadoB, new org.netbeans.lib.awtextra.AbsoluteConstraints(505, 270, 150, 30));

        lbl_fondoFinalFIX.setBackground(new java.awt.Color(0, 0, 0));
        lbl_fondoFinalFIX.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        lbl_fondoFinalFIX.setForeground(new java.awt.Color(238, 112, 82));
        lbl_fondoFinalFIX.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_fondoFinalFIX.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fixtury_final.jpg"))); // NOI18N
        lbl_fondoFinalFIX.setMaximumSize(new java.awt.Dimension(815, 543));
        lbl_fondoFinalFIX.setMinimumSize(new java.awt.Dimension(815, 543));
        lbl_fondoFinalFIX.setPreferredSize(new java.awt.Dimension(815, 543));
        jp_fixtury3.add(lbl_fondoFinalFIX, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 815, 530));

        jpp_fixturys.addTab("FINAL", jp_fixtury3);

        jp_principal.add(jpp_fixturys, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 815, 560));
        jpp_fixturys.getAccessibleContext().setAccessibleName("FIXTURY 1");

        jp_horarios.setBackground(new java.awt.Color(0, 0, 0));
        jp_horarios.setForeground(new java.awt.Color(255, 255, 255));
        jp_horarios.setAlignmentX(0.0F);
        jp_horarios.setAlignmentY(0.0F);
        jp_horarios.setMaximumSize(new java.awt.Dimension(750, 560));
        jp_horarios.setMinimumSize(new java.awt.Dimension(750, 650));
        jp_horarios.setName("jp_horarios"); // NOI18N
        jp_horarios.setPreferredSize(new java.awt.Dimension(750, 530));
        jp_horarios.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbl_hor_interno.setBackground(new java.awt.Color(0, 0, 0));
        lbl_hor_interno.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Horarios_96px.png"))); // NOI18N
        lbl_hor_interno.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jp_horarios.add(lbl_hor_interno, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 90, 80));

        lbl_Volver_Horarios.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_Volver_Horarios.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/icons8_Atras_64px.png"))); // NOI18N
        lbl_Volver_Horarios.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        lbl_Volver_Horarios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbl_Volver_HorariosMouseClicked(evt);
            }
        });
        jp_horarios.add(lbl_Volver_Horarios, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 0, 40, 60));

        jt_horarios.setBackground(new java.awt.Color(204, 204, 204));
        jt_horarios.setFont(new java.awt.Font("Comic Sans MS", 1, 14)); // NOI18N
        jt_horarios.setForeground(new java.awt.Color(238, 112, 82));
        jt_horarios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane3.setViewportView(jt_horarios);

        jp_horarios.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 140, 660, 270));

        LBL_TIT_HORARIOS.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        LBL_TIT_HORARIOS.setForeground(new java.awt.Color(238, 112, 82));
        LBL_TIT_HORARIOS.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LBL_TIT_HORARIOS.setText("HORARIO DE ENCUENTROS");
        jp_horarios.add(LBL_TIT_HORARIOS, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 50, 280, -1));

        btn_imprimir_horarios.setBackground(new java.awt.Color(204, 204, 204));
        btn_imprimir_horarios.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        btn_imprimir_horarios.setForeground(new java.awt.Color(238, 112, 82));
        btn_imprimir_horarios.setText("IMPRIMIR");
        btn_imprimir_horarios.setMargin(new java.awt.Insets(5, 14, 5, 14));
        btn_imprimir_horarios.setOpaque(false);
        btn_imprimir_horarios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_imprimir_horariosActionPerformed(evt);
            }
        });
        jp_horarios.add(btn_imprimir_horarios, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 450, -1, -1));

        btn_regresa_cronograma.setBackground(new java.awt.Color(204, 204, 204));
        btn_regresa_cronograma.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        btn_regresa_cronograma.setForeground(new java.awt.Color(238, 112, 82));
        btn_regresa_cronograma.setText("CRONOGRAMA");
        btn_regresa_cronograma.setMargin(new java.awt.Insets(5, 14, 5, 14));
        btn_regresa_cronograma.setOpaque(false);
        btn_regresa_cronograma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_regresa_cronogramaActionPerformed(evt);
            }
        });
        jp_horarios.add(btn_regresa_cronograma, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 450, -1, -1));

        btn_ira_fix.setBackground(new java.awt.Color(204, 204, 204));
        btn_ira_fix.setFont(new java.awt.Font("Comic Sans MS", 1, 18)); // NOI18N
        btn_ira_fix.setForeground(new java.awt.Color(238, 112, 82));
        btn_ira_fix.setText("FIXTURY");
        btn_ira_fix.setMargin(new java.awt.Insets(5, 14, 5, 14));
        btn_ira_fix.setOpaque(false);
        btn_ira_fix.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_ira_fixActionPerformed(evt);
            }
        });
        jp_horarios.add(btn_ira_fix, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 450, -1, -1));

        lbl_fondo_Hora_interno.setForeground(new java.awt.Color(238, 112, 82));
        lbl_fondo_Hora_interno.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbl_fondo_Hora_interno.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/LOGO_TORNEO-.jpg"))); // NOI18N
        lbl_fondo_Hora_interno.setText("815,560");
        lbl_fondo_Hora_interno.setMaximumSize(new java.awt.Dimension(815, 560));
        lbl_fondo_Hora_interno.setMinimumSize(new java.awt.Dimension(815, 560));
        lbl_fondo_Hora_interno.setPreferredSize(new java.awt.Dimension(815, 560));
        jp_horarios.add(lbl_fondo_Hora_interno, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 815, 460));

        jp_principal.add(jp_horarios, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 815, 560));

        getContentPane().add(jp_principal, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 815, 660));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txt_UsuarioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_txt_UsuarioMouseClicked
        txt_Usuario.setText("");
    }//GEN-LAST:event_txt_UsuarioMouseClicked

    private void jpass_contraseñaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jpass_contraseñaMouseClicked
        jpass_contraseña.setText("");
    }//GEN-LAST:event_jpass_contraseñaMouseClicked

    private void lbl_salirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_salirMouseClicked
        // System.exit(0); estos dos comndos cierran el jframe al momento de dar click en el label de la x
        this.dispose();
    }//GEN-LAST:event_lbl_salirMouseClicked

    private void lbl_minimizarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_minimizarMouseClicked
        this.setExtendedState(ICONIFIED);
    }//GEN-LAST:event_lbl_minimizarMouseClicked

    private void lbl_img_CronogramaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_img_CronogramaMouseClicked
        lbl_fondo_Crono_interno.setVisible(true);
        jp_menu.setVisible(false);
        jp_cronograma.setVisible(true);
        jpp_fixturys.setVisible(false);
        jp_configuracion.setVisible(false);
        jp_horarios.setVisible(false);
        jp_ingreso.setVisible(false);
        mostrarCronograma("");

    }//GEN-LAST:event_lbl_img_CronogramaMouseClicked

    private void lbl_img_HorariosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_img_HorariosMouseClicked
        jp_menu.setVisible(false);
        jp_cronograma.setVisible(false);
        jpp_fixturys.setVisible(false);
        jp_configuracion.setVisible(false);
        jp_horarios.setVisible(true);
        jp_ingreso.setVisible(false);
        mostrarHorarios("");

    }//GEN-LAST:event_lbl_img_HorariosMouseClicked

    private void lbl_Volver_ConfigMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_Volver_ConfigMouseClicked
        jp_menu.setVisible(true);
        jp_cronograma.setVisible(false);
        jpp_fixturys.setVisible(false);
        jp_configuracion.setVisible(false);
        jp_horarios.setVisible(false);

    }//GEN-LAST:event_lbl_Volver_ConfigMouseClicked

    private void lbl_Volver_HorariosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_Volver_HorariosMouseClicked
        jp_menu.setVisible(true);
        jp_cronograma.setVisible(false);
        jpp_fixturys.setVisible(false);
        jp_configuracion.setVisible(false);
        jp_horarios.setVisible(false);

    }//GEN-LAST:event_lbl_Volver_HorariosMouseClicked

    private void lbl_Volver_CronogramaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_Volver_CronogramaMouseClicked
        jp_menu.setVisible(true);
        jp_cronograma.setVisible(false);
        jpp_fixturys.setVisible(false);
        jp_configuracion.setVisible(false);
        jp_horarios.setVisible(false);

    }//GEN-LAST:event_lbl_Volver_CronogramaMouseClicked

    private void lbl_img_configuracionMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_img_configuracionMouseClicked
        jp_menu.setVisible(false);
        jpp_fixturys.setVisible(false);
        jp_configuracion.setVisible(true);
        jp_horarios.setVisible(false);
        jp_ingreso.setVisible(false);
        txt_Nombre_equipos.setText("");
        txt_Nombre_equipos.requestFocus();

    }//GEN-LAST:event_lbl_img_configuracionMouseClicked

    private void lbl_Crono_interMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_Crono_interMouseClicked

    }//GEN-LAST:event_lbl_Crono_interMouseClicked

    private void btn_enter_ingresoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_enter_ingresoMouseClicked

        String valor = "";
        String sql = "";
        if (valor.equals("")) {
            sql = "SELECT * FROM usuarios";
        } else {
            sql = "SELECT * FROM usuarios WHERE  Nombre=+valor";
        }
        try {
            Statement st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {

                String Usuario = rs.getString(7);
                String Contraseña = rs.getString(8);

                String pass;
                pass = new String(jpass_contraseña.getPassword());

                if (txt_Usuario.getText().equals(Usuario) && pass.equals(Contraseña)) {
                    jp_menu.setVisible(true);
                    jp_cronograma.setVisible(false);
                    jpp_fixturys.setVisible(false);
                    jp_configuracion.setVisible(false);
                    jp_horarios.setVisible(false);
                    jp_ingreso.setVisible(false);
                    jp_registro_nuevo.setVisible(false);

                } else {
                    //JOptionPane.showMessageDialog(null, "Usuario y/o Contraseña incorrecto verifique por favor!!!");
                    txt_Usuario.setText("ERROR !!!");
                    jpass_contraseña.setText("");
                    txt_Usuario.requestFocus();
                }
            }
        } catch (SQLException ex) {
            Logger.getLogger(interface_torneo.class.getName()).log(Level.SEVERE, null, ex);

        }


    }//GEN-LAST:event_btn_enter_ingresoMouseClicked

    private void txt_UsuarioKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_UsuarioKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            jpass_contraseña.requestFocus();
        }
    }//GEN-LAST:event_txt_UsuarioKeyPressed

    private void jpass_contraseñaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jpass_contraseñaKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            txt_Usuario.requestFocus();
        }
    }//GEN-LAST:event_jpass_contraseñaKeyPressed

    private void ingresoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_ingresoKeyPressed


    }//GEN-LAST:event_ingresoKeyPressed

    private void btn_cronogramaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_cronogramaActionPerformed

        lbl_fondo_Crono_interno.setVisible(true);
        jp_menu.setVisible(false);
        jpp_fixturys.setVisible(false);
        jp_cronograma.setVisible(true);
        jp_configuracion.setVisible(false);
        jp_horarios.setVisible(false);
        jp_ingreso.setVisible(false);
        mostrarCronograma("");
    }//GEN-LAST:event_btn_cronogramaActionPerformed

    private void btn_agregar_equipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_agregar_equipoActionPerformed
        if (txt_Nombre_equipos.getText().equals("")) {

            JOptionPane.showMessageDialog(null, "NO HAY EQUIPO PARA INSERTAR EN LA TABLA", "SEÑOR USUARIO", JOptionPane.ERROR_MESSAGE);

        } else {
            try {
                PreparedStatement pst = cn.prepareStatement("INSERT INTO lista_de_equipos( Codigo,Nombre)values(?,?)");
                int n = 0;
                pst.setInt(1, n);
                pst.setString(2, txt_Nombre_equipos.getText());
                pst.executeUpdate();
                mostrarequipos("");
                txt_Nombre_equipos.requestFocus();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "No se almaceno el registro !!!","SEÑOR USUARIO",JOptionPane.ERROR_MESSAGE);
//                JOptionPane.showMessageDialog(null, "No se almaceno el registro  !!!" + e.getMessage());
                System.out.println(e.getMessage());
            }
        }
        
    }//GEN-LAST:event_btn_agregar_equipoActionPerformed

    private void btn_horariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_horariosActionPerformed

        lbl_fondo_Crono_interno.setVisible(true);
        jp_menu.setVisible(false);
        jpp_fixturys.setVisible(false);
        jp_cronograma.setVisible(false);
        jp_configuracion.setVisible(false);
        jp_horarios.setVisible(true);
        jp_ingreso.setVisible(false);
        mostrarHorarios("");
    }//GEN-LAST:event_btn_horariosActionPerformed

    private void btn_horarios_desde_cronogramaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_horarios_desde_cronogramaActionPerformed

        lbl_fondo_Crono_interno.setVisible(true);
        jp_menu.setVisible(false);
        jpp_fixturys.setVisible(false);
        jp_cronograma.setVisible(false);
        jp_configuracion.setVisible(false);
        jp_horarios.setVisible(true);
        jp_ingreso.setVisible(false);
        mostrarHorarios("");
    }//GEN-LAST:event_btn_horarios_desde_cronogramaActionPerformed

    private void btn_enter_ingresoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_enter_ingresoActionPerformed

    }//GEN-LAST:event_btn_enter_ingresoActionPerformed

    private void lbl_registro_nuevoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbl_registro_nuevoMouseClicked

        jp_registro_nuevo.setVisible(true);
        jp_menu.setVisible(false);
        jpp_fixturys.setVisible(false);
        jp_cronograma.setVisible(false);
        jp_configuracion.setVisible(false);
        jp_horarios.setVisible(false);
        jp_ingreso.setVisible(false);

    }//GEN-LAST:event_lbl_registro_nuevoMouseClicked

    private void txt_UsuarioKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_UsuarioKeyTyped
        char c = evt.getKeyChar();
        if ((c < 'a' || c > 'z') && (c < 'A' || c > 'Z') && (c < ' ' || c > ' ')) {
            evt.consume();
        }
    }//GEN-LAST:event_txt_UsuarioKeyTyped

    private void btn_enter_reg_nuevoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btn_enter_reg_nuevoMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_btn_enter_reg_nuevoMouseClicked

    private void btn_enter_reg_nuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_enter_reg_nuevoActionPerformed

        String Nombre, Apellido, Documento, Correo, Telefono;

        Nombre = txt_reg_nuevo_nombre.getText();
        Apellido = txt_reg_nuevo_apellido.getText();
        Documento = txt_reg_nuevo_documento.getText();
        Correo = txt_reg_nuevo_correo.getText();
        Telefono = txt_reg_nuevo_teléfono.getText();

        if (txt_reg_nuevo_nombre.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "NO INGRESO SU NOMBRE !!!", "SEÑOR USUARIO", JOptionPane.ERROR_MESSAGE);
        } else if (txt_reg_nuevo_apellido.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "NO INGRESO SU APELLIDO !!!", "SEÑOR USUARIO", JOptionPane.ERROR_MESSAGE);
        } else if (txt_reg_nuevo_documento.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "NO INGRESO SU DOCUMENTO !!!", "SEÑOR USUARIO", JOptionPane.ERROR_MESSAGE);
        } else if (txt_reg_nuevo_teléfono.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "NO INGRESO SU TELÉFONO !!!", "SEÑOR USUARIO", JOptionPane.ERROR_MESSAGE);
        } else if (txt_reg_nuevo_correo.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "NO INGRESO SU CORREO !!!", "SEÑOR USUARIO", JOptionPane.ERROR_MESSAGE);
        } else if (txt_reg_nuevo_usuario.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "NO INGRESO SU USUARIO !!!", "SEÑOR USUARIO", JOptionPane.ERROR_MESSAGE);
        } else if (txt_reg_nuevo_contraseña.getText().equals("")) {
            JOptionPane.showMessageDialog(null, "NO INGRESO SU CONTRASEÑA !!!", "SEÑOR USUARIO", JOptionPane.ERROR_MESSAGE);
        } else {
            try {
                PreparedStatement pst = cn.prepareStatement("INSERT INTO usuarios( Nombre, Apellido, Documento, Correo, Telefono, Usuario, Contraseña )values(?,?,?,?,?,?,?,?)");
                                
                pst.setString(1, txt_reg_nuevo_nombre.getText());
                pst.setString(2, txt_reg_nuevo_apellido.getText());
                pst.setString(3, txt_reg_nuevo_documento.getText());
                pst.setString(4, txt_reg_nuevo_correo.getText());
                pst.setString(5, txt_reg_nuevo_teléfono.getText());
                pst.setString(6, txt_reg_nuevo_usuario.getText());
                pst.setString(7, txt_reg_nuevo_contraseña.getText());
                pst.executeUpdate();

                //JOptionPane.showMessageDialog(null, " Registros almacenados en Usuarios !!!");
                jp_menu.setVisible(true);
                jpp_fixturys.setVisible(false);
                jp_cronograma.setVisible(false);
                jp_configuracion.setVisible(false);
                jp_horarios.setVisible(false);
                jp_ingreso.setVisible(false);
                jp_registro_nuevo.setVisible(false);

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "No se almacenaron los registros !!!","SEÑOR USUARIO",JOptionPane.ERROR_MESSAGE);
//                JOptionPane.showMessageDialog(null, "No se almacenaron los registros  !!!" + e.getMessage());
                System.out.println(e.getMessage());
            }
        }
    }//GEN-LAST:event_btn_enter_reg_nuevoActionPerformed

    private void txt_reg_nuevo_nombreKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_reg_nuevo_nombreKeyTyped
        char c = evt.getKeyChar();
        if ((c < 'a' || c > 'z') && (c < 'A' || c > 'Z') && (c < ' ' || c > ' ')) {
            evt.consume();
        }
    }//GEN-LAST:event_txt_reg_nuevo_nombreKeyTyped

    private void txt_reg_nuevo_apellidoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_reg_nuevo_apellidoKeyTyped
        char c = evt.getKeyChar();
        if ((c < 'a' || c > 'z') && (c < 'A' || c > 'Z') && (c < ' ' || c > ' ')) {
            evt.consume();
        }
    }//GEN-LAST:event_txt_reg_nuevo_apellidoKeyTyped

    private void txt_reg_nuevo_correoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_reg_nuevo_correoKeyTyped

    }//GEN-LAST:event_txt_reg_nuevo_correoKeyTyped

    private void txt_reg_nuevo_documentoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_reg_nuevo_documentoKeyTyped
        char c = evt.getKeyChar();
        if ((c < '0' || c > '9')) {
            evt.consume();
        }
    }//GEN-LAST:event_txt_reg_nuevo_documentoKeyTyped

    private void btn_regersa_CONFIGURACIONActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_regersa_CONFIGURACIONActionPerformed

        jp_menu.setVisible(false);
        jpp_fixturys.setVisible(false);
        jp_cronograma.setVisible(false);
        jp_configuracion.setVisible(true);
        jp_horarios.setVisible(false);
        jp_ingreso.setVisible(false);
        jp_registro_nuevo.setVisible(false);

    }//GEN-LAST:event_btn_regersa_CONFIGURACIONActionPerformed

    private void btn_regresa_cronogramaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_regresa_cronogramaActionPerformed

        jp_menu.setVisible(false);
        jpp_fixturys.setVisible(false);
        jp_cronograma.setVisible(true);
        jp_configuracion.setVisible(false);
        jp_horarios.setVisible(false);
        jp_ingreso.setVisible(false);
        jp_registro_nuevo.setVisible(false);

    }//GEN-LAST:event_btn_regresa_cronogramaActionPerformed

    private void btn_ira_fixActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ira_fixActionPerformed

        jp_menu.setVisible(false);
        jpp_fixturys.setVisible(true);
        jp_cronograma.setVisible(false);
        jp_configuracion.setVisible(false);
        jp_horarios.setVisible(false);
        jp_ingreso.setVisible(false);
        jp_registro_nuevo.setVisible(false);
    }//GEN-LAST:event_btn_ira_fixActionPerformed

    private void btn_vaciar_tablaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_vaciar_tablaActionPerformed

        try {
            PreparedStatement pst = cn.prepareStatement("TRUNCATE TABLE `lista_de_equipos` ");

            pst.executeUpdate();
            mostrarequipos("");

            txt_Nombre_equipos.requestFocus();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se borro la tabla !!!","SEÑOR USUARIO",JOptionPane.ERROR_MESSAGE);
//            JOptionPane.showMessageDialog(null, "No se BORRO LA TABLA !!!" + e.getMessage());
            System.out.println(e.getMessage());
        }
        try {
            PreparedStatement pst = cn.prepareStatement("TRUNCATE TABLE `horarios` ");

            pst.executeUpdate();
            mostrarequipos("");

            txt_Nombre_equipos.requestFocus();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se borro la tabla !!!","SEÑOR USUARIO",JOptionPane.ERROR_MESSAGE);
//            JOptionPane.showMessageDialog(null, "No se BORRO LA TABLA !!!" + e.getMessage());
            System.out.println(e.getMessage());
        }
    }//GEN-LAST:event_btn_vaciar_tablaActionPerformed

    private void btn_enter_ingresoKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_btn_enter_ingresoKeyPressed

        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
            String valor = "";
            String sql = "";
            if (valor.equals("")) {
                sql = "SELECT * FROM usuarios";
            } else {
                sql = "SELECT * FROM usuarios WHERE  Nombre=+valor";
            }
            try {
                Statement st = cn.createStatement();
                ResultSet rs = st.executeQuery(sql);
                while (rs.next()) {

                    String Usuario = rs.getString(7);
                    String Contraseña = rs.getString(8);

                    String pass;
                    pass = new String(jpass_contraseña.getPassword());

                    if (txt_Usuario.getText().equals(Usuario) && pass.equals(Contraseña)) {
                        jp_menu.setVisible(true);
                        jp_cronograma.setVisible(false);
                        jpp_fixturys.setVisible(false);
                        jp_configuracion.setVisible(false);
                        jp_horarios.setVisible(false);
                        jp_ingreso.setVisible(false);
                        jp_registro_nuevo.setVisible(false);

                    } else {
                        //JOptionPane.showMessageDialog(null, "Usuario y/o Contraseña incorrecto verifique por favor!!!");
                        txt_Usuario.setText("ERROR !!!");
                        jpass_contraseña.setText("ERROR !!!");
                        txt_Usuario.requestFocus();
                    }
                }
            } catch (SQLException ex) {
                Logger.getLogger(interface_torneo.class.getName()).log(Level.SEVERE, null, ex);

            }
        }
    }//GEN-LAST:event_btn_enter_ingresoKeyPressed

    private void btn_equipo1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_equipo1ActionPerformed
        int fila = jt_cronograma.getSelectedRow();
        if (fila >= 0) {

            lbl_equipo_1.setText(jt_cronograma.getValueAt(fila, 0).toString());
            lbl_equipo1_fix.setText(lbl_equipo_1.getText());
        } else {
            System.out.println("Fila no seleccionada !!!");
            JOptionPane.showMessageDialog(null, "NO HAY EQUIPO SELECCIONADO !!!", "SEÑOR USUARIO", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_equipo1ActionPerformed

    private void btn_equipo2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_equipo2ActionPerformed
        int fila = jt_cronograma.getSelectedRow();
        if (fila >= 0) {

            lbl_equipo_2.setText(jt_cronograma.getValueAt(fila, 0).toString());
            lbl_equipo2_fix.setText(lbl_equipo_2.getText());
        } else {
            System.out.println("Fila no seleccionada !!!");
            JOptionPane.showMessageDialog(null, "NO HAY EQUIPO SELECCIONADO !!!", "SEÑOR USUARIO", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_equipo2ActionPerformed

    private void btn_equipo3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_equipo3ActionPerformed
        int fila = jt_cronograma.getSelectedRow();
        if (fila >= 0) {

            lbl_equipo_3.setText(jt_cronograma.getValueAt(fila, 0).toString());
            lbl_equipo3_fix.setText(lbl_equipo_3.getText());
        } else {
            System.out.println("Fila no seleccionada !!!");
            JOptionPane.showMessageDialog(null, "NO HAY EQUIPO SELECCIONADO !!!", "SEÑOR USUARIO", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_equipo3ActionPerformed

    private void btn_equipo4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_equipo4ActionPerformed
        int fila = jt_cronograma.getSelectedRow();
        if (fila >= 0) {

            lbl_equipo_4.setText(jt_cronograma.getValueAt(fila, 0).toString());
            lbl_equipo4_fix.setText(lbl_equipo_4.getText());
        } else {
            System.out.println("Fila no seleccionada !!!");
            JOptionPane.showMessageDialog(null, "NO HAY EQUIPO SELECCIONADO !!!", "SEÑOR USUARIO", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_equipo4ActionPerformed

    private void btn_equipo5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_equipo5ActionPerformed
        int fila = jt_cronograma.getSelectedRow();
        if (fila >= 0) {

            lbl_equipo_5.setText(jt_cronograma.getValueAt(fila, 0).toString());
            lbl_equipo5_fix.setText(lbl_equipo_5.getText());
        } else {
            System.out.println("Fila no seleccionada !!!");
            JOptionPane.showMessageDialog(null, "NO HAY EQUIPO SELECCIONADO !!!", "SEÑOR USUARIO", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_equipo5ActionPerformed

    private void btn_equipo6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_equipo6ActionPerformed
        int fila = jt_cronograma.getSelectedRow();
        if (fila >= 0) {

            lbl_equipo_6.setText(jt_cronograma.getValueAt(fila, 0).toString());
            lbl_equipo6_fix.setText(lbl_equipo_6.getText());
        } else {
            System.out.println("Fila no seleccionada !!!");
            JOptionPane.showMessageDialog(null, "NO HAY EQUIPO SELECCIONADO !!!", "SEÑOR USUARIO", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_equipo6ActionPerformed

    private void btn_equipo7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_equipo7ActionPerformed
        int fila = jt_cronograma.getSelectedRow();
        if (fila >= 0) {

            lbl_equipo_7.setText(jt_cronograma.getValueAt(fila, 0).toString());
            lbl_equipo7_fix.setText(lbl_equipo_7.getText());
            System.out.println("" + fila);
        } else {
            System.out.println("Fila no seleccionada !!!");
            JOptionPane.showMessageDialog(null, "NO HAY EQUIPO SELECCIONADO !!!", "SEÑOR USUARIO", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_equipo7ActionPerformed

    private void btn_equipo8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_equipo8ActionPerformed
        int fila = jt_cronograma.getSelectedRow();
        if (fila >= 0) {

            lbl_equipo_8.setText(jt_cronograma.getValueAt(fila, 0).toString());
            lbl_equipo8_fix.setText(lbl_equipo_8.getText());
            System.out.println("" + fila);
        } else {
            System.out.println("Fila no seleccionada !!!");
            JOptionPane.showMessageDialog(null, "NO HAY EQUIPO SELECCIONADO !!!", "SEÑOR USUARIO", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_equipo8ActionPerformed

    private void btn_fixturyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_fixturyActionPerformed
        jp_menu.setVisible(false);
        jpp_fixturys.setVisible(true);
        jp_cronograma.setVisible(false);
        jp_configuracion.setVisible(false);
        jp_horarios.setVisible(false);
        jp_ingreso.setVisible(false);
        jp_registro_nuevo.setVisible(false);
    }//GEN-LAST:event_btn_fixturyActionPerformed

    private void btn_eliminar_campoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_eliminar_campoActionPerformed
        int fila = jt_lista.getSelectedRow();
        System.out.println("" + fila);
        if (fila >= 0) {
            //lbl_cod.setText(jt_lista.getValueAt(fila, 0).toString());
            txt_Nombre_equipos.setText(jt_lista.getValueAt(fila, 1).toString());

        } else {
            System.out.println("Fila no seleccionada !!!");
            JOptionPane.showMessageDialog(null, "No selecciono fila para eliminar !!!","SEÑOR USUARIO",JOptionPane.ERROR_MESSAGE);
        }
        String cod = "";
        cod = jt_lista.getValueAt(fila, 0).toString();
        try {
            PreparedStatement pst = cn.prepareStatement("DELETE FROM lista_de_equipos WHERE Codigo = ' " + cod + "'");
            pst.executeUpdate();

            JOptionPane.showMessageDialog(null, "Registro Eliminado !!!");
            pst.executeUpdate();
            mostrarequipos("");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se encontro registro !!!","SEÑOR USUARIO",JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btn_eliminar_campoActionPerformed

    private void btn_generar_reporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_generar_reporteActionPerformed

        try {
            PreparedStatement pstA = cn.prepareStatement("INSERT INTO horarios( codigo, Hora, Local, Versus, Visitante)values(?,?,?,?,?)");
            String nA = "VS";
            int aA = 0;
            pstA.setInt(1, aA);
            pstA.setString(2, txt_horaA.getText());
            pstA.setString(3, lbl_equipo1_fix.getText());
            pstA.setString(4, nA);
            pstA.setString(5, lbl_equipo2_fix.getText());
            pstA.executeUpdate();

            PreparedStatement pstB = cn.prepareStatement("INSERT INTO horarios( codigo, Hora, Local, Versus, Visitante)values(?,?,?,?,?)");
            String nB = "VS";
            int aB = 0;
            pstB.setInt(1, aB);
            pstB.setString(2, txt_horaB.getText());
            pstB.setString(3, lbl_equipo3_fix.getText());
            pstB.setString(4, nB);
            pstB.setString(5, lbl_equipo4_fix.getText());
            pstB.executeUpdate();

            PreparedStatement pstC = cn.prepareStatement("INSERT INTO horarios( codigo, Hora, Local, Versus, Visitante)values(?,?,?,?,?)");
            String nC = "VS";
            int aC = 0;
            pstC.setInt(1, aC);
            pstC.setString(2, txt_horaC.getText());
            pstC.setString(3, lbl_equipo5_fix.getText());
            pstC.setString(4, nC);
            pstC.setString(5, lbl_equipo6_fix.getText());
            pstC.executeUpdate();

            PreparedStatement pstD = cn.prepareStatement("INSERT INTO horarios( codigo, Hora, Local, Versus, Visitante)values(?,?,?,?,?)");
            String nD = "VS";
            int aD = 0;
            pstD.setInt(1, aD);
            pstD.setString(2, txt_horaD.getText());
            pstD.setString(3, lbl_equipo7_fix.getText());
            pstD.setString(4, nD);
            pstD.setString(5, lbl_equipo8_fix.getText());
            pstD.executeUpdate();
            mostrarHorarios("");

            //JOptionPane.showMessageDialog(null, " Almacenado en horarios!!!");
            txt_Nombre_equipos.requestFocus();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se almaceno registro !!!","SEÑOR USUARIO",JOptionPane.INFORMATION_MESSAGE);
            //JOptionPane.showMessageDialog(null, "No se almaceno el registro  !!!" + e.getMessage());
            System.out.println(e.getMessage());
        }
        jp_menu.setVisible(false);
        jpp_fixturys.setVisible(false);
        jp_cronograma.setVisible(false);
        jp_configuracion.setVisible(false);
        jp_horarios.setVisible(true);
        jp_ingreso.setVisible(false);
        jp_registro_nuevo.setVisible(false);
        mostrarHorarios("");
        
        
    }//GEN-LAST:event_btn_generar_reporteActionPerformed

    private void btn_imprimir_horariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_imprimir_horariosActionPerformed
        try {
            MessageFormat headerFormat = new MessageFormat("!!! REGISTRO DE LOS HORARIOS ¡¡¡");
            MessageFormat footerFormat = new MessageFormat("!!! ADMINISTRADOR DE TORNEOS DE FUTBOL DE SALON JAGA¡¡¡");
            jt_horarios.print(JTable.PrintMode.NORMAL, headerFormat, footerFormat);
        } catch (Exception e) {
            Logger.getLogger(interface_torneo.class.getName()).log(Level.SEVERE, null, e);
        }
    }//GEN-LAST:event_btn_imprimir_horariosActionPerformed

    private void jpp_fixturysFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_jpp_fixturysFocusGained
        
       
    }//GEN-LAST:event_jpp_fixturysFocusGained

    private void btn_Generar_reporte_cruzadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Generar_reporte_cruzadosActionPerformed
        
        try {
            PreparedStatement pstA = cn.prepareStatement("INSERT INTO horarios( codigo, Hora, Local, Versus, Visitante)values(?,?,?,?,?)");
            String nA = "VS";
            int aA = 0;
            pstA.setInt(1, aA);
            pstA.setString(2, "");
            pstA.setString(3, "CRUZADO A");
            pstA.setString(4, "");
            pstA.setString(5, "");
            pstA.executeUpdate();

            PreparedStatement pstB = cn.prepareStatement("INSERT INTO horarios( codigo, Hora, Local, Versus, Visitante)values(?,?,?,?,?)");
            String nB = "VS";
            int aB = 0;
            pstB.setInt(1, aB);
            pstB.setString(2, txt_HoraCruzadoA.getText());
            pstB.setString(3, txt_Ganador_llaveA.getText());
            pstB.setString(4, nB);
            pstB.setString(5, txt_Ganador_llaveB.getText());
            pstB.executeUpdate();
            
            PreparedStatement pstD = cn.prepareStatement("INSERT INTO horarios( codigo, Hora, Local, Versus, Visitante)values(?,?,?,?,?)");
            String nD = "VS";
            int aD = 0;
            pstD.setInt(1, aD);
            pstD.setString(2, "");
            pstD.setString(3, "CRUZADO B");
            pstD.setString(4, "");
            pstD.setString(5, "");
            pstD.executeUpdate();

            PreparedStatement pstC = cn.prepareStatement("INSERT INTO horarios( codigo, Hora, Local, Versus, Visitante)values(?,?,?,?,?)");
            String nC = "VS";
            int aC = 0;
            pstC.setInt(1, aC);
            pstC.setString(2, txt_HoraCruzadoB.getText());
            pstC.setString(3, txt_Ganador_llaveC.getText());
            pstC.setString(4, nC);
            pstC.setString(5, txt_Ganador_llaveD.getText());
            pstC.executeUpdate();
            
            
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No se almaceno registro !!!","SEÑOR USUARIO",JOptionPane.INFORMATION_MESSAGE);
            //JOptionPane.showMessageDialog(null, "No se almaceno el registro  !!!" + e.getMessage());
            System.out.println(e.getMessage());
        }
        jp_menu.setVisible(false);
        jpp_fixturys.setVisible(false);
        jp_cronograma.setVisible(false);
        jp_configuracion.setVisible(false);
        jp_horarios.setVisible(true);
        jp_ingreso.setVisible(false);
        jp_registro_nuevo.setVisible(false);
        mostrarHorarios("");
        
    }//GEN-LAST:event_btn_Generar_reporte_cruzadosActionPerformed

    private void btn_Generar_reporte_finalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_Generar_reporte_finalActionPerformed
        
        try {
            PreparedStatement pstA = cn.prepareStatement("INSERT INTO horarios( codigo, Hora, Local, Versus, Visitante)values(?,?,?,?,?)");
            String nA = "VS";
            int aA = 0;
            pstA.setInt(1, aA);
            pstA.setString(2, "");
            pstA.setString(3, "!!! GRAN FINAL ¡¡¡");
            pstA.setString(4, "");
            pstA.setString(5, "");
            pstA.executeUpdate();

            PreparedStatement pstB = cn.prepareStatement("INSERT INTO horarios( codigo, Hora, Local, Versus, Visitante)values(?,?,?,?,?)");
            String nB = "VS";
            int aB = 0;
            pstB.setInt(1, aB);
            pstB.setString(2, txt_Hora_final.getText());
            pstB.setString(3, txt_Ganador_CruzadoA.getText());
            pstB.setString(4, nB);
            pstB.setString(5, txt_Ganador_CruzadoB.getText());
            pstB.executeUpdate();
            
           
            
            
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "No sealmaceno el registro !!!","SEÑOR USUARIO",JOptionPane.ERROR_MESSAGE);
            //JOptionPane.showMessageDialog(null, "No se almaceno el registro  !!!" + e.getMessage());
            System.out.println(e.getMessage());
        }
        jp_menu.setVisible(false);
        jpp_fixturys.setVisible(false);
        jp_cronograma.setVisible(false);
        jp_configuracion.setVisible(false);
        jp_horarios.setVisible(true);
        jp_ingreso.setVisible(false);
        jp_registro_nuevo.setVisible(false);
        mostrarHorarios("");
    }//GEN-LAST:event_btn_Generar_reporte_finalActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new interface_torneo().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel LBL_TIT_HORARIOS;
    private javax.swing.JButton btn_Generar_reporte_cruzados;
    private javax.swing.JButton btn_Generar_reporte_final;
    private javax.swing.JButton btn_agregar_equipo;
    private javax.swing.JButton btn_cronograma;
    private javax.swing.JButton btn_eliminar_campo;
    private javax.swing.JButton btn_enter_ingreso;
    private javax.swing.JButton btn_enter_reg_nuevo;
    private javax.swing.JButton btn_equipo1;
    private javax.swing.JButton btn_equipo2;
    private javax.swing.JButton btn_equipo3;
    private javax.swing.JButton btn_equipo4;
    private javax.swing.JButton btn_equipo5;
    private javax.swing.JButton btn_equipo6;
    private javax.swing.JButton btn_equipo7;
    private javax.swing.JButton btn_equipo8;
    private javax.swing.JButton btn_fixtury;
    private javax.swing.JButton btn_generar_reporte;
    private javax.swing.JButton btn_horarios;
    private javax.swing.JButton btn_horarios_desde_cronograma;
    private javax.swing.JButton btn_imprimir_horarios;
    private javax.swing.JButton btn_ira_fix;
    private javax.swing.JButton btn_regersa_CONFIGURACION;
    private javax.swing.JButton btn_regresa_cronograma;
    private javax.swing.JButton btn_vaciar_tabla;
    private javax.swing.JPanel ingreso;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JPanel jp_configuracion;
    private javax.swing.JPanel jp_cronograma;
    private javax.swing.JPanel jp_fixtury1;
    private javax.swing.JPanel jp_fixtury2;
    private javax.swing.JPanel jp_fixtury3;
    private javax.swing.JPanel jp_horarios;
    private javax.swing.JPanel jp_ingreso;
    private javax.swing.JPanel jp_menu;
    private javax.swing.JPanel jp_principal;
    private javax.swing.JPanel jp_registro_nuevo;
    private javax.swing.JPanel jp_superior;
    private javax.swing.JPasswordField jpass_contraseña;
    private javax.swing.JTabbedPane jpp_fixturys;
    private javax.swing.JTable jt_cronograma;
    private javax.swing.JTable jt_horarios;
    private javax.swing.JTable jt_lista;
    private javax.swing.JLabel lbl_Campeon;
    private javax.swing.JLabel lbl_Config_interno;
    private javax.swing.JLabel lbl_Crono_inter;
    private javax.swing.JLabel lbl_Volver_Config;
    private javax.swing.JLabel lbl_Volver_Cronograma;
    private javax.swing.JLabel lbl_Volver_Horarios;
    private javax.swing.JLabel lbl_calculadora;
    private javax.swing.JLabel lbl_equipo1_fix;
    private javax.swing.JLabel lbl_equipo2_fix;
    private javax.swing.JLabel lbl_equipo3_fix;
    private javax.swing.JLabel lbl_equipo4_fix;
    private javax.swing.JLabel lbl_equipo5_fix;
    private javax.swing.JLabel lbl_equipo6_fix;
    private javax.swing.JLabel lbl_equipo7_fix;
    private javax.swing.JLabel lbl_equipo8_fix;
    private javax.swing.JLabel lbl_equipo_1;
    private javax.swing.JLabel lbl_equipo_2;
    private javax.swing.JLabel lbl_equipo_3;
    private javax.swing.JLabel lbl_equipo_4;
    private javax.swing.JLabel lbl_equipo_5;
    private javax.swing.JLabel lbl_equipo_6;
    private javax.swing.JLabel lbl_equipo_7;
    private javax.swing.JLabel lbl_equipo_8;
    private javax.swing.JLabel lbl_fondoFinalFIX;
    private javax.swing.JLabel lbl_fondo_Config_interno;
    private javax.swing.JLabel lbl_fondo_Crono_interno;
    private javax.swing.JLabel lbl_fondo_Hora_interno;
    private javax.swing.JLabel lbl_fondo_fixtury;
    private javax.swing.JLabel lbl_fondo_reg_nuevo;
    private javax.swing.JLabel lbl_fondo_registro;
    private javax.swing.JLabel lbl_fonfo_fix_cruzados;
    private javax.swing.JLabel lbl_grupoA;
    private javax.swing.JLabel lbl_grupoB;
    private javax.swing.JLabel lbl_hor_interno;
    private javax.swing.JLabel lbl_img_Cronograma;
    private javax.swing.JLabel lbl_img_Horarios;
    private javax.swing.JLabel lbl_img_Usuario;
    private javax.swing.JLabel lbl_img_configuracion;
    private javax.swing.JLabel lbl_img_contraseña;
    private javax.swing.JLabel lbl_img_fondo;
    private javax.swing.JLabel lbl_img_usuario;
    private javax.swing.JLabel lbl_internet;
    private javax.swing.JLabel lbl_llaveA;
    private javax.swing.JLabel lbl_llaveB;
    private javax.swing.JLabel lbl_llaveC;
    private javax.swing.JLabel lbl_llaveD;
    private javax.swing.JLabel lbl_logo;
    private javax.swing.JLabel lbl_minimizar;
    private javax.swing.JLabel lbl_musica;
    private javax.swing.JLabel lbl_nombre_app;
    private javax.swing.JLabel lbl_registro_nuevo;
    private javax.swing.JLabel lbl_salir;
    private javax.swing.JLabel lbl_slogan;
    private javax.swing.JLabel lbl_tit_Campeon;
    private javax.swing.JLabel lbl_tit_Cronograma;
    private javax.swing.JLabel lbl_tit_CruzadoA;
    private javax.swing.JLabel lbl_tit_CruzadoB;
    private javax.swing.JLabel lbl_tit_Horarios;
    private javax.swing.JLabel lbl_tit_configuracion;
    private javax.swing.JLabel lbl_tit_contraseña;
    private javax.swing.JLabel lbl_tit_cronograma;
    private javax.swing.JLabel lbl_tit_reg_apellido;
    private javax.swing.JLabel lbl_tit_reg_contraseña;
    private javax.swing.JLabel lbl_tit_reg_correo;
    private javax.swing.JLabel lbl_tit_reg_documento;
    private javax.swing.JLabel lbl_tit_reg_nombre;
    private javax.swing.JLabel lbl_tit_reg_nuevo;
    private javax.swing.JLabel lbl_tit_reg_teléfono;
    private javax.swing.JLabel lbl_tit_reg_usuario;
    private javax.swing.JLabel lbl_tit_usuario;
    private javax.swing.JLabel nombre_equipo;
    private javax.swing.JTextField txt_GanadorA;
    private javax.swing.JTextField txt_GanadorB;
    private javax.swing.JTextField txt_GanadorC;
    private javax.swing.JTextField txt_GanadorCruzadoA;
    private javax.swing.JTextField txt_GanadorCruzadoB;
    private javax.swing.JTextField txt_GanadorD;
    private javax.swing.JTextField txt_Ganador_CruzadoA;
    private javax.swing.JTextField txt_Ganador_CruzadoB;
    private javax.swing.JTextField txt_Ganador_llaveA;
    private javax.swing.JTextField txt_Ganador_llaveB;
    private javax.swing.JTextField txt_Ganador_llaveC;
    private javax.swing.JTextField txt_Ganador_llaveD;
    private javax.swing.JTextField txt_HoraCruzadoA;
    private javax.swing.JTextField txt_HoraCruzadoB;
    private javax.swing.JTextField txt_Hora_final;
    private javax.swing.JTextField txt_Nombre_equipos;
    private javax.swing.JTextField txt_Usuario;
    private javax.swing.JTextField txt_horaA;
    private javax.swing.JTextField txt_horaB;
    private javax.swing.JTextField txt_horaC;
    private javax.swing.JTextField txt_horaD;
    private javax.swing.JTextField txt_reg_nuevo_apellido;
    private javax.swing.JTextField txt_reg_nuevo_contraseña;
    private javax.swing.JTextField txt_reg_nuevo_correo;
    private javax.swing.JTextField txt_reg_nuevo_documento;
    private javax.swing.JTextField txt_reg_nuevo_nombre;
    private javax.swing.JTextField txt_reg_nuevo_teléfono;
    private javax.swing.JTextField txt_reg_nuevo_usuario;
    // End of variables declaration//GEN-END:variables
Conectar_torneo ct = new Conectar_torneo();
    Connection cn = ct.conexion();

}
