package com.lightstreamer.simple_demo.android.subscriptions;


import com.lightstreamer.client.Subscription;
import com.lightstreamer.simple_demo.android.LightstreamerClientProxy;
import com.lightstreamer.simple_demo.android.StockListDemoApplication;

import java.util.ArrayList;

public class BestLimitPusherSubscription {
    private static final String ISINCODE_AYAR = "IRTKMOFD0001";
    private static final String ISINCODE_AHROM = "IRT1AHRM0001";

    final static String DATA_ADAPTER = "BestLimit";
    final static String item = ISINCODE_AHROM;

    public static final String BUY_NUMBER_OF_ORDERS = "buyNumberOfOrders_";
    public static final String BUY_QUANTITY = "buyQuantity_";
    public static final String BUY_PRICE = "buyPrice_";
    public static final String SELL_NUMBER_OF_ORDERS = "sellNumberOfOrders_";
    public static final String SELL_QUANTITY = "sellQuantity_";
    public static final String SELL_PRICE = "sellPrice_";

    private LightstreamerClientProxy lsClient;

    private final Subscription mainSubscription = new Subscription("MERGE",item,getSubscriptionFields());

    private String[] getSubscriptionFields() {
        ArrayList<String> rt = new ArrayList<>();
        for (int i = 1; i <=5 ; i++) {
            rt.add(BUY_NUMBER_OF_ORDERS + i);
            rt.add(BUY_QUANTITY + i);
            rt.add(BUY_PRICE + i);
        }
        for (int i = 1; i <=5 ; i++) {
            rt.add(SELL_NUMBER_OF_ORDERS + i);
            rt.add(SELL_QUANTITY + i);
            rt.add(SELL_PRICE + i);
        }
        return rt.toArray(new String[10]);
    }

    public void subScribe(MainSubscriptionListener mainSubscriptionListener) {
        lsClient = StockListDemoApplication.client;
        mainSubscription.setDataAdapter(DATA_ADAPTER);
        mainSubscription.setRequestedMaxFrequency("1");
        mainSubscription.setRequestedSnapshot("yes");
        mainSubscription.addListener(mainSubscriptionListener);
        lsClient.addSubscription(mainSubscription);
    }
    public void unSubscribe() {
        lsClient.removeSubscription(mainSubscription);
    }

    public boolean isSubscribed() {
        return mainSubscription.isSubscribed();
    }
}
