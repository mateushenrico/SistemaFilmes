package dao;

import conexao.Conexao;
import model.Filme;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;

import javax.swing.JOptionPane;

public class FilmeDAO {

    public void cadastrar(Filme filme) {

        String sql =
        "INSERT INTO filmes(nome, categoria, datalancamento) VALUES(?,?,?)";

        try {

            Connection con = Conexao.conectar();

            PreparedStatement pst =
            con.prepareStatement(sql);

            pst.setString(1, filme.getTitulo());
            pst.setString(2, filme.getCategoria());
            pst.setInt(3, filme.getAno());

            pst.execute();

            JOptionPane.showMessageDialog(null,
                    "Filme cadastrado com sucesso!");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    "Não foi possível inserir os dados!\n"
                    + e.getMessage());
        }
    }

    public ArrayList<Filme> listar() {

        ArrayList<Filme> lista = new ArrayList<>();

        String sql = "SELECT * FROM filmes";

        try {

            Connection con = Conexao.conectar();

            PreparedStatement pst =
            con.prepareStatement(sql);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                Filme f = new Filme();

                f.setId(rs.getInt("id"));
                f.setTitulo(rs.getString("nome"));
                f.setCategoria(rs.getString("categoria"));
                f.setAno(rs.getInt("datalancamento"));

                lista.add(f);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    "Erro ao listar filmes!\n"
                    + e.getMessage());
        }

        return lista;
    }

    /**
     * Método responsável por atualizar filmes.
     */
    public void atualizar(Filme filme) {

        String sql =
        "UPDATE filmes SET nome=?, categoria=?, datalancamento=? WHERE id=?";

        try {

            Connection con = Conexao.conectar();

            PreparedStatement pst =
            con.prepareStatement(sql);

            pst.setString(1, filme.getTitulo());
            pst.setString(2, filme.getCategoria());
            pst.setInt(3, filme.getAno());
            pst.setInt(4, filme.getId());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(null,
                    "Filme atualizado com sucesso!");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    "Não foi possível atualizar os dados!\n"
                    + e.getMessage());
        }
    }

    public void excluir(int id) {

        String sql = "DELETE FROM filmes WHERE id=?";

        try {

            Connection con = Conexao.conectar();

            PreparedStatement pst =
            con.prepareStatement(sql);

            pst.setInt(1, id);

            pst.execute();

            JOptionPane.showMessageDialog(null,
                    "Filme excluído com sucesso!");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    "Não foi possível excluir!\n"
                    + e.getMessage());
        }
    }
}