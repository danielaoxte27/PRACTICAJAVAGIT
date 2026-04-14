import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JSpinner;
import javax.swing.JList;

public class GUI_PRACTICA extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField text_buscar;
	private JTextField text_agregar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GUI_PRACTICA frame = new GUI_PRACTICA();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public GUI_PRACTICA() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		text_buscar = new JTextField();
		text_buscar.setBounds(33, 21, 199, 19);
		contentPane.add(text_buscar);
		text_buscar.setColumns(10);
		
		JButton btn_buscar = new JButton("BUSCAR LIBRO");
		btn_buscar.setBounds(251, 20, 175, 20);
		contentPane.add(btn_buscar);
		
		text_agregar = new JTextField();
		text_agregar.setColumns(10);
		text_agregar.setBounds(33, 63, 199, 19);
		contentPane.add(text_agregar);
		
		JButton btn_buscar_1 = new JButton("AGREGAR");
		btn_buscar_1.setBounds(251, 62, 175, 20);
		contentPane.add(btn_buscar_1);
		
		JButton btn_mostrar = new JButton("MOSTRAR LIBROS");
		btn_mostrar.setBounds(124, 106, 175, 20);
		contentPane.add(btn_mostrar);
		
		JList list = new JList();
		list.setBounds(124, 136, 175, 117);
		contentPane.add(list);

	}
}
