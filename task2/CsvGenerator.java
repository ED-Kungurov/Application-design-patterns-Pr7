public class CsvGenerator extends ReportGenerator{
    @Override
    void getTitle() {
        System.out.println("Begin of Excel Report");
    }
    @Override
    void getFooter() {
        System.out.println("End of Excel Report");
    }
    void getTable(){
        System.out.println("Table for csv");
    }
}


