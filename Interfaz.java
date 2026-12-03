
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class Interfaz extends JFrame {

    private TablaHash tabla;

    private JTextField txtId;
    private JTextField txtTitulo;
    private JTextField txtDirector;
    private JTextField txtGenero;
    private JTextField txtAnio;
    private JTextField txtDuracion;
    private JTextField txtClasificacion;
    private JTextField txtEstado;

    private JButton btnInsertar;
    private JButton btnBuscar;
    private JButton btnActualizar;
    private JButton btnEliminar;
    private JButton btnCargar100;
    private JButton btnMostrarTabla;
    private JButton btnLimpiar;
    private JButton btnSalir;

    private JTable tablaPeliculas;
    private DefaultTableModel modelo;

    private JLabel lblTamano;
    private JLabel lblCantidad;
    private JLabel lblFactor;
    private JLabel lblColisiones;
    private JLabel lblHashInicial;
    private JLabel lblPosicionReal;
    private JLabel lblPosicionMayor;

    public Interfaz() {
        this(new TablaHash());
    }

    public Interfaz(TablaHash tabla) {
        if (tabla == null) {
            throw new IllegalArgumentException("La tabla hash no puede ser nula");
        }
        this.tabla = tabla;
        iniciarComponentes();
        actualizarEstadisticas();
        cargarRegistrosActivos();
    }

    private void iniciarComponentes() {
        setTitle("Sistema CineData - Tabla Hash");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 680);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        JPanel panelContenedor = new JPanel(new BorderLayout(8, 8));
        panelContenedor.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setContentPane(panelContenedor);

        JPanel panelArriba = new JPanel(new BorderLayout(8, 8));

        JPanel panelDatos = new JPanel(new GridLayout(4, 4, 8, 6));
        panelDatos.setBorder(BorderFactory.createTitledBorder("Datos de la pelicula"));

        txtId = new JTextField();
        txtTitulo = new JTextField();
        txtDirector = new JTextField();
        txtGenero = new JTextField();
        txtAnio = new JTextField();
        txtDuracion = new JTextField();
        txtClasificacion = new JTextField();
        txtEstado = new JTextField();

        panelDatos.add(new JLabel("ID:"));
        panelDatos.add(txtId);
        panelDatos.add(new JLabel("Titulo:"));
        panelDatos.add(txtTitulo);

        panelDatos.add(new JLabel("Director:"));
        panelDatos.add(txtDirector);
        panelDatos.add(new JLabel("Genero:"));
        panelDatos.add(txtGenero);

        panelDatos.add(new JLabel("Anio:"));
        panelDatos.add(txtAnio);
        panelDatos.add(new JLabel("Duracion (min):"));
        panelDatos.add(txtDuracion);

        panelDatos.add(new JLabel("Clasificacion:"));
        panelDatos.add(txtClasificacion);
        panelDatos.add(new JLabel("Estado:"));
        panelDatos.add(txtEstado);

        panelArriba.add(panelDatos, BorderLayout.CENTER);

        JPanel panelInfo = new JPanel(new GridLayout(2, 1, 5, 5));
        panelInfo.setPreferredSize(new Dimension(320, 170));

        JPanel panelStats = new JPanel(new GridLayout(5, 1, 2, 2));
        panelStats.setBorder(BorderFactory.createTitledBorder("Estadisticas"));
        lblTamano = new JLabel("Tamano: 0");
        lblCantidad = new JLabel("Peliculas: 0");
        lblFactor = new JLabel("Factor de carga: 0.00%");
        lblColisiones = new JLabel("Total colisiones: 0");
        lblPosicionMayor = new JLabel("Posicion con mas colisiones: -");

        panelStats.add(lblTamano);
        panelStats.add(lblCantidad);
        panelStats.add(lblFactor);
        panelStats.add(lblColisiones);
        panelStats.add(lblPosicionMayor);

        JPanel panelIndices = new JPanel(new GridLayout(2, 1, 2, 2));
        panelIndices.setBorder(BorderFactory.createTitledBorder("Indices Hash"));
        lblHashInicial = new JLabel("Hash inicial: -");
        lblPosicionReal = new JLabel("Posicion real: -");
        lblHashInicial.setFont(new Font("SansSerif", Font.BOLD, 12));
        lblPosicionReal.setFont(new Font("SansSerif", Font.BOLD, 12));

        panelIndices.add(lblHashInicial);
        panelIndices.add(lblPosicionReal);

        panelInfo.add(panelStats);
        panelInfo.add(panelIndices);
        panelArriba.add(panelInfo, BorderLayout.EAST);

        panelContenedor.add(panelArriba, BorderLayout.NORTH);

        JPanel panelCentro = new JPanel(new BorderLayout(8, 8));

        JPanel panelBotones = new JPanel(new GridLayout(2, 4, 6, 6));
        panelBotones.setBorder(BorderFactory.createTitledBorder("Acciones"));

        btnInsertar = new JButton("Insertar");
        btnBuscar = new JButton("Buscar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");
        btnCargar100 = new JButton("Cargar 100 peliculas");
        btnMostrarTabla = new JButton("Mostrar tabla hash");
        btnLimpiar = new JButton("Limpiar");
        btnSalir = new JButton("Salir");

        panelBotones.add(btnInsertar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnCargar100);
        panelBotones.add(btnMostrarTabla);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnSalir);

        panelCentro.add(panelBotones, BorderLayout.NORTH);

        String[] columnas = {
            "Pos. Real", "Hash Inicial", "Colisiones",
            "ID", "Titulo", "Director", "Genero",
            "Anio", "Duracion", "Clasificacion", "Estado"
        };

        modelo = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaPeliculas = new JTable(modelo);
        tablaPeliculas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaPeliculas.getTableHeader().setReorderingAllowed(false);

        JScrollPane scroll = new JScrollPane(tablaPeliculas);
        scroll.setBorder(BorderFactory.createTitledBorder("Registros"));
        panelCentro.add(scroll, BorderLayout.CENTER);

        panelContenedor.add(panelCentro, BorderLayout.CENTER);

        agregarEventos();
    }

    private void agregarEventos() {
        btnInsertar.addActionListener(e -> insertarPelicula());
        btnBuscar.addActionListener(e -> buscarPelicula());
        btnActualizar.addActionListener(e -> actualizarPelicula());
        btnEliminar.addActionListener(e -> eliminarPelicula());

        btnCargar100.addActionListener(e -> {
        int cargadas = DatosPeliculas.cargar(tabla);

        actualizarEstadisticas();
        cargarRegistrosActivos();

        JOptionPane.showMessageDialog(this,
        "Se cargaron " + cargadas + " peliculas.");
        });

        btnMostrarTabla.addActionListener(e -> mostrarTablaCompleta());

        btnLimpiar.addActionListener(e -> {
            limpiarCampos();
            lblHashInicial.setText("Hash inicial: -");
            lblPosicionReal.setText("Posicion real: -");
            cargarRegistrosActivos();
        });

        btnSalir.addActionListener(e -> dispose());

        tablaPeliculas.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = tablaPeliculas.getSelectedRow();
                if (fila != -1) {
                    String id = modelo.getValueAt(fila, 3).toString();
                    if (!id.equals("-")) {
                        Elemento el = tabla.buscar(id);
                        if (el != null) {
                            llenarCampos(el);
                            lblHashInicial.setText("Hash inicial: " + tabla.calcularIndice(el.getId()));
                            lblPosicionReal.setText("Posicion real: " + tabla.buscarPosicion(el.getId()));
                        }
                    }
                }
            }
        });
    }

    private void insertarPelicula() {
        try {
            int anio = Integer.parseInt(txtAnio.getText().trim());
            int duracion = Integer.parseInt(txtDuracion.getText().trim());

            Elemento nueva = new Elemento(
                txtId.getText(),
                txtTitulo.getText(),
                txtDirector.getText(),
                txtGenero.getText(),
                anio,
                duracion,
                txtClasificacion.getText(),
                txtEstado.getText()
            );

            String id = nueva.getId();
            int h1 = tabla.calcularIndice(id);

            if (tabla.insertar(nueva)) {
                int posReal = tabla.buscarPosicion(id);
                lblHashInicial.setText("Hash inicial: " + h1);
                lblPosicionReal.setText("Posicion real: " + posReal);
                actualizarEstadisticas();
                cargarRegistrosActivos();
                limpiarCampos();
                JOptionPane.showMessageDialog(this,
                    "Pelicula insertada.\nHash inicial: " + h1 + "\nPosicion real: " + posReal);
            } else {
                JOptionPane.showMessageDialog(this,
                    "No se pudo insertar (ID duplicado o tabla llena).",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Anio y duracion deben ser numeros enteros.",
                "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void buscarPelicula() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escribe el ID a buscar.");
            return;
        }

        int h1 = tabla.calcularIndice(id);
        int posReal = tabla.buscarPosicion(id);
        Elemento encontrada = tabla.buscar(id);

        if (encontrada != null) {
            llenarCampos(encontrada);
            lblHashInicial.setText("Hash inicial: " + h1);
            lblPosicionReal.setText("Posicion real: " + posReal);
            seleccionarFila(encontrada.getId());
        } else {
            lblHashInicial.setText("Hash inicial: " + h1);
            lblPosicionReal.setText("Posicion real: No encontrada");
            JOptionPane.showMessageDialog(this, "No se encontro la pelicula con ID " + id.toUpperCase());
        }
    }

    private void actualizarPelicula() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escribe el ID de la pelicula a actualizar.");
            return;
        }

        try {
            int anio = Integer.parseInt(txtAnio.getText().trim());
            int duracion = Integer.parseInt(txtDuracion.getText().trim());

            boolean ok = tabla.actualizar(
                id,
                txtTitulo.getText(),
                txtDirector.getText(),
                txtGenero.getText(),
                anio,
                duracion,
                txtClasificacion.getText(),
                txtEstado.getText()
            );

            if (ok) {
                lblHashInicial.setText("Hash inicial: " + tabla.calcularIndice(id));
                lblPosicionReal.setText("Posicion real: " + tabla.buscarPosicion(id));
                cargarRegistrosActivos();
                JOptionPane.showMessageDialog(this, "Pelicula actualizada.");
            } else {
                JOptionPane.showMessageDialog(this, "No existe una pelicula con ese ID.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Anio y duracion deben ser numeros enteros.",
                "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarPelicula() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escribe el ID de la pelicula a eliminar.");
            return;
        }

        int resp = JOptionPane.showConfirmDialog(this,
            "Eliminar pelicula " + id.toUpperCase() + "?",
            "Confirmar", JOptionPane.YES_NO_OPTION);

        if (resp == JOptionPane.YES_OPTION) {
            int h1 = tabla.calcularIndice(id);
            if (tabla.eliminar(id)) {
                lblHashInicial.setText("Hash inicial: " + h1);
                lblPosicionReal.setText("Posicion real: Eliminada");
                limpiarCampos();
                actualizarEstadisticas();
                cargarRegistrosActivos();
                JOptionPane.showMessageDialog(this, "Pelicula eliminada.");
            } else {
                JOptionPane.showMessageDialog(this, "No se encontro el ID.");
            }
        }
    }

    private void llenarCampos(Elemento el) {
        txtId.setText(el.getId());
        txtTitulo.setText(el.getTitulo());
        txtDirector.setText(el.getDirector());
        txtGenero.setText(el.getGenero());
        txtAnio.setText(String.valueOf(el.getAnio()));
        txtDuracion.setText(String.valueOf(el.getDuracion()));
        txtClasificacion.setText(el.getClasificacion());
        txtEstado.setText(el.getEstado());
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtTitulo.setText("");
        txtDirector.setText("");
        txtGenero.setText("");
        txtAnio.setText("");
        txtDuracion.setText("");
        txtClasificacion.setText("");
        txtEstado.setText("");
        txtId.requestFocus();
    }

    private void actualizarEstadisticas() {
        lblTamano.setText("Tamano: " + tabla.getTamano());
        lblCantidad.setText("Peliculas: " + tabla.getCantidadElementos());
        lblFactor.setText(String.format("Factor de carga: %.2f%%", tabla.getFactorCarga() * 100));
        lblColisiones.setText("Total colisiones: " + tabla.getTotalColisiones());
        
        lblPosicionMayor.setText(
        "Posicion con mas colisiones: " +
        tabla.getPosicionConMasColisiones()
        );
    }

    private void cargarRegistrosActivos() {
        modelo.setRowCount(0);
        for (int i = 0; i < tabla.getTamano(); i++) {
            Elemento el = tabla.getElementoEnPosicion(i);
            if (el != null) {
                String[] fila = el.aFilaTabla();
                modelo.addRow(new Object[]{
                    i,
                    tabla.calcularIndice(el.getId()),
                    tabla.getColisionesEnPosicion(i),
                    fila[0], fila[1], fila[2], fila[3],
                    fila[4], fila[5], fila[6], fila[7]
                });
            }
        }
    }

    private void mostrarTablaCompleta() {
        modelo.setRowCount(0);
        for (int i = 0; i < tabla.getTamano(); i++) {
            Elemento el = tabla.getElementoEnPosicion(i);
            if (el != null) {
                String[] fila = el.aFilaTabla();
                modelo.addRow(new Object[]{
                    i,
                    tabla.calcularIndice(el.getId()),
                    tabla.getColisionesEnPosicion(i),
                    fila[0], fila[1], fila[2], fila[3],
                    fila[4], fila[5], fila[6], fila[7]
                });
            } else {
                modelo.addRow(new Object[]{
                    i, "-", 0, "-", "Vacio", "-", "-", "-", "-", "-", "-"
                });
            }
        }
    }

    private void seleccionarFila(String id) {
        for (int i = 0; i < modelo.getRowCount(); i++) {
            if (modelo.getValueAt(i, 3).toString().equalsIgnoreCase(id)) {
                tablaPeliculas.setRowSelectionInterval(i, i);
                tablaPeliculas.scrollRectToVisible(tablaPeliculas.getCellRect(i, 0, true));
                break;
            }
        }
    }

}