package test;

import java.util.ArrayList;
import java.util.List;

import dao.CategoriaDao;
import model.Categoria;

public class TestCategoriaDao {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Categoria categoria = new Categoria();
		CategoriaDao categoriaDao= new CategoriaDao();
		List<Categoria> listaCategorias= new ArrayList();
		try {
			listaCategorias=categoriaDao.findAll();
			categoria=categoriaDao.findById(1);
			System.out.println(listaCategorias.toString());
			System.out.println(categoria);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
