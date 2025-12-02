import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Seance_CRUD {
    public void ajouterSeance(Seance s){
        String sql="INSERT INTO Seance (horaire,salle,capacite_max,id_film) VALUES(?,?,?,?)";
        try(Connection conn=DBConnetion.getConnetion();
            PreparedStatement ps=conn.prepareStatement(sql))
        {
            ps.setInt(1,s.getHorraire());
            ps.setString(2,s.getSalle());
            ps.setDouble(3,s.getCapacite_max());
            ps.setInt(4,s.getFilm());
            ps.executeUpdate();
            System.out.println("seance ajoute avec succes");
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
    }
public Seance afficherseanceparID(int id){
        String sql="SELECT* FROM seance where id=?";
        Seance s=null;
        try (Connection conn=DBConnetion.getConnetion();
            PreparedStatement ps=conn.prepareStatement(sql);
        )
        {
            ps.setInt(1,id);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                s=new Seance(
                        rs.getInt("id"),
                        rs.getInt("horaire"),
                        rs.getString("salle"),
                        rs.getDouble("capacite_max"),
                        rs.getInt("id_film")
                );
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return s;
}
public List<Seance> afficher_tous_les_seance(){
        String sql="SELECT* FROM SEANCE";
        List<Seance> list=new ArrayList<>();
        try (
              Connection conn=DBConnetion.getConnetion();
              Statement st= conn.createStatement();
              ResultSet rs=st.executeQuery(sql);
                )
        {while (rs.next()){
            list.add(new Seance(
                    rs.getInt("id"),
                    rs.getInt("horaire"),
                    rs.getString("salle"),
                    rs.getDouble("capacite_max"),
                    rs.getInt("id_film")
                    )
            );
        }

        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return  list;
}

public void modifierseance(Seance s){
        String sql="UPDATE seance SET horaire=?,salle=?,capacite_max=?,id_film=? WHERE id=?";
        try (
                Connection conn=DBConnetion.getConnetion();
                PreparedStatement ps= conn.prepareStatement(sql);
                ){
            ps.setInt(1,s.getHorraire());
            ps.setString(2,s.getSalle());
            ps.setDouble(3,s.getCapacite_max());
            ps.setInt(4,s.getFilm());
            ps.setInt(5,s.getId());
            ps.executeUpdate();
            System.out.println("Séance modifiée !");

        }
        catch (SQLException e) {
            e.printStackTrace();
        }
}
public  void suprimmerseance(int id){
        String sql="DELETE FROM SEANCE WHERE id=?";
        try (
             Connection conn=DBConnetion.getConnetion();
             PreparedStatement ps=conn.prepareStatement(sql)){
            ps.setInt(1,id);
            ps.executeUpdate();
            System.out.println("seance supprimé");
        }
        catch (SQLException e) {
            e.printStackTrace();
        }

}




}
