package com.ximalaya.ting.android.host.manager.ae;

import android.content.Context;
import android.text.TextUtils;
import com.ximalaya.ting.android.configurecenter.b.f;
import com.ximalaya.ting.android.configurecenter.base.IConfigureCenter;
import com.ximalaya.ting.android.framework.BaseApplication;
import com.ximalaya.ting.android.host.manager.request.CommonRequestM;
import com.ximalaya.ting.android.host.util.a.c;
import com.ximalaya.ting.android.xmlog.XmLogger;
import com.ximalaya.ting.android.xmtrace.b;
import com.ximalaya.ting.android.xmtrace.g;
import com.ximalaya.ting.android.xmtrace.model.SampleTraceData;
import com.ximalaya.ting.android.xmutil.d;
import java.util.HashMap;
import java.util.Map;
import okhttp3.x;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a implements b {
    public static final String TAG = "a";
    private IConfigureCenter.ConfigFetchCallback ckI = new IConfigureCenter.ConfigFetchCallback() { // from class: com.ximalaya.ting.android.host.manager.ae.a.1
        @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter.ConfigFetchCallback
        public void onRequestError() {
        }

        @Override // com.ximalaya.ting.android.configurecenter.base.IConfigureCenter.ConfigFetchCallback
        public void onUpdateSuccess() {
            d.d(a.TAG, "配置中心回调----------------");
            boolean zYT = a.this.YT();
            JSONObject json = com.ximalaya.ting.android.configurecenter.d.Hu().getJson("android", "mermaid:sampling");
            SampleTraceData sampleTraceData = json != null ? new SampleTraceData(json, c.getDeviceToken(a.this.context).hashCode()) : null;
            g.asD().q(zYT, sampleTraceData != null ? sampleTraceData.inSamplingRange : true);
        }
    };
    private Context context;

    @Override // com.ximalaya.ting.android.xmtrace.b
    public void e(long j, String str) {
    }

    @Override // com.ximalaya.ting.android.xmtrace.b
    public x ju(String str) {
        return null;
    }

    public a(Context context) {
        this.context = context;
        com.ximalaya.ting.android.configurecenter.d.Hu().registerConfigFetchCallback(this.ckI);
    }

    @Override // com.ximalaya.ting.android.xmtrace.b
    public String YO() {
        String xABTestBucketIds = com.ximalaya.ting.android.configurecenter.d.Hu().getXABTestBucketIds(BaseApplication.getMyApplicationContext());
        if (TextUtils.isEmpty(xABTestBucketIds)) {
            return null;
        }
        String[] strArrSplit = xABTestBucketIds.split("=");
        if (strArrSplit.length == 2) {
            return strArrSplit[1];
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.xmtrace.b
    public String YP() {
        String abTestCookie = com.ximalaya.ting.android.configurecenter.d.Hu().getAbTestCookie(BaseApplication.getMyApplicationContext());
        if (TextUtils.isEmpty(abTestCookie)) {
            return null;
        }
        String[] strArrSplit = abTestCookie.split("=");
        if (strArrSplit.length == 2) {
            return strArrSplit[1];
        }
        return null;
    }

    @Override // com.ximalaya.ting.android.xmtrace.b
    public Map<String, String> Il() {
        HashMap map = new HashMap();
        try {
            map.put("Cookie", CommonRequestM.getInstanse().getCommonCookie(5));
            map.put("Accept", "*/*");
            map.put("user-agent", CommonRequestM.getInstanse().getUserAgent());
        } catch (Exception e) {
            e.printStackTrace();
        }
        return map;
    }

    @Override // com.ximalaya.ting.android.xmtrace.b
    public boolean YQ() {
        boolean bool;
        f itemSetting = com.ximalaya.ting.android.configurecenter.d.Hu().getItemSetting("android", "mermaid:enable");
        if (itemSetting == null) {
            return com.ximalaya.ting.android.xmtrace.f.fD(this.context);
        }
        try {
            bool = itemSetting.getBool(false);
        } catch (Exception e) {
            e.printStackTrace();
            bool = false;
        }
        if (!bool) {
            com.ximalaya.ting.android.xmtrace.f.w(this.context, false);
            return false;
        }
        com.ximalaya.ting.android.xmtrace.f.w(this.context, true);
        return true;
    }

    @Override // com.ximalaya.ting.android.xmtrace.b
    public boolean YR() {
        JSONObject json = com.ximalaya.ting.android.configurecenter.d.Hu().getJson("android", "mermaid:sampling");
        if (json == null) {
            return true;
        }
        return new SampleTraceData(json, c.getDeviceToken(this.context).hashCode()).inSamplingRange;
    }

    @Override // com.ximalaya.ting.android.xmtrace.b
    public int YS() {
        int i = com.ximalaya.ting.android.configurecenter.d.Hu().getInt("android", "mermaid:push:size", 0);
        if (i > 0) {
            return i;
        }
        return 30;
    }

    @Override // com.ximalaya.ting.android.xmtrace.b
    public void d(String str, String str2, Map<String, Object> map) {
        XmLogger.log(XmLogger.Builder.buildLog(str, str2).putObject(map));
    }

    @Override // com.ximalaya.ting.android.xmtrace.b
    public void l(String str, String str2, String str3) {
        XmLogger.log(XmLogger.Builder.buildLog(str, str2).setContent(str3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean YT() {
        boolean bool;
        f itemSetting = com.ximalaya.ting.android.configurecenter.d.Hu().getItemSetting("android", "mermaid:enable");
        if (itemSetting == null) {
            return com.ximalaya.ting.android.xmtrace.f.fD(this.context);
        }
        try {
            bool = itemSetting.getBool(false);
        } catch (Exception e) {
            e.printStackTrace();
            bool = false;
        }
        if (!bool) {
            com.ximalaya.ting.android.xmtrace.f.w(this.context, false);
            return false;
        }
        com.ximalaya.ting.android.xmtrace.f.w(this.context, true);
        return true;
    }

    @Override // com.ximalaya.ting.android.xmtrace.b
    public long getUid() {
        return com.ximalaya.ting.android.host.manager.a.c.getUid();
    }

    @Override // com.ximalaya.ting.android.xmtrace.b
    public Map<String, String> YU() {
        return new HashMap();
    }
}
