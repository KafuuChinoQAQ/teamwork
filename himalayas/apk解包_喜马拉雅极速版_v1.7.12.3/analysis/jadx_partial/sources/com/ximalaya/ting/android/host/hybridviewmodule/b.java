package com.ximalaya.ting.android.host.hybridviewmodule;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import com.ximalaya.ting.android.framework.fragment.BaseFragment;
import com.ximalaya.ting.android.host.fragment.web.nativeweb.NativeHybridFragment;
import com.ximalaya.ting.android.host.manager.a.c;
import com.ximalaya.ting.android.host.util.b.e;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b implements com.ximalaya.ting.android.host.manager.bundleframework.route.action.d.b {
    private Map<Integer, Class<? extends BaseFragment>> bTb = new HashMap<Integer, Class<? extends BaseFragment>>() { // from class: com.ximalaya.ting.android.host.hybridviewmodule.b.1
        {
            put(9001, NativeHybridFragment.class);
        }
    };

    @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.d.b
    public BaseFragment o(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        Uri data = intent.getData();
        extras.putParcelable("loadUrl", data);
        extras.putString("extra_url", data.toString());
        NativeHybridFragment nativeHybridFragment = new NativeHybridFragment();
        nativeHybridFragment.bse = 9001;
        nativeHybridFragment.setArguments(extras);
        return nativeHybridFragment;
    }

    @Override // com.ximalaya.ting.android.host.manager.bundleframework.route.action.d.b
    public BaseFragment hk(String str) {
        String strHl = hl(str);
        if (TextUtils.isEmpty(strHl)) {
            return null;
        }
        Bundle bundle = new Bundle();
        Uri uri = Uri.parse(strHl);
        bundle.putParcelable("loadUrl", uri);
        bundle.putString("extra_url", uri.toString());
        NativeHybridFragment nativeHybridFragment = new NativeHybridFragment();
        nativeHybridFragment.bse = 9001;
        nativeHybridFragment.setArguments(bundle);
        return nativeHybridFragment;
    }

    private String hl(String str) {
        String str2;
        if (str.startsWith(e.aad().aaA())) {
            Uri uri = Uri.parse(str);
            String str3 = null;
            if (uri.getBooleanQueryParameter("no_hybrid", false)) {
                return null;
            }
            String path = uri.getPath();
            String encodedQuery = uri.getEncodedQuery();
            if (encodedQuery == null) {
                encodedQuery = "";
            }
            if (path.matches("^/hotline/question/\\d+$")) {
                str3 = "question";
                str2 = String.format("questionId=%1$s&%2$s", path.substring(18), encodedQuery);
            } else if (path.matches("^/hotline/answerer/\\d+$")) {
                String strSubstring = path.substring(18);
                str3 = strSubstring.equals(String.valueOf(c.getUid())) ? "mine" : "answerer";
                str2 = String.format("uid=%1$s&%2$s", strSubstring, encodedQuery);
            } else if (path.equals("/message")) {
                str3 = Message.MESSAGE;
                str2 = encodedQuery;
            } else if (path.matches("/hotline/pay/answer")) {
                str3 = "pay";
                str2 = encodedQuery;
            } else if (path.equals("/")) {
                str3 = "index";
                str2 = encodedQuery;
            } else {
                str2 = null;
            }
            if (str3 != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(TextUtils.isEmpty(encodedQuery) ? "?no_hybrid=true" : "&no_hybrid=true");
                String str4 = String.format("iting://open?msg_type=14&url=%1$s", URLEncoder.encode(sb.toString()));
                Object[] objArr = new Object[3];
                objArr[0] = str3;
                objArr[1] = URLEncoder.encode(str4);
                if (str2 == null) {
                    str2 = "";
                }
                objArr[2] = str2;
                return String.format("iting://component.xm?compId=hybrid_hotline&compPage=%1$s&degradeUrl=%2$s&%3$s", objArr);
            }
        }
        return str;
    }
}
