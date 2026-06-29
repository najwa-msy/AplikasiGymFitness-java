/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import config.Koneksi;
import model.Membership;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;

/**
 *
 * @author acer3
 */
public class MembershipDAO {
    
    Connection conn;

    public MembershipDAO() {
        conn = Koneksi.getConnection();
    }

    public void insert(Membership m) {

        try {

            String sql =
            "INSERT INTO membership(nama,paket,tanggal_mulai,tanggal_berakhir) VALUES (?,?,?,?)";

            PreparedStatement pst =
                    conn.prepareStatement(sql);

            pst.setString(1, m.getNama());
            pst.setString(2, m.getPaket());
            pst.setString(3, m.getTanggalMulai());
            pst.setString(4, m.getTanggalBerakhir());

            int hasil = pst.executeUpdate();

            System.out.println(
                    "Data berhasil disimpan = " + hasil
            );

        } catch(Exception e) {

            e.printStackTrace();

        }
    }
   public ArrayList<Membership> getAll() {
       System.out.println("getAll dijalankan");
       
       ArrayList<Membership> list =   
               new ArrayList<>();
       
       try {
           String sql =
                   "SELECT * FROM membership";
           PreparedStatement pst =
                   conn.prepareStatement(sql);
           ResultSet rs =
                   pst.executeQuery();
           while(rs.next()) {
                System.out.println(rs.getString("nama"));
               Membership m =
                       new Membership();
               m.setNoMembership(
                    rs.getInt("no_membership")
               );
               m.setNama(
                     rs.getString("nama")
               );
               m.setPaket(
                     rs.getString("paket")
               );
               m.setTanggalMulai(
                     rs.getString("tanggal_mulai")
               );
               m.setTanggalBerakhir(
                     rs.getString("tanggal_berakhir")
               );
               list.add(m);
           }
       } catch(Exception e) {
           e.printStackTrace();
       }
       return list;
               }
   public void update(Membership m){

    try{

        String sql="UPDATE membership SET nama=?, paket=?, tanggal_mulai=?, tanggal_berakhir=? WHERE no_membership=?";

        PreparedStatement pst=conn.prepareStatement(sql);

        pst.setString(1,m.getNama());
        pst.setString(2,m.getPaket());
        pst.setString(3,m.getTanggalMulai());
        pst.setString(4,m.getTanggalBerakhir());
        pst.setInt(5,m.getNoMembership());

        pst.executeUpdate();

    }catch(Exception e){
        e.printStackTrace();
    }

}
   public void delete(int id){

    try{

        String sql="DELETE FROM membership WHERE no_membership=?";

        PreparedStatement pst=conn.prepareStatement(sql);

        pst.setInt(1,id);

        pst.executeUpdate();

    }catch(Exception e){
        e.printStackTrace();
    }

}

    public ArrayList<Membership> cari(String text) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
