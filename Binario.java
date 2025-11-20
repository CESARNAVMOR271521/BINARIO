package parcial2;

import java.awt.EventQueue;

import javax.swing.JFrame;
import java.awt.Toolkit;
import javax.swing.JToggleButton;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.border.LineBorder;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Binario {

	private JFrame frmBinario;
	private JLabel lblBinario;
	private JToggleButton btnJ;
	private JToggleButton btnI;
	private JToggleButton btnH;
	private JToggleButton btnG;
	private JToggleButton btnF;
	private JToggleButton btnE;
	private JToggleButton btnD;
	private JToggleButton btnC;
	private JToggleButton btnB;
	private JToggleButton btnA;
	int decimal=0;
	private JToggleButton btnK;
	private JLabel lblNewLabel_5_5;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Binario window = new Binario();
					window.frmBinario.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Binario() {
		initialize();
	}

	
	private void initialize() {
		frmBinario = new JFrame();
		frmBinario.setIconImage(Toolkit.getDefaultToolkit().getImage(Binario.class.getResource("/img/descarga.png")));
		frmBinario.setTitle("Binario");
		frmBinario.setBounds(100, 100, 871, 358);
		frmBinario.setLocationRelativeTo(null);
		frmBinario.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmBinario.getContentPane().setLayout(null);
		
		lblBinario = new JLabel("0");
		lblBinario.setBorder(new LineBorder(new Color(0, 0, 0)));
		lblBinario.setHorizontalAlignment(SwingConstants.CENTER);
		lblBinario.setFont(new Font("Arial", Font.BOLD, 44));
		lblBinario.setBounds(167, 175, 525, 74);
		frmBinario.getContentPane().add(lblBinario);
		
		btnA = new JToggleButton("0");
		btnA.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(btnA.isSelected()) {
					btnA.setText("1");
					decimal+=1;
					lblBinario.setText(""+decimal);
				}else {
					btnA.setText("0");
					decimal-=1;
					lblBinario.setText(""+decimal);
				}
			}
		});
		btnA.setFont(new Font("Arial", Font.BOLD, 30));
		btnA.setBounds(779, 27, 66, 74);
		frmBinario.getContentPane().add(btnA);
		
		btnB = new JToggleButton("0");
		btnB.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(btnB.isSelected()) {
					btnB.setText("1");
					decimal+=2;
					lblBinario.setText(""+decimal);
				}else {
					btnB.setText("0");
					decimal-=2;
					lblBinario.setText(""+decimal);
				}
			}
		});
		btnB.setFont(new Font("Arial", Font.BOLD, 30));
		btnB.setBounds(704, 27, 66, 74);
		frmBinario.getContentPane().add(btnB);
		
		btnC = new JToggleButton("0");
		btnC.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(btnC.isSelected()) {
					btnC.setText("1");
					decimal+=4;
					lblBinario.setText(""+decimal);
				}else {
					btnC.setText("0");
					decimal-=4;
					lblBinario.setText(""+decimal);
				}
			}
		});
		btnC.setFont(new Font("Arial", Font.BOLD, 30));
		btnC.setBounds(628, 27, 66, 74);
		frmBinario.getContentPane().add(btnC);
		
		btnD = new JToggleButton("0");
		btnD.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(btnD.isSelected()) {
					btnD.setText("1");
					decimal+=8;
					lblBinario.setText(""+decimal);
				}else {
					btnD.setText("0");
					decimal-=8;
					lblBinario.setText(""+decimal);
				}
			}
		});
		btnD.setFont(new Font("Arial", Font.BOLD, 30));
		btnD.setBounds(552, 27, 66, 74);
		frmBinario.getContentPane().add(btnD);
		
		btnE = new JToggleButton("0");
		btnE.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(btnE.isSelected()) {
					btnE.setText("1");
					decimal+=16;
					lblBinario.setText(""+decimal);
				}else {
					btnE.setText("0");
					decimal-=16;
					lblBinario.setText(""+decimal);
				}
			}
		});
		btnE.setFont(new Font("Arial", Font.BOLD, 30));
		btnE.setBounds(476, 27, 66, 74);
		frmBinario.getContentPane().add(btnE);
		
		btnF = new JToggleButton("0");
		btnF.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(btnF.isSelected()) {
					btnF.setText("1");
					decimal+=32;
					lblBinario.setText(""+decimal);
				}else {
					btnF.setText("0");
					decimal-=32;
					lblBinario.setText(""+decimal);
				}
			}
		});
		btnF.setFont(new Font("Arial", Font.BOLD, 30));
		btnF.setBounds(400, 27, 66, 74);
		frmBinario.getContentPane().add(btnF);
		
		btnG = new JToggleButton("0");
		btnG.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(btnG.isSelected()) {
					btnG.setText("1");
					decimal+=64;
					lblBinario.setText(""+decimal);
				}else {
					btnG.setText("0");
					decimal-=64;
					lblBinario.setText(""+decimal);
				}
			}
		});
		btnG.setFont(new Font("Arial", Font.BOLD, 30));
		btnG.setBounds(324, 27, 66, 74);
		frmBinario.getContentPane().add(btnG);
		
		
		btnH = new JToggleButton("0");
		btnH.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(btnH.isSelected()) {
					btnH.setText("1");
					decimal+=128;
					lblBinario.setText(""+decimal);
				}else {
					btnH.setText("0");
					decimal-=128;
					lblBinario.setText(""+decimal);
				}
			}
		});
		btnH.setFont(new Font("Arial", Font.BOLD, 30));
		btnH.setBounds(248, 27, 66, 74);
		frmBinario.getContentPane().add(btnH);
		
		
		
		btnI = new JToggleButton("0");
		btnI.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(btnI.isSelected()) {
					btnI.setText("1");
					decimal+=512;
					lblBinario.setText(""+decimal);
				}else {
					btnI.setText("0");
					decimal-=512;
					lblBinario.setText(""+decimal);
				}
			}
		});
		btnI.setFont(new Font("Arial", Font.BOLD, 30));
		btnI.setBounds(86, 27, 66, 74);
		frmBinario.getContentPane().add(btnI);
		

		btnJ = new JToggleButton("0");
		btnJ.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(btnJ.isSelected()) {
					btnJ.setText("1");
					decimal+=1024;
					lblBinario.setText(""+decimal);
				}else {
					btnJ.setText("0");
					decimal-=1024;
					lblBinario.setText(""+decimal);
				}

				
			}
		});
		btnJ.setFont(new Font("Arial", Font.BOLD, 30));
		btnJ.setBounds(10, 27, 66, 74);
		frmBinario.getContentPane().add(btnJ);
		
		btnK = new JToggleButton("0");
		btnK.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(btnK.isSelected()) {
					btnK.setText("1");
					decimal+=256;
					lblBinario.setText(""+decimal);
				}else {
					btnK.setText("0");
					decimal-=256;
					lblBinario.setText(""+decimal);
				}
			}
		});
		btnK.setFont(new Font("Arial", Font.BOLD, 30));
		btnK.setBounds(172, 27, 66, 74);
		frmBinario.getContentPane().add(btnK);
		
		
		
		JLabel lblNewLabel = new JLabel("2");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(714, 11, 46, 14);
		frmBinario.getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("1");
		lblNewLabel_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_1.setBounds(787, 11, 46, 14);
		frmBinario.getContentPane().add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("4");
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_2.setBounds(639, 11, 46, 14);
		frmBinario.getContentPane().add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("8");
		lblNewLabel_3.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_3.setBounds(564, 11, 46, 14);
		frmBinario.getContentPane().add(lblNewLabel_3);
		
		JLabel lblNewLabel_4 = new JLabel("16");
		lblNewLabel_4.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_4.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_4.setBounds(485, 11, 46, 14);
		frmBinario.getContentPane().add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("32");
		lblNewLabel_5.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_5.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_5.setBounds(412, 11, 46, 14);
		frmBinario.getContentPane().add(lblNewLabel_5);
		
		JLabel lblNewLabel_5_1 = new JLabel("64");
		lblNewLabel_5_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_5_1.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_5_1.setBounds(336, 11, 46, 14);
		frmBinario.getContentPane().add(lblNewLabel_5_1);
		
		JLabel lblNewLabel_5_2 = new JLabel("128");
		lblNewLabel_5_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_5_2.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_5_2.setBounds(259, 11, 46, 14);
		frmBinario.getContentPane().add(lblNewLabel_5_2);
		
		JLabel lblNewLabel_5_3 = new JLabel("512");
		lblNewLabel_5_3.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_5_3.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_5_3.setBounds(100, 11, 46, 14);
		frmBinario.getContentPane().add(lblNewLabel_5_3);
		
		JLabel lblNewLabel_5_4 = new JLabel("1024");
		lblNewLabel_5_4.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_5_4.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_5_4.setBounds(20, 11, 46, 14);
		frmBinario.getContentPane().add(lblNewLabel_5_4);
		
		JLabel lblNewLabel_6 = new JLabel("Decimal");
		lblNewLabel_6.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_6.setFont(new Font("Tahoma", Font.BOLD, 30));
		lblNewLabel_6.setBounds(300, 112, 229, 52);
		frmBinario.getContentPane().add(lblNewLabel_6);
		
		
		
		lblNewLabel_5_5 = new JLabel("256");
		lblNewLabel_5_5.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_5_5.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_5_5.setBounds(186, 11, 46, 14);
		frmBinario.getContentPane().add(lblNewLabel_5_5);
	}
}