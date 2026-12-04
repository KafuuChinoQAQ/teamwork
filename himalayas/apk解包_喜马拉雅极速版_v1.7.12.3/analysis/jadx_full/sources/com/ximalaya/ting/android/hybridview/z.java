package com.ximalaya.ting.android.hybridview;

import android.text.TextUtils;
import android.util.Log;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class z {
    private static String cFM;
    private static String cFN;
    private boolean cFH = false;
    private String cFI;
    private long cFJ;
    private String cFK;
    private int cFL;
    private Object data;

    protected void G(JSONObject jSONObject) {
    }

    protected void a(y.a aVar) {
    }

    public z(long j, String str) {
        this.cFJ = j;
        this.cFK = str;
    }

    public z(long j, String str, Object obj) {
        this.cFJ = j;
        this.cFK = str;
        this.data = obj;
    }

    public z(long j, String str, Object obj, int i) {
        this.cFJ = j;
        this.cFK = str;
        this.data = obj;
        this.cFL = i;
    }

    public void eQ(boolean z) {
        this.cFH = z;
        this.cFI = null;
    }

    public int ajn() {
        return this.cFL;
    }

    public long ajo() {
        return this.cFJ;
    }

    public String ajp() {
        return this.cFK;
    }

    public Object getData() {
        return this.data;
    }

    public static z ajq() {
        return new z(0L, "success");
    }

    public static z bp(Object obj) {
        return new z(0L, "success", obj);
    }

    public static z a(long j, Object obj) {
        return new z(j, "", obj);
    }

    public static z d(Object obj, int i) {
        return new z(0L, "success", obj, i);
    }

    public static z ajr() {
        return new z(-1L, "fail");
    }

    public static String ajs() {
        if (TextUtils.isEmpty(cFM)) {
            cFM = new z(-1L, "fail").toString();
        }
        return cFM;
    }

    public static String ajt() {
        if (TextUtils.isEmpty(cFN)) {
            cFN = new z(0L, "success").toString();
        }
        return cFN;
    }

    public static z g(long j, String str) {
        return new z(j, str);
    }

    public static z a(long j, String str, Object obj) {
        return new z(j, str, obj);
    }

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ret", this.cFJ);
        jSONObject.put("msg", this.cFK);
        jSONObject.put("data", this.data);
        return jSONObject;
    }

    public String toString() {
        Object jSONArray;
        if (this.cFH && !TextUtils.isEmpty(this.cFI)) {
            return this.cFI;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ret", this.cFJ);
            jSONObject.put("msg", this.cFK);
            G(jSONObject);
            if (this.cFL == 1) {
                jSONObject.put("data", this.data == null ? "" : this.data.toString());
            } else if (this.data == null) {
                jSONObject.put("data", "");
            } else if ((this.data instanceof JSONObject) || (this.data instanceof JSONArray)) {
                jSONObject.put("data", this.data);
            } else {
                String string = this.data.toString();
                try {
                    try {
                        jSONArray = new JSONObject(string);
                    } catch (Exception unused) {
                        jSONArray = string;
                    }
                } catch (Exception unused2) {
                    jSONArray = new JSONArray(string);
                }
                jSONObject.put("data", jSONArray);
            }
            String string2 = jSONObject.toString();
            if (this.cFH) {
                this.cFI = string2;
            }
            return string2;
        } catch (JSONException e) {
            Log.e("NativeResponse", "---parseResponseError---" + e.getMessage());
            return toJsonString();
        }
    }

    private String toJsonString() {
        String string;
        y.a aVar;
        if (String.class.isInstance(this.data)) {
            string = (String) this.data;
        } else if (JSONObject.class.isInstance(this.data) || JSONArray.class.isInstance(this.data)) {
            string = this.data.toString();
        } else {
            Object obj = this.data;
            string = obj != null ? obj.toString() : null;
        }
        if (TextUtils.isEmpty(string)) {
            string = "";
            aVar = new y.a();
        } else {
            aVar = new y.a(string.length() + 20);
        }
        aVar.put("ret", Long.valueOf(this.cFJ));
        try {
            new JSONObject(this.cFK);
            aVar.e("msg", this.cFK);
        } catch (Exception unused) {
            aVar.put("msg", this.cFK);
        }
        a(aVar);
        if (this.cFL == 0) {
            aVar.put("data", string);
        } else {
            aVar.e("data", string);
        }
        return aVar.ajm();
    }
}
