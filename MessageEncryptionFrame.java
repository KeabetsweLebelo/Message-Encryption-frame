package za.ac.tut.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.io.*;
import javax.swing.*;
import javax.swing.border.BevelBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import za.ac.tut.ui.Encryption.Encryption;

public class MessageEncryptionFrame extends JFrame {

    private JPanel headingPnl;
    private JPanel orgMessagesPnl;
    private JPanel encMessagesPnl;
    private JPanel combinedMessagesPnl;
    private JPanel mainPnl;
    
    private JScrollPane scrollableTxtArea;
    private JScrollPane encscrollableTxtArea;
    
    private JLabel headingLbl;
    
    private JTextArea orgMsgtxtArea;
    private JTextArea encryptedMsgtxtArea;
    
    private JMenuBar menuBar;
    private JMenu  fileMenu;
    private JMenuItem openFileMenuItm;
    private JMenuItem encryptMenuItm;
    private JMenuItem saveMsgMenuItm;
    private JMenuItem clearMenuItm;
    private JMenuItem exitMenuItm;

    public MessageEncryptionFrame() {
        setTitle("Secure Messages");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JFrame.setDefaultLookAndFeelDecorated(true);
        
        menuBar =new  JMenuBar();
        fileMenu= new JMenu("File");
        
        openFileMenuItm=new JMenuItem("Open file..");
        encryptMenuItm=new JMenuItem("Encrypt message..");
        saveMsgMenuItm=new JMenuItem("Save encrypted message..");
        clearMenuItm=new JMenuItem("Clear");
        exitMenuItm=new JMenuItem("Exit");
        
        fileMenu.add(openFileMenuItm);
        fileMenu.add(encryptMenuItm);
        fileMenu.add(saveMsgMenuItm);
        fileMenu.addSeparator();
        fileMenu.add(clearMenuItm);
        fileMenu.add(exitMenuItm);
        
        menuBar.add(fileMenu);
        
        headingPnl=new JPanel(new FlowLayout(FlowLayout.CENTER));
        
        orgMessagesPnl=new JPanel(new FlowLayout(FlowLayout.LEFT));
        orgMessagesPnl.setBorder(new TitledBorder(new LineBorder(Color.BLACK,1),"Plain message"));
        encMessagesPnl=new JPanel(new FlowLayout(FlowLayout.RIGHT));
        encMessagesPnl.setBorder(new TitledBorder(new LineBorder(Color.BLACK,1),"Encrypted message"));
        mainPnl=new JPanel(new BorderLayout());
        
        headingLbl=new JLabel("Message Encryptor");
        headingLbl.setFont(new Font(Font.SANS_SERIF,Font.BOLD +Font.ITALIC,21));
        headingLbl.setBorder(new BevelBorder(BevelBorder.RAISED));
        headingLbl.setForeground(Color.BLUE);
        
        orgMsgtxtArea=new JTextArea(15,20);
        orgMsgtxtArea.setEditable(false);
        
        encryptedMsgtxtArea=new JTextArea(15,20);
        encryptedMsgtxtArea.setEditable(false);
        
        scrollableTxtArea=new JScrollPane(orgMsgtxtArea,JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        encscrollableTxtArea=new JScrollPane(encryptedMsgtxtArea,JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        
        combinedMessagesPnl=new JPanel(new java.awt.GridLayout(1,2,10,0));
         
        headingPnl.add(headingLbl);
        orgMessagesPnl.add(scrollableTxtArea);
        encMessagesPnl.add(encscrollableTxtArea);
        
        combinedMessagesPnl.add(orgMessagesPnl);
        combinedMessagesPnl.add(encMessagesPnl);
       
        mainPnl.add(headingPnl,BorderLayout.NORTH);
        mainPnl.add(combinedMessagesPnl,BorderLayout.CENTER);
        
        add(mainPnl);
        setJMenuBar(menuBar);
        pack();
        setVisible(true);
        setResizable(false);

        openFileMenuItm.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openFile();
            }
        });

        encryptMenuItm.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                encryptMessage();
            }
        });

        saveMsgMenuItm.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveFile();
            }
        });

        clearMenuItm.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearMessages();
            }
        });

        exitMenuItm.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
    }

    private void openFile() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(this);
        if(result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try(BufferedReader br = new BufferedReader(new FileReader(file))) {
                orgMsgtxtArea.setText("");
                String line;
                while((line = br.readLine()) != null) {
                    orgMsgtxtArea.append(line + "\n");
                }
            } catch(IOException ex) {
                JOptionPane.showMessageDialog(this,"Error reading file: " + ex.getMessage());
            }
        }
    }

    private void encryptMessage() {
        String plain = orgMsgtxtArea.getText();
        if(plain.isEmpty()) {
            JOptionPane.showMessageDialog(this,"No plain message to encrypt!");
            return;
        }
        String encrypted = Encryption.encrypt(plain);
        encryptedMsgtxtArea.setText(encrypted);
    }

    private void saveFile() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showSaveDialog(this);
        if(result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try(PrintWriter pw = new PrintWriter(new FileWriter(file))) {
                pw.write(encryptedMsgtxtArea.getText());
            } catch(IOException ex) {
                JOptionPane.showMessageDialog(this,"Error saving file: " + ex.getMessage());
            }
        }
    }

    private void clearMessages() {
        orgMsgtxtArea.setText("");
        encryptedMsgtxtArea.setText("");
    }
}
