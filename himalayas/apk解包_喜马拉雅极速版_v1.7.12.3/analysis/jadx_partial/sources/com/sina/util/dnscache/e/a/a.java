package com.sina.util.dnscache.e.a;

import java.net.InetSocketAddress;
import java.net.Socket;

/* JADX INFO: loaded from: classes.dex */
public class a extends com.sina.util.dnscache.e.a {
    @Override // com.sina.util.dnscache.e.a
    public boolean Au() {
        return true;
    }

    @Override // com.sina.util.dnscache.e.a
    public int getPriority() {
        return 10;
    }

    @Override // com.sina.util.dnscache.e.a
    public int y(String str, String str2) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            new Socket().connect(new InetSocketAddress(str, 80), 5000);
            return (int) (System.currentTimeMillis() - jCurrentTimeMillis);
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }
}
