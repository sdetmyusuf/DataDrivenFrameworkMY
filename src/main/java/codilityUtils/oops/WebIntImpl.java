package codilityUtils.oops;

public class WebIntImpl implements WebInterface{
    @Override
    public void start() {
        System.out.println("Starting WebIntImpl");
    }

    @Override
    public void running() {
        System.out.println("Running WebIntImpl");
    }

    @Override
    public void stop() {
        System.out.println("Stopping WebIntImpl");
    }

    public static void main(String[] args) {

        WebIntImpl webIntImpl = new WebIntImpl();
        webIntImpl.start();
        webIntImpl.running();
        webIntImpl.stop();
    }
}
