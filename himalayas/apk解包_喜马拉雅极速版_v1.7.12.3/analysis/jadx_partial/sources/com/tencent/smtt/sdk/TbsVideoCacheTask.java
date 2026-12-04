package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Bundle;
import com.tencent.smtt.export.external.DexLoader;

/* JADX INFO: loaded from: classes.dex */
public class TbsVideoCacheTask {
    public static final String KEY_VIDEO_CACHE_PARAM_FILENAME = "filename";
    public static final String KEY_VIDEO_CACHE_PARAM_FOLDERPATH = "folderPath";
    public static final String KEY_VIDEO_CACHE_PARAM_HEADER = "header";
    public static final String KEY_VIDEO_CACHE_PARAM_URL = "url";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f3650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TbsVideoCacheListener f3651b;
    private String e;
    private String f;
    private boolean c = false;
    private bi d = null;
    private Object g = null;

    public TbsVideoCacheTask(Context context, Bundle bundle, TbsVideoCacheListener tbsVideoCacheListener) {
        this.f3650a = null;
        this.f3651b = null;
        this.f3650a = context;
        this.f3651b = tbsVideoCacheListener;
        if (bundle != null) {
            this.e = bundle.getString(com.ximalaya.ting.android.host.xdcs.a.b.TASK_ID);
            this.f = bundle.getString(KEY_VIDEO_CACHE_PARAM_URL);
        }
        a(bundle);
    }

    private void a(Bundle bundle) {
        TbsVideoCacheListener tbsVideoCacheListener;
        String str;
        DexLoader dexLoaderB;
        if (this.d == null) {
            s.a(true).a(this.f3650a, false, false);
            bn bnVarA = s.a(true).a();
            if (bnVarA != null) {
                dexLoaderB = bnVarA.b();
            } else {
                this.f3651b.onVideoDownloadError(this, -1, "init engine error!", null);
                dexLoaderB = null;
            }
            if (dexLoaderB != null) {
                this.d = new bi(dexLoaderB);
            } else {
                this.f3651b.onVideoDownloadError(this, -1, "Java dexloader invalid!", null);
            }
        }
        bi biVar = this.d;
        if (biVar != null) {
            this.g = biVar.a(this.f3650a, this, bundle);
            if (this.g != null) {
                return;
            }
            tbsVideoCacheListener = this.f3651b;
            str = "init task error!";
        } else {
            tbsVideoCacheListener = this.f3651b;
            if (tbsVideoCacheListener == null) {
                return;
            } else {
                str = "init error!";
            }
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, str, null);
    }

    public long getContentLength() {
        bi biVar = this.d;
        if (biVar != null && this.g != null) {
            return biVar.d();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f3651b;
        if (tbsVideoCacheListener == null) {
            return 0L;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getContentLength failed, init uncompleted!", null);
        return 0L;
    }

    public int getDownloadedSize() {
        bi biVar = this.d;
        if (biVar != null && this.g != null) {
            return biVar.e();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f3651b;
        if (tbsVideoCacheListener == null) {
            return 0;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getDownloadedSize failed, init uncompleted!", null);
        return 0;
    }

    public int getProgress() {
        bi biVar = this.d;
        if (biVar != null && this.g != null) {
            return biVar.f();
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f3651b;
        if (tbsVideoCacheListener == null) {
            return 0;
        }
        tbsVideoCacheListener.onVideoDownloadError(this, -1, "getProgress failed, init uncompleted!", null);
        return 0;
    }

    public String getTaskID() {
        return this.e;
    }

    public String getTaskUrl() {
        return this.f;
    }

    public void pauseTask() {
        bi biVar = this.d;
        if (biVar != null && this.g != null) {
            biVar.a();
            return;
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f3651b;
        if (tbsVideoCacheListener != null) {
            tbsVideoCacheListener.onVideoDownloadError(this, -1, "pauseTask failed, init uncompleted!", null);
        }
    }

    public void removeTask(boolean z) {
        bi biVar = this.d;
        if (biVar != null && this.g != null) {
            biVar.a(z);
            return;
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f3651b;
        if (tbsVideoCacheListener != null) {
            tbsVideoCacheListener.onVideoDownloadError(this, -1, "removeTask failed, init uncompleted!", null);
        }
    }

    public void resumeTask() {
        bi biVar = this.d;
        if (biVar != null && this.g != null) {
            biVar.b();
            return;
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f3651b;
        if (tbsVideoCacheListener != null) {
            tbsVideoCacheListener.onVideoDownloadError(this, -1, "resumeTask failed, init uncompleted!", null);
        }
    }

    public void stopTask() {
        bi biVar = this.d;
        if (biVar != null && this.g != null) {
            biVar.c();
            return;
        }
        TbsVideoCacheListener tbsVideoCacheListener = this.f3651b;
        if (tbsVideoCacheListener != null) {
            tbsVideoCacheListener.onVideoDownloadError(this, -1, "stopTask failed, init uncompleted!", null);
        }
    }
}
