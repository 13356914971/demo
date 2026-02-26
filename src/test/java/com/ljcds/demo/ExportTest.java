//package com.ljcds.demo;
//
//import com.alibaba.excel.EasyExcel;
//import com.alibaba.excel.annotation.ExcelProperty;
//import com.alibaba.excel.annotation.write.style.ContentRowHeight;
//import org.apache.poi.util.IOUtils;
//
//import java.io.File;
//import java.io.IOException;
//import java.io.InputStream;
//import java.net.URL;
//import java.util.ArrayList;
//import java.util.List;
//
//public class ExportTest {
//    public static void main(String[] args) {
//        try {
//            // 从URL加载图片
//            URL imageUrl = new URL("https://img1.baidu.com/it/u=727029913,321119353&fm=253&app=138&size=w931&n=0&f=JPEG&fmt=auto?sec=1698771600&t=fcf922a02fa5fc68ebf888e7fc1c9dcd");
//            InputStream imageStream = imageUrl.openStream();
//            byte[] bytes = IOUtils.toByteArray(imageStream);
//
//            // 保存Excel文件到桌面
//            String desktopPath = System.getProperty("user.home") + File.separator + "Desktop" + File.separator;
//            String filePath = desktopPath + "ExcelWithImage.xlsx";
//
//            // 使用EasyExcel创建Excel
//            EasyExcel.write(filePath)
//                    .head(ImageData.class)
//                    .sheet("Images")
//                    .doWrite(data(bytes));
//
//            System.out.println("Excel file with image has been saved to the desktop.");
//            imageStream.close();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//    }
//
//    @ContentRowHeight(100)
//    private static class ImageData {
//        @ExcelProperty("图片")
//        private byte[] imageBytes;
//
//        public ImageData(byte[] imageBytes) {
//            this.imageBytes = imageBytes;
//        }
//
//        public byte[] getImageBytes() {
//            return imageBytes;
//        }
//    }
//
//    private static List<ImageData> data(byte[] imageBytes) {
//        List<ImageData> list = new ArrayList<>();
//        list.add(new ImageData(imageBytes));
//        return list;
//    }
//}
//
