package android.support.v7.widget;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.database.DataSetObservable;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import android.util.Xml;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: classes.dex */
class e extends DataSetObservable {
    static final String LOG_TAG = "e";
    private static final Object aeJ = new Object();
    private static final Map<String, e> aeK = new HashMap();
    private Intent Ji;
    private final Object aeL;
    private final List<a> aeM;
    private final List<c> aeN;
    final String aeO;
    private b aeP;
    private int aeQ;
    boolean aeR;
    private boolean aeS;
    private boolean aeT;
    private boolean aeU;
    private d aeV;
    final Context mContext;

    public interface b {
        void a(Intent intent, List<a> list, List<c> list2);
    }

    public interface d {
        boolean a(e eVar, Intent intent);
    }

    public int mp() {
        int size;
        synchronized (this.aeL) {
            ms();
            size = this.aeM.size();
        }
        return size;
    }

    public ResolveInfo dq(int i) {
        ResolveInfo resolveInfo;
        synchronized (this.aeL) {
            ms();
            resolveInfo = this.aeM.get(i).resolveInfo;
        }
        return resolveInfo;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public int b(ResolveInfo resolveInfo) {
        synchronized (this.aeL) {
            ms();
            List<a> list = this.aeM;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (list.get(i).resolveInfo == resolveInfo) {
                    return i;
                }
            }
            return -1;
        }
    }

    public Intent dr(int i) {
        synchronized (this.aeL) {
            if (this.Ji == null) {
                return null;
            }
            ms();
            a aVar = this.aeM.get(i);
            ComponentName componentName = new ComponentName(aVar.resolveInfo.activityInfo.packageName, aVar.resolveInfo.activityInfo.name);
            Intent intent = new Intent(this.Ji);
            intent.setComponent(componentName);
            if (this.aeV != null) {
                if (this.aeV.a(this, new Intent(intent))) {
                    return null;
                }
            }
            a(new c(componentName, System.currentTimeMillis(), 1.0f));
            return intent;
        }
    }

    public ResolveInfo mq() {
        synchronized (this.aeL) {
            ms();
            if (this.aeM.isEmpty()) {
                return null;
            }
            return this.aeM.get(0).resolveInfo;
        }
    }

    public void ds(int i) {
        synchronized (this.aeL) {
            ms();
            a aVar = this.aeM.get(i);
            a aVar2 = this.aeM.get(0);
            a(new c(new ComponentName(aVar.resolveInfo.activityInfo.packageName, aVar.resolveInfo.activityInfo.name), System.currentTimeMillis(), aVar2 != null ? (aVar2.weight - aVar.weight) + 5.0f : 1.0f));
        }
    }

    private void mr() {
        if (!this.aeS) {
            throw new IllegalStateException("No preceding call to #readHistoricalData");
        }
        if (this.aeT) {
            this.aeT = false;
            if (TextUtils.isEmpty(this.aeO)) {
                return;
            }
            new AsyncTaskC0036e().executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new ArrayList(this.aeN), this.aeO);
        }
    }

    public int getHistorySize() {
        int size;
        synchronized (this.aeL) {
            ms();
            size = this.aeN.size();
        }
        return size;
    }

    private void ms() {
        boolean zMu = mu() | mv();
        mw();
        if (zMu) {
            mt();
            notifyChanged();
        }
    }

    private boolean mt() {
        if (this.aeP == null || this.Ji == null || this.aeM.isEmpty() || this.aeN.isEmpty()) {
            return false;
        }
        this.aeP.a(this.Ji, this.aeM, Collections.unmodifiableList(this.aeN));
        return true;
    }

    private boolean mu() {
        if (!this.aeU || this.Ji == null) {
            return false;
        }
        this.aeU = false;
        this.aeM.clear();
        List<ResolveInfo> listQueryIntentActivities = this.mContext.getPackageManager().queryIntentActivities(this.Ji, 0);
        int size = listQueryIntentActivities.size();
        for (int i = 0; i < size; i++) {
            this.aeM.add(new a(listQueryIntentActivities.get(i)));
        }
        return true;
    }

    private boolean mv() {
        if (!this.aeR || !this.aeT || TextUtils.isEmpty(this.aeO)) {
            return false;
        }
        this.aeR = false;
        this.aeS = true;
        mx();
        return true;
    }

    private boolean a(c cVar) {
        boolean zAdd = this.aeN.add(cVar);
        if (zAdd) {
            this.aeT = true;
            mw();
            mr();
            mt();
            notifyChanged();
        }
        return zAdd;
    }

    private void mw() {
        int size = this.aeN.size() - this.aeQ;
        if (size <= 0) {
            return;
        }
        this.aeT = true;
        for (int i = 0; i < size; i++) {
            this.aeN.remove(0);
        }
    }

    public static final class c {
        public final ComponentName aeW;
        public final long time;
        public final float weight;

        public c(String str, long j, float f) {
            this(ComponentName.unflattenFromString(str), j, f);
        }

        public c(ComponentName componentName, long j, float f) {
            this.aeW = componentName;
            this.time = j;
            this.weight = f;
        }

        public int hashCode() {
            ComponentName componentName = this.aeW;
            int iHashCode = componentName == null ? 0 : componentName.hashCode();
            long j = this.time;
            return ((((iHashCode + 31) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + Float.floatToIntBits(this.weight);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            ComponentName componentName = this.aeW;
            if (componentName == null) {
                if (cVar.aeW != null) {
                    return false;
                }
            } else if (!componentName.equals(cVar.aeW)) {
                return false;
            }
            return this.time == cVar.time && Float.floatToIntBits(this.weight) == Float.floatToIntBits(cVar.weight);
        }

        public String toString() {
            return "[; activity:" + this.aeW + "; time:" + this.time + "; weight:" + new BigDecimal(this.weight) + "]";
        }
    }

    public static final class a implements Comparable<a> {
        public final ResolveInfo resolveInfo;
        public float weight;

        public a(ResolveInfo resolveInfo) {
            this.resolveInfo = resolveInfo;
        }

        public int hashCode() {
            return Float.floatToIntBits(this.weight) + 31;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass() && Float.floatToIntBits(this.weight) == Float.floatToIntBits(((a) obj).weight);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return Float.floatToIntBits(aVar.weight) - Float.floatToIntBits(this.weight);
        }

        public String toString() {
            return "[resolveInfo:" + this.resolveInfo.toString() + "; weight:" + new BigDecimal(this.weight) + "]";
        }
    }

    private void mx() {
        try {
            FileInputStream fileInputStreamOpenFileInput = this.mContext.openFileInput(this.aeO);
            try {
                try {
                    try {
                        XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                        xmlPullParserNewPullParser.setInput(fileInputStreamOpenFileInput, "UTF-8");
                        for (int next = 0; next != 1 && next != 2; next = xmlPullParserNewPullParser.next()) {
                        }
                        if (!"historical-records".equals(xmlPullParserNewPullParser.getName())) {
                            throw new XmlPullParserException("Share records file does not start with historical-records tag.");
                        }
                        List<c> list = this.aeN;
                        list.clear();
                        while (true) {
                            int next2 = xmlPullParserNewPullParser.next();
                            if (next2 == 1) {
                                if (fileInputStreamOpenFileInput != null) {
                                    break;
                                } else {
                                    return;
                                }
                            } else if (next2 != 3 && next2 != 4) {
                                if (!"historical-record".equals(xmlPullParserNewPullParser.getName())) {
                                    throw new XmlPullParserException("Share records file not well-formed.");
                                }
                                list.add(new c(xmlPullParserNewPullParser.getAttributeValue(null, "activity"), Long.parseLong(xmlPullParserNewPullParser.getAttributeValue(null, "time")), Float.parseFloat(xmlPullParserNewPullParser.getAttributeValue(null, "weight"))));
                            }
                        }
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (IOException unused) {
                        }
                    } catch (Throwable th) {
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                } catch (XmlPullParserException e) {
                    Log.e(LOG_TAG, "Error reading historical recrod file: " + this.aeO, e);
                    if (fileInputStreamOpenFileInput == null) {
                    }
                }
            } catch (IOException e2) {
                Log.e(LOG_TAG, "Error reading historical recrod file: " + this.aeO, e2);
                if (fileInputStreamOpenFileInput == null) {
                }
            }
        } catch (FileNotFoundException unused3) {
        }
    }

    /* JADX INFO: renamed from: android.support.v7.widget.e$e, reason: collision with other inner class name */
    private final class AsyncTaskC0036e extends AsyncTask<Object, Void, Void> {
        AsyncTaskC0036e() {
        }

        /* JADX WARN: Code duplicated, block: B:46:0x0071 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Object... objArr) {
            List list = (List) objArr[0];
            String str = (String) objArr[1];
            try {
                FileOutputStream fileOutputStreamOpenFileOutput = e.this.mContext.openFileOutput(str, 0);
                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                try {
                    xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                    xmlSerializerNewSerializer.startDocument("UTF-8", true);
                    xmlSerializerNewSerializer.startTag(null, "historical-records");
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        c cVar = (c) list.remove(0);
                        xmlSerializerNewSerializer.startTag(null, "historical-record");
                        xmlSerializerNewSerializer.attribute(null, "activity", cVar.aeW.flattenToString());
                        xmlSerializerNewSerializer.attribute(null, "time", String.valueOf(cVar.time));
                        xmlSerializerNewSerializer.attribute(null, "weight", String.valueOf(cVar.weight));
                        xmlSerializerNewSerializer.endTag(null, "historical-record");
                    }
                    xmlSerializerNewSerializer.endTag(null, "historical-records");
                    xmlSerializerNewSerializer.endDocument();
                } catch (IllegalStateException e) {
                    Log.e(e.LOG_TAG, "Error writing historical record file: " + e.this.aeO, e);
                } catch (IOException e2) {
                    Log.e(e.LOG_TAG, "Error writing historical record file: " + e.this.aeO, e2);
                } catch (IllegalArgumentException e3) {
                    Log.e(e.LOG_TAG, "Error writing historical record file: " + e.this.aeO, e3);
                } finally {
                    e.this.aeR = true;
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException unused) {
                        }
                    }
                }
                return null;
            } catch (FileNotFoundException e4) {
                Log.e(e.LOG_TAG, "Error writing historical record file: " + str, e4);
                return null;
            }
        }
    }
}
