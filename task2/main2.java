import java.util.Scanner;

public class main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choose = sc.nextInt();
        if (choose == 1) {
            ReportGenerator repgen1 = new CsvGenerator();
            String body = repgen1.EnterBody();
            repgen1.getReport(body, repgen1);
        } else if (choose == 2) {
            ReportGenerator repgen1 = new HtmlReport();
            String body = repgen1.EnterBody();
            repgen1.getReport(body, repgen1);
        } else if (choose == 3) {
            ReportGenerator repgen1 = new PdfReport();
            String body = repgen1.EnterBody();
            repgen1.getReport(body, repgen1);
        }else if (choose == 4) {
            ReportGenerator repgen1 = new ExcelReport();
            String body = repgen1.EnterBody();
            repgen1.getReport(body, repgen1);
        }
    }
}
