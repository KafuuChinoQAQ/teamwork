package com.ximalaya.ting.android.host.c;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.sina.weibo.sdk.auth.Oauth2AccessToken;
import com.ximalaya.ting.android.encryptservice.EncryptUtil;
import com.ximalaya.ting.android.host.MainApplication;
import com.ximalaya.ting.android.host.manager.statistic.UserOneDataOperatingSPContentProvider;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class p {
    private static SimpleDateFormat bTU = new SimpleDateFormat("yyyyMMdd", Locale.getDefault());
    ExecutorService bUz = Executors.newSingleThreadExecutor();

    private static class a {
        private static final p bUC = new p();
    }

    public static p RD() {
        return a.bUC;
    }

    public void g(final Context context, final long j) {
        this.bUz.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.c.p.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String strCW = p.this.cW(context);
                    String str = p.bTU.format(Long.valueOf(j));
                    e.log("保存服务器时间==localDate=" + strCW + "  curServiceTime=" + str);
                    if (!TextUtils.equals(strCW, str)) {
                        UserOneDataOperatingSPContentProvider.d(context, "string", "listen_task_" + com.ximalaya.ting.android.host.manager.a.c.getUid(), "");
                    }
                    UserOneDataOperatingSPContentProvider.d(context, "long", "listen_task_service_time", Long.valueOf(j));
                    UserOneDataOperatingSPContentProvider.d(context, "long", "listen_task_elapsedrealtime", Long.valueOf(SystemClock.elapsedRealtime()));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public void cU(final Context context) {
        this.bUz.execute(new Runnable() { // from class: com.ximalaya.ting.android.host.c.p.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    UserOneDataOperatingSPContentProvider.d(context, "long", "listen_task_service_time", 0L);
                    UserOneDataOperatingSPContentProvider.d(context, "long", "listen_task_elapsedrealtime", 0L);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public int cV(Context context) {
        try {
            String str = (String) UserOneDataOperatingSPContentProvider.c(context, "string", "listen_task_" + com.ximalaya.ting.android.host.manager.a.c.getUid() + "", "");
            String strCY = q.RH().cY(context);
            if (!TextUtils.isEmpty(str) && str.contains("@")) {
                String[] strArrSplit = str.split("@");
                if (strArrSplit.length >= 2 && strCY != null && strCY.equals(strArrSplit[0])) {
                    return q.ho(strArrSplit[1]);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public String cW(Context context) {
        try {
            return (String) UserOneDataOperatingSPContentProvider.c(context, "string", "listen_task_record_local_date", "");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void RE() {
        try {
            e.log("登录成功了===合并本地数据===");
            Context myApplicationContext = MainApplication.getMyApplicationContext();
            String str = (String) UserOneDataOperatingSPContentProvider.c(myApplicationContext, "string", "listen_task_" + com.ximalaya.ting.android.host.manager.a.c.getUid(), "");
            String strCY = q.RH().cY(myApplicationContext);
            String str2 = (String) UserOneDataOperatingSPContentProvider.c(myApplicationContext, "string", "listen_task_0", "");
            e.log("未登录时长: " + str2);
            e.log("已登录时长: " + str);
            long jHo = 0;
            if (!TextUtils.isEmpty(str2) && str2.contains("@")) {
                String[] strArrSplit = str2.split("@");
                if (strArrSplit.length >= 2 && strCY != null && strCY.equals(strArrSplit[0])) {
                    jHo = q.ho(strArrSplit[1]);
                }
                e.log("删除未登录时长记录");
                UserOneDataOperatingSPContentProvider.d(myApplicationContext, "string", "listen_task_0", "");
            }
            if (!TextUtils.isEmpty(str) && str.contains("@")) {
                String[] strArrSplit2 = str.split("@");
                if (strArrSplit2.length >= 2 && strCY != null && strCY.equals(strArrSplit2[0])) {
                    jHo += (long) q.ho(strArrSplit2[1]);
                }
            }
            e.log("登录后合并时长: " + jHo);
            UserOneDataOperatingSPContentProvider.d(myApplicationContext, "string", "listen_task_" + com.ximalaya.ting.android.host.manager.a.c.getUid(), strCY + "@" + jHo);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public JSONObject cX(Context context) {
        HashMap map = new HashMap();
        map.put("currentTimeMillis", q.RH().cZ(context) + "");
        map.put("listenTime", cV(context) + "");
        map.put(Oauth2AccessToken.KEY_UID, com.ximalaya.ting.android.host.manager.a.c.getUid() + "");
        map.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, EncryptUtil.bH(context).d(context, map));
        try {
            return new JSONObject(map);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
