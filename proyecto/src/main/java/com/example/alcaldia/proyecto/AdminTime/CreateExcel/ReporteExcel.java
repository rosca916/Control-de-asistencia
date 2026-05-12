package com.example.alcaldia.proyecto.AdminTime.CreateExcel;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class ReporteExcel {

 public static ByteArrayInputStream generadorDeReporte(List<Map<String, Object>> consulta) throws IOException {

  String ruta = "C://Users//IF503//OneDrive//Documentos//carrera//semestre 4//pasantias//Proyecto de programacion//proyecto pasantias//Plantilla_de_reporte.xlsx";
  FileInputStream archivo = new FileInputStream(ruta);
  Workbook document = new XSSFWorkbook(archivo);
  Sheet hoja = document.getSheet("estado");

  Row filaReferencia = hoja.getRow(1);
  CellStyle estiloBase = (filaReferencia != null && filaReferencia.getCell(0) != null)
          ? filaReferencia.getCell(0).getCellStyle()
          : document.createCellStyle();

  CellStyle estiloVerde = document.createCellStyle();
  estiloVerde.cloneStyleFrom(estiloBase);
  estiloVerde.setFillForegroundColor(IndexedColors.GREEN.getIndex());
  estiloVerde.setFillPattern(FillPatternType.SOLID_FOREGROUND);

  CellStyle estiloRojo = document.createCellStyle();
  estiloRojo.cloneStyleFrom(estiloBase);
  estiloRojo.setFillForegroundColor(IndexedColors.RED.getIndex());
  estiloRojo.setFillPattern(FillPatternType.SOLID_FOREGROUND);

  int ini = 1;
  for (Map<String, Object> lis : consulta) {
   Row row = hoja.getRow(ini);
   if (row == null) {
    row = hoja.createRow(ini);
   }
   ini++;

   String estado = lis.get("estado") != null ? lis.get("estado").toString() : "";

   insertarDato(row, 0, lis.get("idUsuario"), estiloBase);
   insertarDato(row, 1, lis.get("nombreCompleto"), estiloBase);
   insertarDato(row, 2, lis.get("CorreoElectronico"), estiloBase);
   insertarDato(row, 3, lis.get("nombreDepar"), estiloBase);
   insertarDato(row, 4, lis.get("nombreRol"), estiloBase);
   insertarDato(row, 5, lis.get("fecha_hora"), estiloBase);

   Cell celdaEstado = row.getCell(6);
   if (celdaEstado == null) celdaEstado = row.createCell(6);
   celdaEstado.setCellValue(estado);

   if ("A tiempo".equalsIgnoreCase(estado)) {
    celdaEstado.setCellStyle(estiloVerde);
   } else if ("Tarde".equalsIgnoreCase(estado)) {
    celdaEstado.setCellStyle(estiloRojo);
   } else {
    celdaEstado.setCellStyle(estiloBase);
   }
  }

  document.setForceFormulaRecalculation(true);
  ByteArrayOutputStream out = new ByteArrayOutputStream();
  document.write(out);

  document.close();
  archivo.close();

  return new ByteArrayInputStream(out.toByteArray());
 }

 private static void insertarDato(Row row, int col, Object valor, CellStyle estilo) {
  Cell cell = row.getCell(col);
  if (cell == null) cell = row.createCell(col);
  cell.setCellValue(valor != null ? valor.toString() : "");
  cell.setCellStyle(estilo);
 }
}