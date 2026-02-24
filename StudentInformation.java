
package Bca3rdsemjava;

import javax.swing.*;
public class StudentInformation {
    StudentInformation()
    {
        JFrame f=new JFrame("Student Information");
    JLabel lblRollno=new JLabel("Rollno");
    lblRollno.setBounds(10,20,200,20);
    f.add(lblRollno);
    
    JTextField txtRollno=new JTextField();
    txtRollno.setBounds(100,20,200,20);
    f.add(txtRollno);
    
    JLabel lblName=new JLabel("Name");
    lblName.setBounds(10,50,200,20);
    f.add(lblName);
    
    JTextField txtName=new JTextField();
    txtName.setBounds(100,50,200,20);
    f.add(txtName);
    
    JLabel lblAddress=new JLabel("Address");
    lblAddress.setBounds(10,80,200,20);
    f.add(lblAddress);
    
    JTextArea txtAddress=new JTextArea();
    txtAddress.setBounds(100,80,200,30);
    f.add(txtAddress);
    
    JLabel lblSubjects=new JLabel("Subjects");
    lblSubjects.setBounds(10,120,200,20);
    f.add(lblSubjects);
    
    JCheckBox chJava=new JCheckBox("OOP IN JAVA");
    chJava.setBounds(100,120,200,20);
    f.add(chJava);
    
    JCheckBox chSAD=new JCheckBox("System Analysis and Design");
    chSAD.setBounds(100, 150, 200, 20);
    f.add(chSAD);
    chSAD.setSelected(true);
    
     JCheckBox chPS=new JCheckBox("Probabilty and Statistics");
    chPS.setBounds(100, 180, 200, 20);
    f.add(chPS);
    
    JCheckBox chDSA=new JCheckBox("Data Structure and algorithms");
    chDSA.setBounds(100,210,200,20);
    f.add(chDSA);
  
    JCheckBox chWT=new JCheckBox("Web technology");
    chWT.setBounds(100,240,200,20);
    f.add(chWT);
    
    JLabel lblProgram=new JLabel("Program");
    lblProgram.setBounds(10,270,200,20);
    f.add(lblProgram);
    
    String program[]={"BCA","CSIT","BIT","BICTE"};
    JComboBox cmbProgram=new JComboBox(program);
    cmbProgram.setBounds(100,270,200,20);
    f.add(cmbProgram);
    
    JLabel lblGender=new  JLabel("Gender");
    lblGender.setBounds(10,300,200,20);
    f.add(lblGender);
    
    JRadioButton btnMale=new JRadioButton("Male");
    btnMale.setBounds(100, 300, 70, 20);
    f.add(btnMale);
    btnMale.setSelected(true);
    
     JRadioButton btnFemale=new JRadioButton("Female");
    btnFemale.setBounds(180, 300, 100, 20);
    f.add(btnFemale);
    
    ButtonGroup btnGender=new ButtonGroup();
    btnGender.add(btnMale);
    btnGender.add(btnFemale);
    
    JLabel lblHobby=new JLabel("Hobby");
    lblHobby.setBounds(10,330,200,20);
    f.add(lblHobby);
    
    DefaultListModel d=new DefaultListModel();
    d.addElement("Football");
    d.addElement("cricket");
    d.addElement("Volleyball");
    d.addElement("Basketball");
    JList listHobby=new JList(d);
    listHobby.setBounds(100,330,200,70);
    f.add(listHobby);
    
    JButton btnSubmit=new JButton("Submit");
    btnSubmit.setBounds(40,420,80,20);
    f.add(btnSubmit);
    
    JButton btnCancel=new JButton("Cancel");
    btnCancel.setBounds(130,420,80,20);
    f.add(btnCancel);
    
    
    f.setSize(500,600);
    f.setLayout(null);
    f.setVisible(true);
    f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
   
    }
    public static void main(String args[]){
        new StudentInformation();
    }
}
