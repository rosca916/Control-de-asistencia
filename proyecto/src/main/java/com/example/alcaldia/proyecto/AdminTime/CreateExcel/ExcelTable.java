package com.example.alcaldia.proyecto.AdminTime.CreateExcel;

import com.example.alcaldia.proyecto.AdminTime.clases.Asistencia;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

public class ExcelTable {

    public ByteArrayInputStream genererExcel(List<Asistencia> asis) throws IOException {

        Workbook excel = new XSSFWorkbook();

        Sheet hoja = excel.createSheet("Reporte");

        Row fila = hoja.createRow(0);
        fila.createCell(0).setCellValue("Nombre completo");
        fila.createCell(1).setCellValue("Correo Electronico");
        fila.createCell(2).setCellValue("Departamento");
        fila.createCell(3).setCellValue("rol");
        fila.createCell(4).setCellValue("Fecha y hora");

        int ini = 1;
        for (Asistencia as : asis) {
            Row row = hoja.createRow(ini++);

            row.createCell(0).setCellValue(as.getUser());
        }

        ByteArrayOutputStream out = new ByteArrayOutputStream();

        excel.write(out);
        excel.close();
        return new ByteArrayInputStream(out.toByteArray());


    }

}
