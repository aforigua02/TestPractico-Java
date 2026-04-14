import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TodoApp extends JFrame {
    // Creamos los atributos para la creacion de la ventana
    private JTextField txtTitulo;
    private JTextArea txtDescripcion;
    private JComboBox<String> cmbEstado;
    private JButton btnAgregar;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private JButton  btnEliminar;
    private JButton  btnCambiarEstado;
    private JComboBox<String> cmbFiltro;
    private JButton btnFiltrar;
    private TareaService service = new TareaService();

    // Constructor para iniciar la ventana
    public TodoApp(){
        this.setTitle("To do List");
        this.setSize(500,400);
        this.setLayout(new BorderLayout());
        txtTitulo = new JTextField(20);
        txtDescripcion = new JTextArea(3,20);
        cmbEstado = new JComboBox<>(new String[]{"Pendiente", "En progreso", "Completada"});
        btnAgregar = new JButton("Agregar Tarea");
        btnEliminar = new JButton("Eliminar");
        btnCambiarEstado = new JButton("Cambiar Estado");
        cmbFiltro = new JComboBox<>(new String[]{"Todas", "Pendiente", "En progreso", "Completada"});
        btnFiltrar = new JButton("Filtrar");

        //Funcion para agregar una nueva tarea
        btnAgregar.addActionListener(e -> {
            String titulo =txtTitulo.getText();
                if (titulo.isEmpty()){
                    JOptionPane.showMessageDialog(this,"El titulo es obligatorio", "Error", JOptionPane.ERROR_MESSAGE);
                }
                else {
                    service.agregar(new Tarea(txtTitulo.getText(), txtDescripcion.getText(), (String) cmbEstado.getSelectedItem()));
                    modeloTabla.addRow(new Object[]{txtTitulo.getText(),txtDescripcion.getText(),cmbEstado.getSelectedItem()});
                    txtTitulo.setText("");
                    txtDescripcion.setText("");
                }
        });

        //Agregamos el UI en la ventana
        JPanel panelFormulario = new JPanel();
        panelFormulario.add(new JLabel("Título:"));
        panelFormulario.add(txtTitulo);
        panelFormulario.add(new JLabel("Descripción:"));
        panelFormulario.add(txtDescripcion);
        panelFormulario.add(new JLabel("Estado:"));
        panelFormulario.add(cmbEstado);
        panelFormulario.add(btnAgregar);
        String[] columnas = {"Título","Descripcion","Estado"};
        JPanel panelFormularioFooter = new JPanel();
        panelFormularioFooter.add(btnCambiarEstado);
        panelFormularioFooter.add(btnEliminar);
        panelFormularioFooter.add(cmbFiltro);
        panelFormularioFooter.add(btnFiltrar);
        //Modelo de la tabla en UI
        modeloTabla = new DefaultTableModel(columnas, 0);
        tabla = new JTable(modeloTabla);

        //Funcion para eliminar una tarea
        btnEliminar.addActionListener(e -> {
            int filaSeleccionada = tabla.getSelectedRow();
            if (filaSeleccionada ==-1){
                JOptionPane.showMessageDialog(this, "Selecciona una tarea", "Advertencia", JOptionPane.WARNING_MESSAGE);
            }
            else{
                int respuesta = JOptionPane.showConfirmDialog(this,"¿Seguro que quieres eliminar este fila?","Confirmar",JOptionPane.YES_NO_OPTION);
                if(respuesta == JOptionPane.YES_OPTION){
                    service.eliminar(filaSeleccionada);
                    modeloTabla.removeRow(filaSeleccionada);
                }
            }
        });
        //Funcion para cambiar de estado una tarea a "Completada"
        btnCambiarEstado.addActionListener(e -> {
            int filaSeleccionada = tabla.getSelectedRow();
            if (filaSeleccionada ==-1){
                JOptionPane.showMessageDialog(this, "Selecciona una tarea", "Advertencia", JOptionPane.WARNING_MESSAGE);
            }
            else{
                modeloTabla.setValueAt("Completada", filaSeleccionada, 2);
                service.cambiarEstado(filaSeleccionada);
            }
        });
        //Filtro para tareas
        btnFiltrar.addActionListener(e -> {
            modeloTabla.setRowCount(0);
            String filtroResult = cmbFiltro.getSelectedItem().toString();
            for (Tarea tarea : service.filtrar(filtroResult)) {
                modeloTabla.addRow(new Object[]{tarea.getTitulo(), tarea.getDescripcion(), tarea.getEstado()});
            }
        });
        this.add(new JScrollPane(tabla), BorderLayout.CENTER);
        this.add(panelFormulario, BorderLayout.NORTH);
        this.add(panelFormularioFooter, BorderLayout.SOUTH);
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

}
