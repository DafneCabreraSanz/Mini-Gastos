package controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import dao.CategoriaDao;
import dao.GastoDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Categoria;
import model.Gasto;
import model.Operacion;

@WebServlet(name = "GastosControlador", urlPatterns = "/gastos")
public class GastosControlador extends HttpServlet {

    private CategoriaDao categoriaDao = new CategoriaDao();
    private GastoDao gastoDao = new GastoDao();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String opStr = req.getParameter("operacion");
        Map<String, Object> flash = new HashMap<>();

        try {
            Operacion op = Operacion.valueOf(opStr);
            switch (op) {
                case ALTA_GASTO -> altaGasto(req, flash);
                case RESUMEN_CATEGORIA -> resumenCategoria(req, flash);
                case ANALISIS_SEMANA -> analisisSemana(flash);
            }
        } catch (Exception e) {
            flash.put("error", "Operación no válida o error interno: " + e.getMessage());
        }

        HttpSession session = req.getSession();
        session.setAttribute("FLASH", flash);
        resp.sendRedirect(req.getContextPath() + "/gastos");
    }

    private void altaGasto(HttpServletRequest req, Map<String, Object> flash) throws Exception {
        String concepto = nullSafe(req.getParameter("concepto"));
        String importeStr = nullSafe(req.getParameter("importe"));
        String categoriaIdStr = nullSafe(req.getParameter("categoriaId"));
        String diaSemanaStr = nullSafe(req.getParameter("diaSemana"));

        if (concepto.isBlank()) {
            flash.put("error", "El concepto no puede estar vacío.");
            return;
        }
        java.math.BigDecimal importe;
        try { importe = new java.math.BigDecimal(importeStr); }
        catch (Exception ex) { flash.put("error", "Importe inválido."); return; }
        if (importe.compareTo(java.math.BigDecimal.ZERO) <= 0) {
            flash.put("error", "El importe debe ser mayor que 0.");
            return;
        }
        int catId;
        try { catId = Integer.parseInt(categoriaIdStr); }
        catch (Exception ex) { flash.put("error", "Categoría inválida."); return; }
        Categoria cat = categoriaDao.findById(catId);
        if (cat == null) { flash.put("error", "La categoría no existe."); return; }
        int dia;
        try { dia = Integer.parseInt(diaSemanaStr); }
        catch (Exception ex) { flash.put("error", "Día de la semana inválido."); return; }
        if (dia < 1 || dia > 7) {
            flash.put("error", "El día de la semana debe estar entre 1 y 7.");
            return;
        }

        Gasto g = new Gasto();
        g.setConcepto(concepto);
        g.setImporte(importe);
        g.setCategoria(cat);
        g.setDiaSemana(dia);

        gastoDao.insert(g);
        flash.put("ok", "Gasto añadido correctamente.");
    }

    private void resumenCategoria(HttpServletRequest req, Map<String, Object> flash) throws Exception {
        String categoriaIdStr = nullSafe(req.getParameter("categoriaId"));
        int catId = Integer.parseInt(categoriaIdStr);
        Categoria cat = categoriaDao.findById(catId);
        if (cat == null) {
            flash.put("error", "Categoría no encontrada.");
            return;
        }
        java.math.BigDecimal total = gastoDao.sumByCategoria(catId);
        flash.put("resumenCategoria", Map.of("categoria", cat.getNombre(), "total", total));
        flash.put("ok", "Resumen por categoría calculado.");
    }

    private void analisisSemana(Map<String, Object> flash) throws Exception {
        java.math.BigDecimal total = gastoDao.sumAll();
        java.math.BigDecimal mediaDia = total.divide(new java.math.BigDecimal("7"), java.math.RoundingMode.HALF_UP);
        int diaMax = gastoDao.diaMayorGasto();
        flash.put("analisisSemana", Map.of("total", total, "mediaDia", mediaDia, "diaMax", diaMax));
        flash.put("ok", "Análisis semanal calculado.");
    }

    private String nullSafe(String s) { return s == null ? "" : s.trim(); }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            List<Categoria> categorias = categoriaDao.findAll();
            var gastos = gastoDao.findAll();
            var totalSemanal = gastoDao.sumAll();

            req.setAttribute("categorias", categorias);
            req.setAttribute("gastos", gastos);
            req.setAttribute("totalSemanal", totalSemanal);

            HttpSession session = req.getSession(false);
            if (session != null) {
                Object flash = session.getAttribute("FLASH");
                if (flash != null) {
                    req.setAttribute("flash", flash);
                    session.removeAttribute("FLASH");
                }
            }

            req.getRequestDispatcher("/WEB-INF/views/resumen.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
