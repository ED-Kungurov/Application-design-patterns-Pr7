public class ExcelReport extends ReportGenerator{
    @Override
    void getTitle() {
        System.out.println("Begin of Excel Report");
    }
    @Override
    void getFooter() {
        System.out.println("End of Excel Report");
    }
}

