import java.util.Scanner;

public abstract class ReportGenerator {
    final void getReport(String body, ReportGenerator reportGenerator) {
        getTitle();
        if (reportGenerator instanceof CsvGenerator) {
            ((CsvGenerator) reportGenerator).getTable();
        }
        getBody(body);
        getFooter();
    }
    abstract void getTitle();
    abstract void getFooter();
    String EnterBody(){
        System.out.println("Input your Report main part");
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        return input;
    };
    void getBody(String input){
        System.out.println(input);
    }
}
