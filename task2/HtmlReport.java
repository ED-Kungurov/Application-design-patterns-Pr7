public class HtmlReport extends ReportGenerator{
    @Override
    void getTitle() {
        System.out.println("<header>Begin of Pdf Report.</header><div>");
    }
    @Override
    void getFooter() {
        System.out.println("</div><footer>End of Pdf Report</footer>");
    }
}

