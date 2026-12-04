package com.tencent.tauth;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import org.apache.http.conn.ConnectTimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public interface a {
    void D(JSONObject jSONObject);

    void a(com.tencent.open.d.a.C0165a c0165a);

    void a(com.tencent.open.d.a.b bVar);

    void a(MalformedURLException malformedURLException);

    void a(SocketTimeoutException socketTimeoutException);

    void a(ConnectTimeoutException connectTimeoutException);

    void a(JSONException jSONException);

    void b(IOException iOException);

    void h(Exception exc);
}
