public class PdfReport extends ReportGenerator{
    @Override
    void getTitle() {
        System.out.println("Begin of Pdf Report");
    }
    @Override
    void getFooter() {
        System.out.println("End of Pdf Report");
    }
}
