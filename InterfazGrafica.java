// InterfazGrafica.java
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import javax.swing.event.*;

public class InterfazGrafica extends JFrame {
    private GestorMusica gestor;
    
    // Paleta Apple Music
    private static final Color APPLE_RED = new Color(252, 60, 68);
    private static final Color BG_LIGHT = new Color(248, 248, 248);
    private static final Color BG_WHITE = new Color(255, 255, 255);
    private static final Color TEXT_PRIMARY = new Color(29, 29, 31);
    private static final Color TEXT_SECONDARY = new Color(134, 134, 139);
    private static final Color BORDER = new Color(224, 224, 227);
    
    private DefaultListModel<ListaReproduccion> modeloListas;
    private JList<ListaReproduccion> listaReproduccion;
    private DefaultListModel<Cancion> modeloCancionesLista;
    private JList<Cancion> cancionesEnLista;
    
    private DefaultListModel<Artista> modeloArtistas;
    private JList<Artista> listaArtistas;
    private JTextArea infoArtista;
    
    private DefaultListModel<Cancion> modeloCanciones;
    private JList<Cancion> listaCanciones;
    private JTextArea infoCancion;

    public InterfazGrafica() {
        gestor = new GestorMusica();
        gestor.cargarDatosIniciales();
        
        setTitle("Music");
        setSize(1300, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(BG_LIGHT);
        
        inicializarUI();
        cargarDatos();
    }

    private void inicializarUI() {
        setLayout(new BorderLayout(0, 0));
        add(crearHeader(), BorderLayout.NORTH);
        
        JPanel main = new JPanel(new GridLayout(1, 3, 20, 0));
        main.setBackground(BG_LIGHT);
        main.setBorder(new EmptyBorder(20, 20, 20, 20));
        
        main.add(crearPanelListas());
        main.add(crearPanelArtistas());
        main.add(crearPanelCanciones());
        
        add(main, BorderLayout.CENTER);
    }

    private JPanel crearHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BG_WHITE);
        header.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER),
            new EmptyBorder(20, 25, 20, 25)
        ));
        
        JLabel titulo = new JLabel("Music");
        titulo.setFont(new Font("SF Pro Display", Font.BOLD, 28));
        titulo.setForeground(TEXT_PRIMARY);
        
        header.add(titulo, BorderLayout.WEST);
        return header;
    }

    private JPanel crearPanelListas() {
        JPanel panel = crearPanelBase("Listas");
        
        modeloListas = new DefaultListModel<ListaReproduccion>();
        listaReproduccion = new JList<ListaReproduccion>(modeloListas);
        configurarLista(listaReproduccion);
        listaReproduccion.addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) actualizarCancionesLista();
            }
        });

        modeloCancionesLista = new DefaultListModel<Cancion>();
        cancionesEnLista = new JList<Cancion>(modeloCancionesLista);
        configurarLista(cancionesEnLista);

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, 
            crearScrollPane(listaReproduccion), 
            crearScrollPane(cancionesEnLista));
        split.setDividerLocation(300);
        split.setDividerSize(1);
        split.setBorder(null);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        botones.setBackground(BG_WHITE);
        botones.add(crearBoton("Nueva Lista", true));
        botones.add(crearBoton("Agregar Cancion", false));
        
        ((JButton)botones.getComponent(0)).addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { crearNuevaLista(); }
        });
        ((JButton)botones.getComponent(1)).addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { agregarCancionALista(); }
        });

        panel.add(split, BorderLayout.CENTER);
        panel.add(botones, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearPanelArtistas() {
        JPanel panel = crearPanelBase("Artistas");
        
        modeloArtistas = new DefaultListModel<Artista>();
        listaArtistas = new JList<Artista>(modeloArtistas);
        configurarLista(listaArtistas);
        listaArtistas.addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) mostrarInfoArtista();
            }
        });

        infoArtista = new JTextArea();
        configurarTextArea(infoArtista);

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, 
            crearScrollPane(listaArtistas), 
            crearScrollPane(infoArtista));
        split.setDividerLocation(400);
        split.setDividerSize(1);
        split.setBorder(null);

        JButton btnNuevo = crearBoton("Nuevo Artista", true);
        btnNuevo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { crearNuevoArtista(); }
        });

        panel.add(split, BorderLayout.CENTER);
        panel.add(btnNuevo, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearPanelCanciones() {
        JPanel panel = crearPanelBase("Canciones");
        
        modeloCanciones = new DefaultListModel<Cancion>();
        listaCanciones = new JList<Cancion>(modeloCanciones);
        configurarLista(listaCanciones);
        listaCanciones.addListSelectionListener(new ListSelectionListener() {
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) mostrarInfoCancion();
            }
        });

        infoCancion = new JTextArea();
        configurarTextArea(infoCancion);

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT, 
            crearScrollPane(listaCanciones), 
            crearScrollPane(infoCancion));
        split.setDividerLocation(400);
        split.setDividerSize(1);
        split.setBorder(null);

        JButton btnNueva = crearBoton("Nueva Cancion", true);
        btnNueva.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { crearNuevaCancion(); }
        });

        panel.add(split, BorderLayout.CENTER);
        panel.add(btnNueva, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearPanelBase(String titulo) {
        JPanel panel = new JPanel(new BorderLayout(0, 15));
        panel.setBackground(BG_WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1, true),
            new EmptyBorder(20, 20, 20, 20)
        ));

        JLabel label = new JLabel(titulo);
        label.setFont(new Font("SF Pro Display", Font.BOLD, 18));
        label.setForeground(TEXT_PRIMARY);
        panel.add(label, BorderLayout.NORTH);
        
        return panel;
    }

    private JButton crearBoton(String texto, boolean principal) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("SF Pro Text", Font.PLAIN, 14));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        if (principal) {
            btn.setBackground(APPLE_RED);
            btn.setForeground(Color.WHITE);
        } else {
            btn.setBackground(BG_LIGHT);
            btn.setForeground(TEXT_PRIMARY);
        }
        
        btn.setBorder(new EmptyBorder(10, 20, 10, 20));
        return btn;
    }

    private void configurarLista(JList<?> lista) {
        lista.setBackground(BG_WHITE);
        lista.setForeground(TEXT_PRIMARY);
        lista.setFont(new Font("SF Pro Text", Font.PLAIN, 14));
        lista.setSelectionBackground(new Color(255, 235, 236));
        lista.setSelectionForeground(APPLE_RED);
        lista.setBorder(new EmptyBorder(8, 8, 8, 8));
        lista.setFixedCellHeight(36);
    }

    private void configurarTextArea(JTextArea area) {
        area.setBackground(BG_WHITE);
        area.setForeground(TEXT_SECONDARY);
        area.setFont(new Font("SF Pro Text", Font.PLAIN, 13));
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setBorder(new EmptyBorder(10, 10, 10, 10));
    }

    private JScrollPane crearScrollPane(JComponent comp) {
        JScrollPane scroll = new JScrollPane(comp);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(BG_WHITE);
        return scroll;
    }

    private void cargarDatos() {
        for (ListaReproduccion l : gestor.getListas()) modeloListas.addElement(l);
        for (Artista a : gestor.getArtistas()) modeloArtistas.addElement(a);
        for (Cancion c : gestor.getCanciones()) modeloCanciones.addElement(c);
    }

    private void actualizarCancionesLista() {
        modeloCancionesLista.clear();
        ListaReproduccion sel = listaReproduccion.getSelectedValue();
        if (sel != null) {
            for (Cancion c : sel.getCanciones()) modeloCancionesLista.addElement(c);
        }
    }

    private void mostrarInfoArtista() {
        Artista sel = listaArtistas.getSelectedValue();
        if (sel != null) {
            String info = sel.getNombre() + "\n" + sel.getPais() + " • " + sel.getGeneroMusical() + "\n\nCanciones:\n";
            for (Cancion c : gestor.getCanciones()) {
                if (c.getArtista().equals(sel)) info += "• " + c.getTitulo() + "\n";
            }
            infoArtista.setText(info);
        }
    }

    private void mostrarInfoCancion() {
        Cancion sel = listaCanciones.getSelectedValue();
        if (sel != null) {
            infoCancion.setText(sel.getTitulo() + "\n" + sel.getArtista().getNombre() + 
                "\n" + sel.getDuracionFormateada() + " • " + sel.getGenero());
        }
    }

    private void crearNuevaLista() {
        String nombre = JOptionPane.showInputDialog(this, "Nombre de la lista:", "Nueva Lista", JOptionPane.PLAIN_MESSAGE);
        if (nombre != null && !nombre.trim().isEmpty()) {
            ListaReproduccion nueva = new ListaReproduccion(nombre.trim());
            gestor.agregarLista(nueva);
            modeloListas.addElement(nueva);
            gestor.guardarDatos();
        }
    }

    private void crearNuevoArtista() {
        JTextField nombre = new JTextField();
        JTextField pais = new JTextField();
        JTextField genero = new JTextField();

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.add(new JLabel("Nombre:"));
        panel.add(nombre);
        panel.add(new JLabel("Pais:"));
        panel.add(pais);
        panel.add(new JLabel("Genero:"));
        panel.add(genero);

        int res = JOptionPane.showConfirmDialog(this, panel, "Nuevo Artista", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (res == JOptionPane.OK_OPTION && !nombre.getText().isEmpty()) {
            Artista nuevo = new Artista(nombre.getText().trim(), pais.getText().trim(), genero.getText().trim());
            gestor.agregarArtista(nuevo);
            modeloArtistas.addElement(nuevo);
            gestor.guardarDatos();
        }
    }

    private void crearNuevaCancion() {
        if (gestor.getArtistas().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Crea un artista primero");
            return;
        }

        JTextField titulo = new JTextField();
        JTextField duracion = new JTextField();
        JTextField genero = new JTextField();
        JComboBox<Artista> artista = new JComboBox<Artista>(gestor.getArtistas().toArray(new Artista[0]));

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.add(new JLabel("Titulo:"));
        panel.add(titulo);
        panel.add(new JLabel("Duracion (seg):"));
        panel.add(duracion);
        panel.add(new JLabel("Genero:"));
        panel.add(genero);
        panel.add(new JLabel("Artista:"));
        panel.add(artista);

        int res = JOptionPane.showConfirmDialog(this, panel, "Nueva Cancion", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (res == JOptionPane.OK_OPTION) {
            try {
                Cancion nueva = new Cancion(titulo.getText().trim(), Integer.parseInt(duracion.getText()), 
                    genero.getText().trim(), (Artista)artista.getSelectedItem());
                gestor.agregarCancion(nueva);
                modeloCanciones.addElement(nueva);
                gestor.guardarDatos();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Verifica los datos");
            }
        }
    }

    private void agregarCancionALista() {
        ListaReproduccion lista = listaReproduccion.getSelectedValue();
        if (lista == null || gestor.getCanciones().isEmpty()) return;

        Cancion cancion = (Cancion) JOptionPane.showInputDialog(this, "Selecciona:", "Agregar", 
            JOptionPane.PLAIN_MESSAGE, null, gestor.getCanciones().toArray(), null);

        if (cancion != null) {
            lista.agregarCancion(cancion);
            actualizarCancionesLista();
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {}
        
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new InterfazGrafica().setVisible(true);
            }
        });
    }
}