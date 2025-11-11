package test;

import java.math.BigDecimal;
import java.time.LocalDate;

import dao.GastoDao;
import model.Categoria;
import model.Gasto;

public class TestGastoDao {

	public static void main(String[] args) {
		GastoDao gastoDao = new GastoDao();
		Gasto gasto = new Gasto();
		Categoria categoria = new Categoria();
		categoria.setId(1);
		categoria.setNombre("Dani");
		gasto.setId(1);
		gasto.setConcepto("Cena Jueves");
		gasto.setImporte(BigDecimal.valueOf(30.0));
		gasto.setCategoria(categoria);
		gasto.setDiaSemana(4);
		gasto.setFechaAlta(LocalDate.now());
		try {
			gastoDao.insert(gasto);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}


	}

}
