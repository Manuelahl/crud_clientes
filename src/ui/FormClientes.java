package ui;

import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

import dao.ClienteDAO;
import model.Cliente;

public class FormClientes extends JFrame{
    ClienteDAO dao = new ClienteDAO();

    JTextField txtNombre = new JTextField(15);
    JTextField txtDocumento = new JTextField(15);
    JTextField txtCorreo = new JTextField(15);
    JTextField txtTelefono = new JTextField(15);
    JTextField txtTipo = new JTextField(15);
    JTextField txtId = new JTextField(5);

    JButton btnInsert = new JButton("Insertar");
    JButton btnUpdate = new JButton("Actualizar");
    JButton btnDelete = new JButton("Eliminar");
    JButton btnList = new JButton("Listar");

    public FormClientes() {
        setTitle("CRUD Clientes");
        setSize(400, 300);
        setLayout(new java.awt.GridLayout(8, 2));

        add(new JLabel("ID (solo para actualizar/eliminar):")); add(txtId);
        add(new JLabel("Nombre:")); add(txtNombre);
        add(new JLabel("Documento:")); add(txtDocumento);
        add(new JLabel("Correo:")); add(txtCorreo);
        add(new JLabel("Telefono:")); add(txtTelefono);
        add(new JLabel("Tipo (frecuente/eventual):")); add(txtTipo);

        add(btnInsert);
        add(btnUpdate);
        add(btnDelete);
        add(btnList);

        // INSERT
        btnInsert.addActionListener(e -> {
            Cliente c = new Cliente();
            c.setNombre(txtNombre.getText());
            c.setDocumento(txtDocumento.getText());
            c.setCorreo(txtCorreo.getText());
            c.setTelefono(txtTelefono.getText());
            c.setTipo(txtTipo.getText());

            dao.insertar(c);
        });

        // UPDATE
        btnUpdate.addActionListener(e -> {
            Cliente c = new Cliente();
            c.setId_cliente(Integer.parseInt(txtId.getText()));
            c.setNombre(txtNombre.getText());
            c.setDocumento(txtDocumento.getText());
            c.setCorreo(txtCorreo.getText());
            c.setTelefono(txtTelefono.getText());
            c.setTipo(txtTipo.getText());

            dao.actualizar(c);
        });

        // DELETE
        btnDelete.addActionListener(e -> {
            dao.eliminar(Integer.parseInt(txtId.getText()));
        });

        // LIST
        btnList.addActionListener(e -> {
            ArrayList<Cliente> lista = dao.listar();
            for (Cliente c : lista) {
                System.out.println(c.getId_cliente() + " - " + c.getNombre());
            }
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
}
