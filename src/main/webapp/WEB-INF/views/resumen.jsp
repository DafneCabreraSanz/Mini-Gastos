<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>Mini-Gastos (MVC + JDBC + PRG)</title>
  <style>
    body { font-family: system-ui, -apple-system, Segoe UI, Roboto, Arial; margin: 2rem; }
    .row { display: flex; gap: 1rem; flex-wrap: wrap; }
    label { display:block; font-weight:600; margin-bottom: .25rem;}
    input, select { padding: .5rem; }
    .card { border:1px solid #ddd; border-radius:8px; padding:1rem; margin-bottom:1rem;}
    .ok { background:#e6ffed; border:1px solid #b5e4c8; padding:.5rem .75rem; border-radius:6px; }
    .err { background:#ffecec; border:1px solid #f5b5b5; padding:.5rem .75rem; border-radius:6px; }
    table { width:100%; border-collapse: collapse;}
    th, td { border-bottom:1px solid #eee; padding:.5rem; text-align:left;}
    tfoot td { font-weight:600;}
    .grid-2 { display: grid; grid-template-columns: 1fr 1fr; gap: 1rem;}
  </style>
</head>
<body>
  <h1>Mini‑Gastos Semanales</h1>

  <c:if test="${not empty flash}">
    <c:if test="${not empty flash.error}"><div class="err">${flash.error}</div></c:if>
    <c:if test="${not empty flash.ok}"><div class="ok">${flash.ok}</div></c:if>
  </c:if>

  <div class="card">
    <h2>Añadir / Consultar</h2>
    <form method="post" action="${pageContext.request.contextPath}/gastos" accept-charset="UTF-8">
      <div class="row">
        <div>
          <label for="concepto">Concepto</label>
          <input type="text" id="concepto" name="concepto" placeholder="Supermercado..." required>
        </div>
        <div>
          <label for="importe">Importe (€)</label>
          <input type="number" step="0.01" min="0.01" id="importe" name="importe" required>
        </div>
        <div>
          <label for="categoriaId">Categoría</label>
          <select id="categoriaId" name="categoriaId" required>
            <c:forEach var="c" items="${categorias}">
              <option value="${c.id}">${c.nombre}</option>
            </c:forEach>
          </select>
        </div>
        <div>
          <label for="diaSemana">Día (1–7)</label>
          <input type="number" id="diaSemana" name="diaSemana" min="1" max="7" value="1" required>
        </div>
        <div>
          <label for="operacion">Operación</label>
          <select id="operacion" name="operacion">
            <option value="ALTA_GASTO">Alta de gasto</option>
            <option value="RESUMEN_CATEGORIA">Resumen por categoría</option>
            <option value="ANALISIS_SEMANA">Análisis semana</option>
          </select>
        </div>
      </div>
      <div style="margin-top: .75rem;">
        <button type="submit">Ejecutar</button>
      </div>
    </form>
  </div>

  <div class="grid-2">
    <div class="card">
      <h3>Gastos</h3>
      <jsp:include page="partials/_tabla.jspf"/>
    </div>
    <div class="card">
      <h3>Totales</h3>
      <p>Total semanal: <strong><fmt:formatNumber value="${totalSemanal}" type="number" minFractionDigits="2" maxFractionDigits="2"/></strong> €</p>

      <c:if test="${not empty flash.resumenCategoria}">
        <p>
          Total en <strong>${flash.resumenCategoria.categoria}</strong>:
          <strong><fmt:formatNumber value="${flash.resumenCategoria.total}" type="number" minFractionDigits="2" maxFractionDigits="2"/></strong> €
        </p>
      </c:if>

      <c:if test="${not empty flash.analisisSemana}">
        <p>Total: <fmt:formatNumber value="${flash.analisisSemana.total}" type="number" minFractionDigits="2" maxFractionDigits="2"/> €</p>
        <p>Media/día: <fmt:formatNumber value="${flash.analisisSemana.mediaDia}" type="number" minFractionDigits="2" maxFractionDigits="2"/> €</p>
        <p>Día con mayor gasto: <strong><c:out value="${flash.analisisSemana.diaMax}"/></strong></p>
      </c:if>
    </div>
  </div>
</body>
</html>
