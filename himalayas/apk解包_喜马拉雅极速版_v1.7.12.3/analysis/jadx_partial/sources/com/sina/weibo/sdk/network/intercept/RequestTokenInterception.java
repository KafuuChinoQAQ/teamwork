package com.sina.weibo.sdk.network.intercept;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.sina.weibo.sdk.network.IRequestIntercept;
import com.sina.weibo.sdk.network.IRequestParam;
import com.sina.weibo.sdk.network.IRequestService;
import com.sina.weibo.sdk.network.exception.InterceptException;
import com.sina.weibo.sdk.network.impl.RequestParam;
import com.sina.weibo.sdk.network.impl.RequestService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class RequestTokenInterception implements IRequestIntercept {
    private static String token;
    private final String REFRESH_ACTION = "refresh_action";
    private final String WEIBO_SDK_REFRESH_TOKEN_FILE = "weibo_sdk_refresh_token_done";
    private final String WEIBO_SDK_TOKEN_KEY = "weibo_sdk_token_key_done";
    private final String WEIBO_SDK_TOKEN_TIME = "video_refresh_token_time_done";

    @Override // com.sina.weibo.sdk.network.IRequestIntercept
    public boolean needIntercept(IRequestParam iRequestParam, Bundle bundle) {
        if (iRequestParam.getUrl().equals("https://ug.edm.weibo.cn/api/gettoken") || iRequestParam.getUrl().equals("https://ug.edm.weibo.cn/api/refreshtoken")) {
            return false;
        }
        if (iRequestParam.getContext() == null) {
            return true;
        }
        SharedPreferences sharedPreferences = iRequestParam.getContext().getSharedPreferences("weibo_sdk_refresh_token_done", 0);
        if (TextUtils.isEmpty(token)) {
            token = sharedPreferences.getString("weibo_sdk_token_key_done", null);
        }
        if (TextUtils.isEmpty(token)) {
            iRequestParam.addInterceptResult("refresh_action", 0);
            return true;
        }
        long j = sharedPreferences.getLong("video_refresh_token_time_done", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = 1209600 + jCurrentTimeMillis;
        if (j > j2 || j == 0) {
            iRequestParam.addInterceptResult("refresh_action", 0);
            return true;
        }
        if (j > jCurrentTimeMillis + 604800 && j < j2) {
            iRequestParam.addInterceptResult("refresh_action", 1);
            return true;
        }
        iRequestParam.getHeader().putString("Authorization", "Bearer {" + token + "}");
        return false;
    }

    @Override // com.sina.weibo.sdk.network.IRequestIntercept
    public boolean doIntercept(IRequestParam iRequestParam, Bundle bundle) throws InterceptException {
        int iIntValue;
        if (iRequestParam.getContext() == null) {
            throw new InterceptException("上下文设置为null");
        }
        try {
            iIntValue = ((Integer) iRequestParam.getInterceptResult("refresh_action")).intValue();
        } catch (Exception unused) {
            iIntValue = 0;
        }
        IRequestService requestService = RequestService.getInstance();
        RequestParam.Builder builder = new RequestParam.Builder(iRequestParam.getContext());
        SharedPreferences sharedPreferences = iRequestParam.getContext().getSharedPreferences("weibo_sdk_refresh_token_done", 0);
        builder.addPostParam("email", "liwei31@staff.weibo.com");
        builder.addPostParam("password", "8eVZQVioD11DiZoZ5saqmttJJfqgHBockRY4GBXsbfc");
        builder.setNeedIntercept(false);
        if (iIntValue == 0) {
            builder.setShortUrl("https://ug.edm.weibo.cn/api/gettoken");
        } else {
            token = sharedPreferences.getString("weibo_sdk_token_key_done", null);
            iRequestParam.getHeader().putString("Authorization", "Bearer {" + token + "}");
            builder.setShortUrl("https://ug.edm.weibo.cn/api/refreshtoken");
        }
        builder.setRequestType(IRequestParam.RequestType.POST);
        try {
            String strValueOf = String.valueOf(requestService.request(builder.build()).getResponse());
            JSONObject jSONObject = new JSONObject(strValueOf);
            if ("1".equals(jSONObject.optString("status"))) {
                String strOptString = jSONObject.optString("data");
                long jOptLong = jSONObject.optLong("expire", 0L);
                if (!TextUtils.isEmpty(strOptString)) {
                    token = strOptString;
                    sharedPreferences.edit().putString("weibo_sdk_token_key_done", token).commit();
                    sharedPreferences.edit().putLong("video_refresh_token_time_done", jOptLong).commit();
                    return false;
                }
                throw new InterceptException("刷新token接口请求异常 action = " + iIntValue + "  result = " + strValueOf);
            }
            throw new InterceptException("刷新token接口请求异常 action = " + iIntValue + "  result = " + strValueOf);
        } catch (Exception e) {
            throw new InterceptException("刷新token接口请求异常 action = " + iIntValue + "  error = " + e.toString());
        }
    }
}
