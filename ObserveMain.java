import java.util.*;

interface StockObservable {
    public void add(NotificationAlertObserver observer);

    public void remove(NotificationAlertObserver observer);

    public void notifySubscribers();

    public void setStockCount(int count);

    public int getStockCount();

}

class IphoneObservableImpl implements StockObservable {

    int stockCount = 0;
    public List<NotificationAlertObserver> observerList = new ArrayList<>();

    @Override
    public void add(NotificationAlertObserver observer) {
        observerList.add(observer);
    }

    @Override
    public void remove(NotificationAlertObserver observer) {
        observerList.remove(observer);
    }

    @Override
    public void notifySubscribers() {
        for (NotificationAlertObserver observer : observerList) {
            observer.update();
        }
    }

    @Override
    public void setStockCount(int count) {
        if (stockCount == 0) {
            notifySubscribers();
        }
        stockCount = stockCount + count;
    }

    @Override
    public int getStockCount() {
        return stockCount;
    }
}

interface NotificationAlertObserver {
    void update();
}

class EmailObserverImpl implements NotificationAlertObserver {

    StockObservable stockObservable;
    String emailId;

    public EmailObserverImpl(StockObservable stockObservable, String emailId) {
        this.stockObservable = stockObservable;
        this.emailId = emailId;
    }

    @Override
    public void update() {
        System.out.println("EmailObserverImpl: Stock count is " + stockObservable.getStockCount());
    }
}

class SmsObserverImpl implements NotificationAlertObserver {

    StockObservable stockObservable;
    String emailId;

    public SmsObserverImpl(StockObservable stockObservable, String emailId) {
        this.stockObservable = stockObservable;
        this.emailId = emailId;
    }

    @Override
    public void update() {
        System.out.println("SmsObserverImpl: Stock count is " + stockObservable.getStockCount());
    }
}


public class ObserveMain {
    public static void main(String[] args) {
        StockObservable iPhoneObservable = new IphoneObservableImpl();
        NotificationAlertObserver emailObserver = new EmailObserverImpl(iPhoneObservable,"Email");
        NotificationAlertObserver smsObserver = new SmsObserverImpl(iPhoneObservable,"SMS");
        iPhoneObservable.add(emailObserver);
        iPhoneObservable.add(smsObserver);
        iPhoneObservable.setStockCount(10);





    }
}
