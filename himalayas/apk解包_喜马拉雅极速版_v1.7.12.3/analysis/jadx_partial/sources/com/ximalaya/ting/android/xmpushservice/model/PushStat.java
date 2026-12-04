package com.ximalaya.ting.android.xmpushservice.model;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.c.a;
import com.umeng.analytics.pro.b;
import com.ximalaya.ting.android.xmpushservice.g;
import com.ximalaya.ting.android.xmutil.d;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class PushStat {
    private static final int MAX_POST_COUNT = 5;
    private static final int MAX_STAT_MSG_ID_SIZE = 20;
    static final ScheduledExecutorService mExecutor;
    private static Handler mStatHandler;
    private static List<StatModel> records = new CopyOnWriteArrayList();
    private Context mContext;
    private StatModel mModel = new StatModel();
    private String mMsgId;
    private String mProvider;
    private String recSrc;
    private String recTrack;

    static {
        HandlerThread handlerThread = new HandlerThread("push-stat");
        handlerThread.start();
        mStatHandler = new Handler(handlerThread.getLooper());
        mExecutor = Executors.newScheduledThreadPool(0, new ThreadFactory() { // from class: com.ximalaya.ting.android.xmpushservice.model.PushStat.2
            private AtomicInteger sCounter = new AtomicInteger(0);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable);
                thread.setName("push-stat-" + this.sCounter.getAndIncrement());
                return thread;
            }
        });
    }

    public static void init(Context context) {
        if (context != null) {
            String string = context.getSharedPreferences("xm_push", 0).getString("push_receive_stat_record", "");
            if (!TextUtils.isEmpty(string)) {
                try {
                    records.addAll((List) new Gson().fromJson(string, new a<List<StatModel>>() { // from class: com.ximalaya.ting.android.xmpushservice.model.PushStat.1
                    }.getType()));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            statLocalRecords(context);
        }
    }

    public PushStat(Context context, String str, String str2, String str3, String str4) {
        this.mContext = context;
        this.mMsgId = str;
        this.mProvider = str2;
        this.recSrc = str3;
        this.recTrack = str4;
        StatModel statModel = this.mModel;
        statModel.mMsgId = this.mMsgId;
        statModel.provider = this.mProvider;
        statModel.recSrc = str3;
        statModel.recTrack = str4;
    }

    public void statReceive(boolean z) {
        mStatHandler.post(new PushReceiveStat(z));
    }

    public void statReceive() {
        mStatHandler.post(new PushReceiveStat(false));
    }

    public void statClick() {
        mStatHandler.post(new PushClickStat());
    }

    public void save() {
        records.add(this.mModel);
        saveAll(this.mContext);
    }

    public static void statLocalRecords(Context context) {
        List<StatModel> list = records;
        if (list == null || list.size() <= 0) {
            return;
        }
        int size = records.size() <= 5 ? records.size() : 5;
        for (int i = 0; i < size; i++) {
            StatModel statModel = records.get(i);
            if (statModel != null) {
                postStatRecord(context, statModel, new PushStat(context, statModel.mMsgId, statModel.provider, statModel.recSrc, statModel.recTrack), (new Random().nextInt(600) + 1) * 1000);
            }
        }
    }

    private static void postStatRecord(final Context context, final StatModel statModel, PushStat pushStat, long j) {
        mExecutor.schedule(new Runnable() { // from class: com.ximalaya.ting.android.xmpushservice.model.PushStat.3
            @Override // java.lang.Runnable
            public void run() {
                PushStat.this.statReceive(true);
                PushStat.records.remove(statModel);
                PushStat.saveAll(context);
            }
        }, j, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void saveAll(Context context) {
        context.getSharedPreferences("xm_push", 0).edit().putString("push_receive_stat_record", new Gson().toJson(records)).apply();
    }

    public void makeStatSuccess() {
        List<StatModel> list = records;
        if (list == null) {
            d.e("PushStat", "error happend");
        } else {
            if (list.size() <= 0) {
                return;
            }
            records.remove(this.mModel);
            saveAll(this.mContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<String> getStatMsgId(String str) {
        Context context = this.mContext;
        if (context == null) {
            return null;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("xm_push", 0);
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(sharedPreferences.getString(str, "{}"));
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.optString(i));
            }
            return arrayList;
        } catch (Exception unused) {
            return arrayList;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveStatMsgId(List<String> list, String str) {
        if (this.mContext == null || list == null || list.isEmpty()) {
            return;
        }
        if (list.size() > 20) {
            list = list.subList(list.size() - 20, list.size());
        }
        this.mContext.getSharedPreferences("xm_push", 0).edit().putString(str, new Gson().toJson(list)).apply();
    }

    private class PushReceiveStat implements Runnable {
        private boolean mIsBatch;

        public PushReceiveStat(boolean z) {
            this.mIsBatch = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            List statMsgId = PushStat.this.getStatMsgId("push_receive_stat_msg_id");
            if (statMsgId == null || !statMsgId.contains(PushStat.this.mMsgId)) {
                android.support.v4.f.a aVar = new android.support.v4.f.a();
                aVar.put("msgId", PushStat.this.mMsgId);
                aVar.put(b.L, PushStat.this.mProvider);
                if (!TextUtils.isEmpty(PushStat.this.recSrc)) {
                    aVar.put("recSrc", PushStat.this.recSrc);
                }
                if (!TextUtils.isEmpty(PushStat.this.recTrack)) {
                    aVar.put("recTrack", PushStat.this.recTrack);
                }
                aVar.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, g.asf().genSignature(PushStat.this.mContext, aVar));
                try {
                    if (g.asf().pushReceive(aVar).getInt("ret") == 0) {
                        d.d("PushStat", "stat success");
                        if (statMsgId == null) {
                            statMsgId = new ArrayList();
                        }
                        statMsgId.add(PushStat.this.mMsgId);
                        PushStat.this.saveStatMsgId(statMsgId, "push_receive_stat_msg_id");
                        PushStat.this.makeStatSuccess();
                    }
                    if (this.mIsBatch) {
                        return;
                    }
                    PushStat.statLocalRecords(PushStat.this.mContext);
                } catch (JSONException e) {
                    e.printStackTrace();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    private class PushClickStat implements Runnable {
        private PushClickStat() {
        }

        @Override // java.lang.Runnable
        public void run() {
            List statMsgId = PushStat.this.getStatMsgId("push_click_stat_msg_id");
            if (statMsgId == null || !statMsgId.contains(PushStat.this.mMsgId)) {
                android.support.v4.f.a aVar = new android.support.v4.f.a();
                aVar.put("msgId", PushStat.this.mMsgId);
                aVar.put(b.L, PushStat.this.mProvider);
                if (!TextUtils.isEmpty(PushStat.this.recSrc)) {
                    aVar.put("recSrc", PushStat.this.recSrc);
                }
                if (!TextUtils.isEmpty(PushStat.this.recTrack)) {
                    aVar.put("recTrack", PushStat.this.recTrack);
                }
                aVar.put(com.ximalaya.ting.android.hybridview.e.a.a.cIe, g.asf().genSignature(PushStat.this.mContext, aVar));
                try {
                    if (g.asf().pushClick(aVar).getInt("ret") == 0) {
                        d.d("PushStat", "stat success");
                        if (statMsgId == null) {
                            statMsgId = new ArrayList();
                        }
                        statMsgId.add(PushStat.this.mMsgId);
                        PushStat.this.saveStatMsgId(statMsgId, "push_click_stat_msg_id");
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    private static class StatModel {
        private long bid;
        public String mMsgId;
        public String provider;
        public String recSrc;
        public String recTrack;

        private StatModel() {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return TextUtils.equals(this.mMsgId, ((StatModel) obj).mMsgId);
        }

        public int hashCode() {
            String str = this.mMsgId;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }
    }
}
