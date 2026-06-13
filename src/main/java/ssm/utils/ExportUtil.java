package ssm.utils;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.xssf.streaming.SXSSFCell;
import org.apache.poi.xssf.streaming.SXSSFRow;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.List;

import ssm.entity.Order;
import ssm.entity.Product;

/**
 * Excel导出工具类
 * 使用 SXSSF 流式写入，避免大数据量时内存溢出
 * 每写满 FLUSH_ROW_COUNT 行自动刷盘，内存中只保留 WINDOW_SIZE 行
 */
public class ExportUtil {

    /** SXSSF窗口大小，内存中最多保留的行数 */
    private static final int WINDOW_SIZE = 200;

    /** 每写入多少行执行一次 flush */
    private static final int FLUSH_ROW_COUNT = 500;

    private ExportUtil() {
    }

    /**
     * 设置响应头，使浏览器以文件下载方式处理
     */
    private static void setResponseHeaders(HttpServletResponse response, String fileName) throws IOException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("UTF-8");
        String encodedName = URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-Disposition", "attachment;filename=" + encodedName + ".xlsx");
    }

    /**
     * 创建表头样式（加粗）
     */
    private static CellStyle createHeaderStyle(SXSSFWorkbook workbook) {
        CellStyle style = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        style.setFont(font);
        return style;
    }

    /**
     * 写入一行字符串数据
     */
    private static void writeStringRow(SXSSFRow row, String[] values) {
        for (int i = 0; i < values.length; i++) {
            SXSSFCell cell = row.createCell(i);
            cell.setCellValue(values[i] != null ? values[i] : "");
        }
    }

    // ======================== 商品导出 ========================

    /**
     * 导出商品列表到 Excel（.xlsx）
     *
     * @param response    HTTP 响应
     * @param productList 商品数据（已按条件筛选后的结果）
     * @param fileName    文件名（不含后缀）
     */
    public static void exportProducts(HttpServletResponse response, List<Product> productList, String fileName)
            throws IOException {
        setResponseHeaders(response, fileName);

        SXSSFWorkbook workbook = new SXSSFWorkbook(WINDOW_SIZE);
        SXSSFSheet sheet = workbook.createSheet("商品列表");

        CellStyle headerStyle = createHeaderStyle(workbook);

        // 表头
        String[] headers = {"商品ID", "商品名称", "市场价", "销售价", "上架日期", "是否热门", "商品描述", "分类ID"};
        SXSSFRow headerRow = sheet.createRow(0);
        for (int i = 0; i < headers.length; i++) {
            SXSSFCell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }

        // 数据行
        int rowIndex = 1;
        for (Product p : productList) {
            SXSSFRow row = sheet.createRow(rowIndex);
            writeStringRow(row, new String[]{
                    p.getPid(),
                    p.getPname(),
                    String.valueOf(p.getMarket_price()),
                    String.valueOf(p.getShop_price()),
                    p.getPdate(),
                    p.getIs_hot() == 1 ? "是" : "否",
                    p.getPdesc(),
                    p.getCid()
            });

            // 定期刷盘，防止内存堆积
            if (rowIndex % FLUSH_ROW_COUNT == 0) {
                sheet.flushRows(WINDOW_SIZE);
            }
            rowIndex++;
        }

        writeWorkbookToResponse(workbook, response);
    }

    // ======================== 订单导出 ========================

    /**
     * 导出订单列表到 Excel（.xlsx）
     *
     * @param response  HTTP 响应
     * @param orderList 订单数据
     * @param fileName  文件名（不含后缀）
     */
    public static void exportOrders(HttpServletResponse response, List<Order> orderList, String fileName)
            throws IOException {
        setResponseHeaders(response, fileName);

        SXSSFWorkbook workbook = new SXSSFWorkbook(WINDOW_SIZE);
        SXSSFSheet sheet = workbook.createSheet("订单列表");

        CellStyle headerStyle = createHeaderStyle(workbook);

        // 表头
        String[] headers = {"订单编号", "下单时间", "订单金额", "支付状态", "收货人", "联系电话", "收货地址"};
        SXSSFRow headerRow = sheet.createRow(0);
        for (int i = 0; i < headers.length; i++) {
            SXSSFCell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }

        // 日期格式 & 金额格式
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        DataFormat dataFormat = workbook.createDataFormat();
        CellStyle moneyStyle = workbook.createCellStyle();
        moneyStyle.setDataFormat(dataFormat.getFormat("#,##0.00"));

        // 数据行
        int rowIndex = 1;
        for (Order o : orderList) {
            SXSSFRow row = sheet.createRow(rowIndex);

            row.createCell(0).setCellValue(o.getOid() != null ? o.getOid() : "");
            row.createCell(1).setCellValue(o.getOrderTime() != null ? sdf.format(o.getOrderTime()) : "");

            SXSSFCell totalCell = row.createCell(2);
            totalCell.setCellValue(o.getTotal());
            totalCell.setCellStyle(moneyStyle);

            row.createCell(3).setCellValue(o.getState() == 1 ? "已付款" : "未付款");
            row.createCell(4).setCellValue(o.getName() != null ? o.getName() : "");
            row.createCell(5).setCellValue(o.getTelephone() != null ? o.getTelephone() : "");
            row.createCell(6).setCellValue(o.getAddress() != null ? o.getAddress() : "");

            if (rowIndex % FLUSH_ROW_COUNT == 0) {
                sheet.flushRows(WINDOW_SIZE);
            }
            rowIndex++;
        }

        writeWorkbookToResponse(workbook, response);
    }

    /**
     * 将 workbook 写入 response 输出流并关闭资源
     */
    private static void writeWorkbookToResponse(SXSSFWorkbook workbook, HttpServletResponse response)
            throws IOException {
        OutputStream out = null;
        try {
            out = response.getOutputStream();
            workbook.write(out);
            out.flush();
        } finally {
            // 释放 SXSSF 临时文件
            if (workbook != null) {
                workbook.dispose();
            }
            if (out != null) {
                try {
                    out.close();
                } catch (IOException ignored) {
                }
            }
        }
    }
}
