package app;

public class Main {

    public static void main(String[] args) {
        DataProvider dataProvider = new DataProvider();
        Corrector corrector = new Corrector();

        String[] providerData = dataProvider.getData();
        String handledData = corrector.handleData(providerData);
        getOutput(handledData);

    }

    private static void getOutput(String output) {
        System.out.println(output);
    }
}
