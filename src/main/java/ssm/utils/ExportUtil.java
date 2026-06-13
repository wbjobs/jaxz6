package ssm.utils;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.util.Date;
import java.util.List;

/**
 * Excel 导出工具，与 {@link CommonsUtils} 同包。
 *
 * <p>使用 POI 的 {@link SXSSFWorkbook} 流式写出 .xlsx：内存中只保留
 * {@link #ROW_ACCESS_WINDOW} 行，超出的行会被自动刷写到临时文件，因此即使
 * 数据量很大也不会把内存撑爆（即“分批写”）。写完后通过
 * {@link SXSSFWorkbook#dispose()} 清理临时文件。</p>
 *
 * <p>数据直接写到 {@link HttpServletResponse} 的输出流，浏览器以附件形式下载。</p>
 */
public class ExportUtil {

    /** xlsx 的 MIME 类型 */
    private static final String XLSX_CONTENT_TYPE =
            "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";

    /** 内存中保留的行数，其余刷到磁盘临时文件 */
    private static final int ROW_ACCESS_WINDOW = 100;

    /** 默认列宽（字符数 * 256） */
    private static final int DEFAULT_COLUMN_WIDTH = 20 * 256;

    /**
     * 把一行实体转换成一行单元格的值。
     * 单元格值支持：String / Number / Date / Boolean / null（其余按 toString 处理）。
     */
    public interface RowMapper<T> {
        Object[] toRow(T item);
    }

    private ExportUtil() {
    }

    /**
     * 把数据列表导出为 xlsx 并写到响应流。
     *
     * @param response  HTTP 响应
     * @param fileName  下载文件名（含 .xlsx 后缀，可含中文）
     * @param sheetName sheet 名称
     * @param headers   表头
     * @param dataList  数据列表（已按筛选条件查询好的结果）
     * @param rowMapper 把每条数据映射为一行单元格的值
     */
    public static <T> void export(HttpServletResponse response,
                                  String fileName,
                                  String sheetName,
                                  String[] headers,
                                  List<T> dataList,
                                  RowMapper<T> rowMapper) throws IOException {
        // SXSSFWorkbook：流式写出，只在内存保留 ROW_ACCESS_WINDOW 行
        SXSSFWorkbook workbook = new SXSSFWorkbook(ROW_ACCESS_WINDOW);
        OutputStream out = null;
        try {
            Sheet sheet = workbook.createSheet(sheetName);

            CellStyle headerStyle = buildHeaderStyle(workbook);
            CellStyle dateStyle = buildDateStyle(workbook);

            // 表头
            Row headerRow = sheet.createRow(0);
            for (int c = 0; c < headers.length; c++) {
                Cell cell = headerRow.createCell(c);
                cell.setCellValue(headers[c]);
                cell.setCellStyle(headerStyle);
                sheet.setColumnWidth(c, DEFAULT_COLUMN_WIDTH);
            }

            // 数据行：逐行写入，超过窗口大小的行由 SXSSF 自动刷到磁盘
            if (dataList != null) {
                int rowNum = 1;
                for (T item : dataList) {
                    Row row = sheet.createRow(rowNum++);
                    Object[] values = rowMapper.toRow(item);
                    for (int c = 0; c < values.length; c++) {
                        writeCell(row.createCell(c), values[c], dateStyle);
                    }
                }
            }

            prepareResponse(response, fileName);
            out = response.getOutputStream();
            workbook.write(out);
            out.flush();
        } finally {
            // 清理 SXSSF 产生的磁盘临时文件
            workbook.dispose();
            if (out != null) {
                out.close();
            }
        }
    }

    private static void prepareResponse(HttpServletResponse response, String fileName) throws IOException {
        response.reset();
        response.setContentType(XLSX_CONTENT_TYPE);
        response.setCharacterEncoding("UTF-8");
        // 对文件名做 UTF-8 编码，兼容中文；同时给出 filename 与 filename* 两种形式
        String encoded = URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-Disposition",
                "attachment;filename=\"" + encoded + "\";filename*=UTF-8''" + encoded);
    }

    private static void writeCell(Cell cell, Object value, CellStyle dateStyle) {
        if (value == null) {
            return;
        }
        if (value instanceof Number) {
            cell.setCellValue(((Number) value).doubleValue());
        } else if (value instanceof Date) {
            cell.setCellValue((Date) value);
            cell.setCellStyle(dateStyle);
        } else if (value instanceof Boolean) {
            cell.setCellValue((Boolean) value);
        } else {
            cell.setCellValue(String.valueOf(value));
        }
    }

    private static CellStyle buildHeaderStyle(SXSSFWorkbook workbook) {
        Font font = workbook.createFont();
        font.setBold(true);
        CellStyle style = workbook.createCellStyle();
        style.setFont(font);
        return style;
    }

    private static CellStyle buildDateStyle(SXSSFWorkbook workbook) {
        CellStyle style = workbook.createCellStyle();
        style.setDataFormat(workbook.getCreationHelper()
                .createDataFormat().getFormat("yyyy-MM-dd HH:mm:ss"));
        return style;
    }
}
