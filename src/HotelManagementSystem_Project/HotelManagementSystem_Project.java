package HotelManagementSystem_Project;

import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

/*
=========================================
HOTEL MANAGEMENT SYSTEM (Swing+JDBC+MySQL)
=========================================

CREATE DATABASE hoteldb;
USE hoteldb;

CREATE TABLE rooms(
room_no INT PRIMARY KEY,
room_type VARCHAR(30),
price DOUBLE,
status VARCHAR(20)
);

CREATE TABLE reservations(
id INT PRIMARY KEY AUTO_INCREMENT,
guest_name VARCHAR(100),
room_no INT,
days INT,
bill DOUBLE
);

INSERT INTO rooms VALUES
(101,'Standard',500,'Available'),
(102,'Standard',500,'Available'),
(103,'Standard',500,'Available'),
(104,'Standard',500,'Available'),
(105,'Standard',500,'Available'),
(106,'Standard',500,'Available'),
(107,'Standard',500,'Available'),
(108,'Standard',500,'Available'),
(109,'Standard',500,'Available'),
(110,'Standard',500,'Available'),

(201,'Deluxe',1000,'Available'),
(202,'Deluxe',1000,'Available'),
(203,'Deluxe',1000,'Available'),
(204,'Deluxe',1000,'Available'),
(205,'Deluxe',1000,'Available'),
(206,'Deluxe',1000,'Available'),
(207,'Deluxe',1000,'Available'),
(208,'Deluxe',1000,'Available'),
(209,'Deluxe',1000,'Available'),
(210,'Deluxe',1000,'Available'),

(301,'Suite',2000,'Available'),
(302,'Suite',2000,'Available'),
(303,'Suite',2000,'Available'),
(304,'Suite',2000,'Available'),
(305,'Suite',2000,'Available'),
(306,'Suite',2000,'Available'),
(307,'Suite',2000,'Available'),
(308,'Suite',2000,'Available'),
(309,'Suite',2000,'Available'),
(310,'Suite',2000,'Available');
*/


class DBConnection{

public static Connection getConnection(){
Connection con=null;

try{
Class.forName("com.mysql.cj.jdbc.Driver");

con=DriverManager.getConnection(
"jdbc:mysql://localhost:3306/hoteldb",
"root",
"Suhas@2004"
);

}
catch(Exception e){
JOptionPane.showMessageDialog(null,e);
}

return con;
}

}


public class HotelManagementSystem_Project extends JFrame implements ActionListener{

JButton checkinBtn;
JButton ledgerBtn;
JButton checkoutBtn;
JButton roomsBtn;
JButton analyticsBtn;

HotelManagementSystem_Project(){

setTitle("Hotel Management System");

JLabel title=
new JLabel("Hotel Management System");
title.setBounds(90,30,250,30);

checkinBtn=new JButton("Check In");
ledgerBtn=new JButton("Guest Ledger");
checkoutBtn=new JButton("Check Out");
roomsBtn=new JButton("Room Status");
analyticsBtn=new JButton("Analytics");

checkinBtn.setBounds(100,80,180,35);
ledgerBtn.setBounds(100,130,180,35);
checkoutBtn.setBounds(100,180,180,35);
roomsBtn.setBounds(100,230,180,35);
analyticsBtn.setBounds(100,280,180,35);

checkinBtn.addActionListener(this);
ledgerBtn.addActionListener(this);
checkoutBtn.addActionListener(this);
roomsBtn.addActionListener(this);
analyticsBtn.addActionListener(this);

add(title);
add(checkinBtn);
add(ledgerBtn);
add(checkoutBtn);
add(roomsBtn);
add(analyticsBtn);

setSize(400,450);
setLayout(null);
setVisible(true);
setLocationRelativeTo(null);
setDefaultCloseOperation(EXIT_ON_CLOSE);
}

public void actionPerformed(ActionEvent e){

if(e.getSource()==checkinBtn)
new CheckInGuest();

if(e.getSource()==ledgerBtn)
new ViewGuests();

if(e.getSource()==checkoutBtn)
new CheckOutGuest();

if(e.getSource()==roomsBtn)
new ViewRooms();

if(e.getSource()==analyticsBtn)
new Analytics();

}

public static void main(String[] args){
new HotelManagementSystem_Project();
}

}


class CheckInGuest extends JFrame implements ActionListener{

JTextField nameField;
JTextField daysField;
JComboBox typeBox;
JButton saveBtn;

CheckInGuest(){

setTitle("Guest Check In");

JLabel l1=new JLabel("Guest Name");
JLabel l2=new JLabel("Room Type");
JLabel l3=new JLabel("Days");

nameField=new JTextField();
daysField=new JTextField();

typeBox=
new JComboBox(
new String[]{
"Standard",
"Deluxe",
"Suite"
});

saveBtn=new JButton("Check In");

l1.setBounds(50,50,100,30);
nameField.setBounds(150,50,150,30);

l2.setBounds(50,110,100,30);
typeBox.setBounds(150,110,150,30);

l3.setBounds(50,170,100,30);
daysField.setBounds(150,170,150,30);

saveBtn.setBounds(120,250,120,40);
saveBtn.addActionListener(this);

add(l1); add(nameField);
add(l2); add(typeBox);
add(l3); add(daysField);
add(saveBtn);

setSize(400,380);
setLayout(null);
setVisible(true);
setLocationRelativeTo(null);
}

public void actionPerformed(ActionEvent e){

try{
Connection con=DBConnection.getConnection();

String type=typeBox.getSelectedItem().toString();

PreparedStatement find=
con.prepareStatement(
"select room_no,price from rooms where room_type=? and status='Available' limit 1"
);

find.setString(1,type);
ResultSet rs=find.executeQuery();

if(!rs.next()){
JOptionPane.showMessageDialog(this,"No Rooms Available");
return;
}

int room=rs.getInt(1);
double price=rs.getDouble(2);

int days=
Integer.parseInt(
daysField.getText()
);

double bill=price*days;

PreparedStatement ps=
con.prepareStatement(
"insert into reservations(guest_name,room_no,days,bill) values(?,?,?,?)"
);

ps.setString(1,nameField.getText());
ps.setInt(2,room);
ps.setInt(3,days);
ps.setDouble(4,bill);
ps.executeUpdate();

PreparedStatement update=
con.prepareStatement(
"update rooms set status='Occupied' where room_no=?"
);

update.setInt(1,room);
update.executeUpdate();

JOptionPane.showMessageDialog(
this,
"Room Allocated: "+room+
"\nBill: "+bill
);

con.close();

}
catch(Exception ex){
JOptionPane.showMessageDialog(this,ex);
}
}
}


class ViewGuests extends JFrame{

JTextArea area;

ViewGuests(){
setTitle("Guest Ledger");

area=new JTextArea();
area.setEditable(false);

JScrollPane sp=
new JScrollPane(area);
sp.setBounds(20,20,500,320);

add(sp);
loadGuests();

setSize(560,420);
setLayout(null);
setVisible(true);
setLocationRelativeTo(null);
}

void loadGuests(){

try{
Connection con=DBConnection.getConnection();
Statement st=con.createStatement();

ResultSet rs=
st.executeQuery(
"select * from reservations"
);

area.append(
"ID\tGuest\tRoom\tDays\tBill\n"
);

while(rs.next()){
area.append(
rs.getInt(1)+"\t"+
rs.getString(2)+"\t"+
rs.getInt(3)+"\t"+
rs.getInt(4)+"\t"+
rs.getDouble(5)+"\n"
);
}

con.close();

}
catch(Exception e){
JOptionPane.showMessageDialog(this,e);
}

}

}


class CheckOutGuest extends JFrame implements ActionListener{

JTextField roomField;
JButton checkoutBtn;

CheckOutGuest(){

setTitle("Check Out");

JLabel l1=new JLabel("Room No");
roomField=new JTextField();
checkoutBtn=new JButton("Check Out");

l1.setBounds(50,70,100,30);
roomField.setBounds(150,70,150,30);

checkoutBtn.setBounds(120,170,120,40);
checkoutBtn.addActionListener(this);

add(l1);
add(roomField);
add(checkoutBtn);

setSize(400,300);
setLayout(null);
setVisible(true);
setLocationRelativeTo(null);
}

public void actionPerformed(ActionEvent e){

try{
Connection con=DBConnection.getConnection();

PreparedStatement p=
con.prepareStatement(
"delete from reservations where room_no=?"
);

p.setInt(1,
Integer.parseInt(
roomField.getText()));

int result=p.executeUpdate();

PreparedStatement p2=
con.prepareStatement(
"update rooms set status='Available' where room_no=?"
);

p2.setInt(1,
Integer.parseInt(
roomField.getText()));

p2.executeUpdate();

JOptionPane.showMessageDialog(
this,
result+" Guest Checked Out"
);

con.close();

}
catch(Exception ex){
JOptionPane.showMessageDialog(this,ex);
}

}

}


class ViewRooms extends JFrame{

JTextArea area;

ViewRooms(){

setTitle("Room Status");

area=new JTextArea();

JScrollPane sp=
new JScrollPane(area);
sp.setBounds(20,20,450,320);

add(sp);
loadRooms();

setSize(520,420);
setLayout(null);
setVisible(true);
setLocationRelativeTo(null);
}

void loadRooms(){

try{
Connection con=DBConnection.getConnection();
Statement st=con.createStatement();

ResultSet rs=
st.executeQuery(
"select * from rooms"
);

while(rs.next()){
area.append(
"Room: "+rs.getInt(1)+
"   Type: "+rs.getString(2)+
"   Price: "+rs.getDouble(3)+
"   Status: "+rs.getString(4)+
"\n"
);
}

con.close();

}
catch(Exception e){
JOptionPane.showMessageDialog(this,e);
}

}

}


class Analytics extends JFrame{

Analytics(){

setTitle("Analytics");

JTextArea area=new JTextArea();
area.setBounds(30,30,300,180);
add(area);

try{
Connection con=DBConnection.getConnection();
Statement st=con.createStatement();

ResultSet rs=
st.executeQuery(
"select sum(bill) from reservations"
);

if(rs.next()){
area.append(
"Total Revenue : "+
rs.getDouble(1)
);
}

con.close();
}
catch(Exception e){
area.setText(e.toString());
}

setSize(400,300);
setLayout(null);
setVisible(true);
setLocationRelativeTo(null);
}
}