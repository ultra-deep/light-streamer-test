package com.lightstreamer.simple_demo.android;

import com.lightstreamer.client.ClientListener;
import com.lightstreamer.client.LightstreamerClient;
import com.lightstreamer.client.Subscription;

public class ClientProxy implements LightstreamerClientProxy {


    //dev
//    private static final String ADDRESS = "https://stream-dev.charisma.digital";
//    public static final String HASHED_CUSTOMER_ID = "1F70DEDDA4A66105183B7BBEB3354F969819FE849D5D205A4247798FBC4A15B5194A8A81B02BF0372AD4A662F9D0C26506DA318964401037BB94E2FFA3A631D0";
//    public static final String PASSWORD = "766760BEB7ECC7A345462CA0CF64AD4B6E5898294DE4DCA6B518FB026D3B01A3-1";

    //stage
//    private static final String ADDRESS = "https://stream-stage.charisma.digital";
//    public static final String HASHED_CUSTOMER_ID = "D9FBB615A994F426B4A114AB897F77C0FC296FB146C083EB02D5161C6412A8ED16C1C876B21794A9243C785C8A07C45D6CBD9333477005564CEC07FECAF34B30";
//    public static final String PASSWORD = "3A6458BE2DDF5B75648C77309AFE40611C753EE18A6AAF31C792C64209605232-1";

    //production
    private static final String ADDRESS = "https://stream-trader.charisma.ir";
    public static final String HASHED_CUSTOMER_ID = "A8D1CAE8FE7FC955799C5D69065B8B5D23D57CDF546D1F820404759F2CC07D2D0B2DEA0D297D99540BBAC67D36240002434A99F42FBF81AA5DCBCC9D395AE640";
    public static final String PASSWORD = "eyJhbGciOiJSUzI1NiIsImtpZCI6IjU5OTIzNUFEMTQ5ODg0QTRFMTM4QkI2QTZGMEI1QkJDIiwidHlwIjoiYXQrand0In0.eyJpc3MiOiJodHRwczovL2F1dGguY2hhcmlzbWEuaXIiLCJuYmYiOjE3OTQ4OTYyOTMsImlhdCI6MTc5NDg5NjI5MywiZXhwIjoxNzk0ODk3NDkzLCJhdWQiOlsidHJhZGVyX19nYXRld2F5X2FwaSIsInRyYWRlcl9fbHNfbWV0YWRhdGFfYXBpIiwiaHR0cHM6Ly9hdXRoLmNoYXJpc21hLmlyL3Jlc291cmNlcyJdLCJzY29wZSI6WyJvcGVuaWQiLCJwcm9maWxlIiwidHJhZGVyX19nYXRld2F5IiwidHJhZGVyX19sc19tZXRhZGF0YSIsIm9mZmxpbmVfYWNjZXNzIl0sImFtciI6WyJwd2QiXSwiY2xpZW50X2lkIjoidHJhZGVyX19hbmRyb2lkX2NsaWVudCIsInN1YiI6IjU2ODgxMzgzODA4NzEyNzM0IiwiYXV0aF90aW1lIjoxNzk0ODk1ODAwLCJpZHAiOiJsb2NhbCIsInN1Yl90eXBlIjoic3ViamVjdCIsInN0YXR1cyI6Ikt5Y1ZlcmlmaWVkIiwicm9sZSI6Im5vcm1hbCIsInNpZCI6IjhFMzBDRDI5OUZGMzI3QUYyMUU3OEYxNjZDMkQ4ODVGIn0.k88bpMlEiTLvM-lkg0mqlB42xkbcUpNTfGMHa5Bav6r9KhuD9GDklAKl38ICzcOzzEmZAm7BhKa2nYTFHKShAs1V6CNgvhMfOtOK5NH5kVIvNgiSbGWi4IWuQcZ22CA8PSuxqryiIsh7118NAa3xQUOosoIhOozZIQ9s5Rrd7iDJ2tvkVPDDXh7YqJuOvJs8ONIgc33rPjTIcigM3XNt5BZiX2U5m89z3vV2hk9K6F-5MRwWKTFshPcUEonFWDVtWPeOISZ8Kzf0Y";


    private boolean connectionWish = false;
    private boolean userWantsConnection = true;
    private final LightstreamerClient lsClient = new LightstreamerClient(ADDRESS, "Trader");

    public ClientProxy() {
        lsClient.connectionDetails.setUser(HASHED_CUSTOMER_ID);
        lsClient.connectionDetails.setPassword(PASSWORD);
//            lsClient.connect();
    }

    @Override
    public boolean start(boolean userCall) {
        synchronized (lsClient) {
            if (!userCall) {
                if (!userWantsConnection) {
                    return false;
                }
            } else {
                userWantsConnection = true;
            }

            connectionWish = true;
            lsClient.connect();
            return true;
        }
    }

    @Override
    public void stop(boolean userCall) {
        synchronized (lsClient) {
            connectionWish = false;

            if (userCall) {
                userWantsConnection = false;
                lsClient.disconnect();
            } else {
                new Thread() {
                    @Override
                    public void run() {
                        try {
                            Thread.sleep(5000);
                        } catch (InterruptedException e) {
                        }
                        synchronized (lsClient) {
                            if (!connectionWish) {
                                lsClient.disconnect();
                            }
                        }
                    }
                }.start();
            }
        }
    }

    @Override
    public void addSubscription(Subscription sub) {
        lsClient.subscribe(sub);
    }

    @Override
    public void removeSubscription(Subscription sub) {
        lsClient.unsubscribe(sub);
    }


    @Override
    public void addListener(ClientListener listener) {
        lsClient.addListener(listener);
    }

    @Override
    public void removeListener(ClientListener listener) {
        lsClient.removeListener(listener);
    }

    public String getStatus() {
        return lsClient.getStatus();
    }
}