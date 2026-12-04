package com.bytedance.sdk.openadsdk.h.e;

import com.bytedance.sdk.openadsdk.h.i;
import com.tencent.smtt.sdk.TbsListener;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    List<i.b> f2147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    f f2148b;

    public abstract int a();

    protected String a(int i) {
        switch (i) {
            case 200:
                return "OK";
            case TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM /* 201 */:
                return "Created";
            case TbsListener.ErrorCode.APK_PATH_ERROR /* 202 */:
                return "Accepted";
            case TbsListener.ErrorCode.APK_VERSION_ERROR /* 203 */:
                return "Non-Authoritative";
            case TbsListener.ErrorCode.APK_INVALID /* 204 */:
                return "No Content";
            case TbsListener.ErrorCode.UNZIP_DIR_ERROR /* 205 */:
                return "Reset Content";
            case TbsListener.ErrorCode.UNZIP_IO_ERROR /* 206 */:
                return "Partial Content";
            default:
                switch (i) {
                    case 300:
                        return "Multiple Choices";
                    case 301:
                        return "Moved Permanently";
                    case TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER_THIRDPARTY /* 302 */:
                        return "Temporary Redirect";
                    case TbsListener.ErrorCode.ERROR_UNMATCH_TBSCORE_VER /* 303 */:
                        return "See Other";
                    case TbsListener.ErrorCode.ERROR_HOST_UNAVAILABLE /* 304 */:
                        return "Not Modified";
                    case 305:
                        return "Use Proxy";
                    default:
                        switch (i) {
                            case TbsListener.ErrorCode.INFO_CODE_BASE /* 400 */:
                                return "Bad Request";
                            case 401:
                                return "Unauthorized";
                            case TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_OUTER /* 402 */:
                                return "Payment Required";
                            case TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR /* 403 */:
                                return "Forbidden";
                            case TbsListener.ErrorCode.INFO_DISABLE_X5 /* 404 */:
                                return "Not Found";
                            case TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_TBS /* 405 */:
                                return "Method Not Allowed";
                            case TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_OLD /* 406 */:
                                return "Not Acceptable";
                            case TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_X5 /* 407 */:
                                return "Proxy Authentication Required";
                            case TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH /* 408 */:
                                return "Request Time-Out";
                            case TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_AVAILABLE /* 409 */:
                                return "Conflict";
                            case TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_NOTAVAILABLE /* 410 */:
                                return "Gone";
                            case TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_FINAL_REASON /* 411 */:
                                return "Length Required";
                            case TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITHOUT_FUSION_DEX /* 412 */:
                                return "Precondition Failed";
                            case TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITH_FUSION_DEX /* 413 */:
                                return "Request Entity Too Large";
                            case TbsListener.ErrorCode.INFO_SDKINIT_IS_SYS_FORCED /* 414 */:
                                return "Request-URI Too Large";
                            case TbsListener.ErrorCode.INFO_INITX5_FALSE_DEFAULT /* 415 */:
                                return "Unsupported Media Type";
                            default:
                                switch (i) {
                                    case 500:
                                        return "Internal Server Error";
                                    case TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_COUNTS /* 501 */:
                                        return "Not Implemented";
                                    case TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_ISNOTX5CORE /* 502 */:
                                        return "Bad Gateway";
                                    case TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_SUCCESS /* 503 */:
                                        return "Service Unavailable";
                                    case TbsListener.ErrorCode.INFO_CODE_MINIQB_STARTMINIQBTOLOADURL_FAILED /* 504 */:
                                        return "Gateway Timeout";
                                    case TbsListener.ErrorCode.INFO_CODE_FILEREADER_OPENFILEREADER_COUNTS /* 505 */:
                                        return "HTTP Version Not Supported";
                                    default:
                                        return "";
                                }
                        }
                }
        }
    }

    public abstract String a(String str, String str2);

    public abstract boolean b();

    public abstract List<i.b> c();

    public abstract InputStream d();

    public abstract String e();

    public abstract String f();

    public f g() {
        return this.f2148b;
    }

    protected i.b a(String str) {
        List<i.b> list;
        if (str != null && (list = this.f2147a) != null && list.size() > 0) {
            for (i.b bVar : this.f2147a) {
                if (str.equals(bVar.f2187a)) {
                    return bVar;
                }
            }
        }
        return null;
    }
}
