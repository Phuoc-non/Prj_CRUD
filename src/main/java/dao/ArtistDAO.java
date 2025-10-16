/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import db.DBContext;
import java.lang.reflect.Parameter;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Artist;

/**
 *
 * @author Asus
 */
public class ArtistDAO extends DBContext {
    //CRUD

    //LIst
    public List<Artist> getAll() { 
        //Cau truy van lay tat ca doi tuong trong db
        List<Artist> list = new ArrayList<>();
        try {

            String query = "SELECT * FROM Artist";
            PreparedStatement stament = this.getConnection().prepareStatement(query);//tại sao lại this. nhỉ
            ResultSet rs = stament.executeQuery();

            while (rs.next()) {
                //co 2 cach lay data
                int id = rs.getInt("ArtistId");//1.Column label
                String name = rs.getString(2);//2.Column index
                Artist artist = new Artist(id, name);
                list.add(artist);
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(Artist.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return list;
    }
    public int create(Artist artist){
        try {
            String query = "insert into Artist (Artistid, name) \n"
                    +"values (?,?)";
            //Dùng Values (?,?) để tránh SQL injection, hồi học ô Hoàng có chỉ đó, + dồn chuỗi dễ bị khai thác data hoặc bị phá
            PreparedStatement statement = this.getConnection().prepareStatement(query);
            //2 câu này sẽ thay thế ?, thành tham số đầu vào.
            statement.setInt(1,artist.getId());
            statement.setString(2,artist.getName());
            
            return statement.executeUpdate();
        } catch (SQLException ex) {
            System.getLogger(ArtistDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            
            return 0;
        }
    }
    public Artist getByID(int id){
        //Artist artist=new Artist(id, "name");
        Artist artist=null;
        try {
            String query="select * from Artist where ArtistId = ?";
            PreparedStatement statement = this.getConnection().prepareStatement(query);   
            statement.setInt(1, id);
            
            //thuc hien cau truy van neu co object thi tra ve, ko co the tra ve null
            ResultSet rs=statement.executeQuery();
            if(rs.next()){
                String name= rs.getString("name");
                artist = new Artist(id, name);
            }
            
        } catch (SQLException ex) {
            System.getLogger(ArtistDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return artist;
    }
    public int update(Artist artist){
        try {
            String query="Update Artist "
                    + "set Name= ?"
                    + "where Artistid = ?";
            PreparedStatement statement = this.getConnection().prepareStatement(query);
            statement.setString(1 ,artist.getName());
            statement.setInt(2, artist.getId());
                       
            return statement.executeUpdate();
        } catch (SQLException ex) {
            System.getLogger(ArtistDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return 0;
        }

    }
    public int delete(Artist artist){
        try {
            String query="delete from Artist where ArtistId = ? ";
                    
            PreparedStatement statement = this.getConnection().prepareStatement(query);           
            statement.setInt(1, artist.getId());
                       
            return statement.executeUpdate();
        } catch (SQLException ex) {
            System.getLogger(ArtistDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return 0;
        }

    }
}
