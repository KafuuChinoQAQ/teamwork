package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class bw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile bw f4537a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f181a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private bv f182a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final HashMap<String, bu> f184a = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private ThreadPoolExecutor f185a = new ThreadPoolExecutor(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final ArrayList<a> f183a = new ArrayList<>();

    public static abstract class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private a f187a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f188a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private WeakReference<Context> f189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected String f4539b;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        protected bu f186a = null;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private Random f190a = new Random();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4538a = 0;

        public a(String str) {
            this.f188a = str;
        }

        public SQLiteDatabase a() {
            return this.f186a.getWritableDatabase();
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public Object mo139a() {
            return null;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public String m140a() {
            return this.f188a;
        }

        void a(Context context) {
            a aVar = this.f187a;
            if (aVar != null) {
                aVar.a(context, mo139a());
            }
            b(context);
        }

        public abstract void a(Context context, SQLiteDatabase sQLiteDatabase);

        public void a(Context context, Object obj) {
            bw.a(context).a(this);
        }

        void a(bu buVar, Context context) {
            this.f186a = buVar;
            this.f4539b = this.f186a.a();
            this.f189a = new WeakReference<>(context);
        }

        public void a(a aVar) {
            this.f187a = aVar;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m141a() {
            return this.f186a == null || TextUtils.isEmpty(this.f4539b) || this.f189a == null;
        }

        public void b(Context context) {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context context;
            WeakReference<Context> weakReference = this.f189a;
            if (weakReference == null || (context = weakReference.get()) == null || context.getFilesDir() == null || this.f186a == null || TextUtils.isEmpty(this.f188a)) {
                return;
            }
            File file = new File(this.f188a);
            v.a(context, new File(file.getParentFile(), ax.b(file.getAbsolutePath())), new by(this, context));
        }
    }

    public static abstract class b<T> extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4540a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f191a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private List<String> f192a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String[] f193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<T> f4541b;
        private String c;
        private String d;
        private String e;

        public b(String str, List<String> list, String str2, String[] strArr, String str3, String str4, String str5, int i) {
            super(str);
            this.f4541b = new ArrayList();
            this.f192a = list;
            this.f191a = str2;
            this.f193a = strArr;
            this.c = str3;
            this.d = str4;
            this.e = str5;
            this.f4540a = i;
        }

        @Override // com.xiaomi.push.bw.a
        public SQLiteDatabase a() {
            return this.f186a.getReadableDatabase();
        }

        public abstract T a(Context context, Cursor cursor);

        @Override // com.xiaomi.push.bw.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            String[] strArr;
            this.f4541b.clear();
            List<String> list = this.f192a;
            if (list == null || list.size() <= 0) {
                strArr = null;
            } else {
                String[] strArr2 = new String[this.f192a.size()];
                this.f192a.toArray(strArr2);
                strArr = strArr2;
            }
            int i = this.f4540a;
            Cursor cursorQuery = sQLiteDatabase.query(this.f4539b, strArr, this.f191a, this.f193a, this.c, this.d, this.e, i > 0 ? String.valueOf(i) : null);
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                do {
                    T tA = a(context, cursorQuery);
                    if (tA != null) {
                        this.f4541b.add(tA);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
            }
            a(context, (List) this.f4541b);
        }

        public abstract void a(Context context, List<T> list);
    }

    public static class c extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ArrayList<a> f4542a;

        public c(String str, ArrayList<a> arrayList) {
            super(str);
            this.f4542a = new ArrayList<>();
            this.f4542a.addAll(arrayList);
        }

        @Override // com.xiaomi.push.bw.a
        public final void a(Context context) {
            super.a(context);
            for (a aVar : this.f4542a) {
                if (aVar != null) {
                    aVar.a(context);
                }
            }
        }

        @Override // com.xiaomi.push.bw.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            for (a aVar : this.f4542a) {
                if (aVar != null) {
                    aVar.a(context, sQLiteDatabase);
                }
            }
        }
    }

    public static class d extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f4543a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        protected String[] f194a;

        public d(String str, String str2, String[] strArr) {
            super(str);
            this.f4543a = str2;
            this.f194a = strArr;
        }

        @Override // com.xiaomi.push.bw.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.delete(this.f4539b, this.f4543a, this.f194a);
        }
    }

    public static class e extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ContentValues f4544a;

        public e(String str, ContentValues contentValues) {
            super(str);
            this.f4544a = contentValues;
        }

        @Override // com.xiaomi.push.bw.a
        public void a(Context context, SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.insert(this.f4539b, null, this.f4544a);
        }
    }

    private bw(Context context) {
        this.f181a = context;
    }

    private bu a(String str) {
        bu buVarA = this.f184a.get(str);
        if (buVarA == null) {
            synchronized (this.f184a) {
                if (buVarA == null) {
                    buVarA = this.f182a.a(this.f181a, str);
                    this.f184a.put(str, buVarA);
                }
            }
        }
        return buVarA;
    }

    public static bw a(Context context) {
        if (f4537a == null) {
            synchronized (bw.class) {
                if (f4537a == null) {
                    f4537a = new bw(context);
                }
            }
        }
        return f4537a;
    }

    private void a() {
        ai.a(this.f181a).b(new bx(this), com.xiaomi.push.service.ag.a(this.f181a).a(hl.StatDataProcessFrequency.a(), 5));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m138a(String str) {
        return a(str).a();
    }

    public void a(a aVar) {
        bu buVarA;
        if (aVar == null) {
            return;
        }
        if (this.f182a == null) {
            throw new IllegalStateException("should exec init method first!");
        }
        String strM140a = aVar.m140a();
        synchronized (this.f184a) {
            buVarA = this.f184a.get(strM140a);
            if (buVarA == null) {
                buVarA = this.f182a.a(this.f181a, strM140a);
                this.f184a.put(strM140a, buVarA);
            }
        }
        if (this.f185a.isShutdown()) {
            return;
        }
        aVar.a(buVarA, this.f181a);
        synchronized (this.f183a) {
            this.f183a.add(aVar);
            a();
        }
    }

    public void a(Runnable runnable) {
        if (this.f185a.isShutdown()) {
            return;
        }
        this.f185a.execute(runnable);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void a(ArrayList<a> arrayList) {
        if (this.f182a == null) {
            throw new IllegalStateException("should exec setDbHelperFactory method first!");
        }
        HashMap map = new HashMap();
        if (this.f185a.isShutdown()) {
            return;
        }
        for (a aVar : arrayList) {
            if (aVar.m141a()) {
                aVar.a(a(aVar.m140a()), this.f181a);
            }
            ArrayList arrayList2 = (ArrayList) map.get(aVar.m140a());
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(aVar.m140a(), arrayList2);
            }
            arrayList2.add(aVar);
        }
        for (String str : map.keySet()) {
            ArrayList arrayList3 = (ArrayList) map.get(str);
            if (arrayList3 != null && arrayList3.size() > 0) {
                c cVar = new c(str, arrayList3);
                cVar.a(((a) arrayList3.get(0)).f186a, this.f181a);
                this.f185a.execute(cVar);
            }
        }
    }

    public void b(a aVar) {
        bu buVarA;
        if (aVar == null) {
            return;
        }
        if (this.f182a == null) {
            throw new IllegalStateException("should exec init method first!");
        }
        String strM140a = aVar.m140a();
        synchronized (this.f184a) {
            buVarA = this.f184a.get(strM140a);
            if (buVarA == null) {
                buVarA = this.f182a.a(this.f181a, strM140a);
                this.f184a.put(strM140a, buVarA);
            }
        }
        if (this.f185a.isShutdown()) {
            return;
        }
        aVar.a(buVarA, this.f181a);
        a((Runnable) aVar);
    }
}
