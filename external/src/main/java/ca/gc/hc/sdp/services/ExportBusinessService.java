// package ca.gc.hc.sdp.services;
//
// import java.io.ByteArrayInputStream;
// import java.io.ByteArrayOutputStream;
// import java.io.IOException;
// import java.io.PrintWriter;
// import java.util.Arrays;
// import java.util.List;
// import org.apache.commons.csv.CSVFormat;
// import org.apache.commons.csv.CSVPrinter;
// import org.apache.commons.csv.QuoteMode;
// import org.springframework.stereotype.Service;
// import ca.gc.hc.sdp.common.dtos.StopShipmentHistoryDTO;
//
// @Service
// public class ExportBusinessService {
//
// private final CSVFormat format =
// CSVFormat.DEFAULT.withQuoteMode(QuoteMode.MINIMAL);
//
// public void writeObjectToCSV(PrintWriter writer, List<StopShipmentHistoryDTO>
// dtoList) {
//
// // TODO bilingual
// String[] csvHeader = {"RefNumber", "Type", "Category", "Size", "Model
// Number"};
//
// try (CSVPrinter csvPrinter = new CSVPrinter(writer,
// CSVFormat.DEFAULT.withHeader(csvHeader));) {
// for (StopShipmentHistoryDTO tutorial : dtoList) {
// List<String> data =
// Arrays.asList(String.valueOf(tutorial.getRefNumber()), tutorial.getType(),
// tutorial.getCategory(), tutorial.getSize(), tutorial.getModelNumber());
//
// csvPrinter.printRecord(data);
// }
// csvPrinter.flush();
// } catch (Exception e) {
// System.out.println("Writing CSV error!");
// e.printStackTrace();
// }
// }
//
// public ByteArrayInputStream load(List<StopShipmentHistoryDTO> dtoList) {
// try (ByteArrayOutputStream out = new ByteArrayOutputStream();
// CSVPrinter csvPrinter = new CSVPrinter(new PrintWriter(out), format);) {
// for (StopShipmentHistoryDTO tutorial : dtoList) {
// List<String> data =
// Arrays.asList(String.valueOf(tutorial.getRefNumber()), tutorial.getType(),
// tutorial.getCategory(), tutorial.getSize(), tutorial.getModelNumber());
//
// csvPrinter.printRecord(data);
// }
//
// csvPrinter.flush();
// return new ByteArrayInputStream(out.toByteArray());
// } catch (IOException e) {
// throw new RuntimeException("fail to import data to CSV file: " +
// e.getMessage());
// }
// }
//
// }
