package com.ximalaya.ting.android.hybridview.e.c.a;

import com.ximalaya.ting.android.hybridview.y;
import com.ximalaya.ting.android.hybridview.z;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends z {
    private int mStatusCode;

    public a(long j, int i, String str) {
        super(j, str);
        this.mStatusCode = i;
    }

    public a(long j, int i, String str, Object obj) {
        super(j, str, obj);
        this.mStatusCode = i;
    }

    public a(long j, int i, String str, Object obj, int i2) {
        super(j, str, obj, i2);
    }

    public int getStatusCode() {
        return this.mStatusCode;
    }

    public void setStatusCode(int i) {
        this.mStatusCode = i;
    }

    @Override // com.ximalaya.ting.android.hybridview.z
    protected void G(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                jSONObject.put("_httpCode", this.mStatusCode);
            } catch (JSONException unused) {
            }
        }
    }

    @Override // com.ximalaya.ting.android.hybridview.z
    protected void a(y.a aVar) {
        if (aVar != null) {
            aVar.put("_httpCode", Integer.valueOf(this.mStatusCode));
        }
    }
}
