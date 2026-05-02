package com.example.alcaldia.proyecto.AdminTime.CreateExcel;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class ExcelTable {

    public static ByteArrayInputStream genererExcel(List<Map<String,Object>> asis) throws IOException {

        Workbook excel = new XSSFWorkbook();

        Sheet hoja = excel.createSheet("Reporte");

        Row fila = hoja.createRow(0);
        fila.createCell(0).setCellValue("idUsuario");
        fila.createCell(1).setCellValue("Nombre completo");
        fila.createCell(2).setCellValue("Correo Electronico");
        fila.createCell(3).setCellValue("Departamento");
        fila.createCell(4).setCellValue("rol");
        fila.createCell(5).setCellValue("Fecha y hora");

        int ini = 1;
        for (Map<String, Object> lis: asis) {
            Row row = hoja.createRow(ini++);

            row.createCell(0).setCellValue(
                    lis.get("idUsuario") != null ? lis.get("idUsuario").toString() : ""
            );
            row.createCell(1).setCellValue(
                    lis.get("nombreCompleto") != null ? lis.get("nombreCompleto").toString() : ""
            );
            row.createCell(2).setCellValue(
                    lis.get("CorreoElectronico") != null ? lis.get("CorreoElectronico").toString() : ""
            );
            row.createCell(3).setCellValue(
                    lis.get("nombreDepar") != null ? lis.get("nombreDepar").toString() : ""
            );
            row.createCell(4).setCellValue(
                    lis.get("nombreRol") != null ? lis.get("nombreRol").toString() : ""
            );
            row.createCell(5).setCellValue(
                    lis.get("fecha_hora") != null ? lis.get("fecha_hora").toString() : ""
            );
        }

        ByteArrayOutputStream out = new ByteArrayOutputStream();

        excel.write(out);
        excel.close();
        return new ByteArrayInputStream(out.toByteArray());


    }

}
