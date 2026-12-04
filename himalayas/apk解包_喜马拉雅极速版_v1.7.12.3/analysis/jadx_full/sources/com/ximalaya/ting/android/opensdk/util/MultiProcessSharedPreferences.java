package com.ximalaya.ting.android.opensdk.util;

import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.UriMatcher;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.text.TextUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class MultiProcessSharedPreferences extends ContentProvider implements SharedPreferences {
    private static final Object cSo = new Object();
    private static String cSr;
    private static volatile Uri cSs;
    private boolean cSn;
    private final WeakHashMap<SharedPreferences.OnSharedPreferenceChangeListener, Object> cSp = new WeakHashMap<>();
    private BroadcastReceiver cSq;
    private UriMatcher cSt;
    private Context mContext;
    private String mName;

    private boolean fp(Context context) {
        try {
            return context.getPackageManager().isSafeMode();
        } catch (RuntimeException e) {
            if (l(e)) {
                return false;
            }
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fq(Context context) {
        if (cSs == null) {
            synchronized (this) {
                if (cSs == null) {
                    PackageInfo packageInfo = null;
                    try {
                        packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 8);
                    } catch (PackageManager.NameNotFoundException unused) {
                        com.ximalaya.ting.android.xmutil.d.e("cf_test", "多进程sharepreference发生崩溃：");
                    } catch (RuntimeException e) {
                        com.ximalaya.ting.android.xmutil.d.e("cf_test", "多进程sharepreference发生崩溃：");
                        if (!l(e)) {
                            throw e;
                        }
                    }
                    if (packageInfo != null && packageInfo.providers != null) {
                        for (ProviderInfo providerInfo : packageInfo.providers) {
                            if (providerInfo.name.equals(MultiProcessSharedPreferences.class.getName())) {
                                cSr = providerInfo.authority;
                                break;
                            }
                        }
                    }
                    if (cSr == null) {
                        throw new IllegalArgumentException("'AUTHORITY' initialize failed, Unable to find explicit provider class " + MultiProcessSharedPreferences.class.getName() + "; have you declared this provider in your AndroidManifest.xml?");
                    }
                    cSs = Uri.parse("content://" + cSr);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean l(Exception exc) {
        return (exc instanceof RuntimeException) && exc.getMessage() != null && exc.getMessage().contains("Package manager has died") && exc.getCause() != null && (exc.getCause() instanceof DeadObjectException);
    }

    public MultiProcessSharedPreferences() {
    }

    public MultiProcessSharedPreferences(Context context, String str) {
        this.mContext = context.getApplicationContext();
        this.mName = str;
        this.cSn = fp(this.mContext);
        fq(this.mContext);
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        Map<String, ?> map = (Map) b("getAll", null, null);
        return map != null ? map : new HashMap();
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        return (String) b("getString", str, str2);
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        return (Set) b("getString", str, set);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i) {
        return ((Integer) b("getInt", str, Integer.valueOf(i))).intValue();
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j) {
        return ((Long) b("getLong", str, Long.valueOf(j))).longValue();
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f) {
        return ((Float) b("getFloat", str, Float.valueOf(f))).floatValue();
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        return ((Boolean) b("getBoolean", str, Boolean.valueOf(z))).booleanValue();
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return ((Boolean) b("contains", str, null)).booleanValue();
    }

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return new b();
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        synchronized (this) {
            this.cSp.put(onSharedPreferenceChangeListener, cSo);
            if (this.cSq == null) {
                this.cSq = new BroadcastReceiver() { // from class: com.ximalaya.ting.android.opensdk.util.MultiProcessSharedPreferences.1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context, Intent intent) {
                        String stringExtra = intent.getStringExtra("name");
                        List list = (List) intent.getSerializableExtra("value");
                        if (!MultiProcessSharedPreferences.this.mName.equals(stringExtra) || list == null) {
                            return;
                        }
                        HashSet<SharedPreferences.OnSharedPreferenceChangeListener> hashSet = new HashSet(MultiProcessSharedPreferences.this.cSp.keySet());
                        for (int size = list.size() - 1; size >= 0; size--) {
                            String str = (String) list.get(size);
                            for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener2 : hashSet) {
                                if (onSharedPreferenceChangeListener2 != null) {
                                    onSharedPreferenceChangeListener2.onSharedPreferenceChanged(MultiProcessSharedPreferences.this, str);
                                }
                            }
                        }
                    }
                };
                try {
                    this.mContext.unregisterReceiver(this.cSq);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.mContext.registerReceiver(this.cSq, new IntentFilter(lM(this.mName)));
            }
        }
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        synchronized (this) {
            if (this.cSp != null) {
                this.cSp.remove(onSharedPreferenceChangeListener);
                if (this.cSp.isEmpty() && this.cSq != null) {
                    this.mContext.unregisterReceiver(this.cSq);
                }
            }
        }
    }

    public final class b implements SharedPreferences.Editor {
        private final Map<String, Object> cSv = new HashMap();
        private boolean cSw = false;

        public b() {
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String str, String str2) {
            synchronized (this) {
                this.cSv.put(str, str2);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
            synchronized (this) {
                this.cSv.put(str, set == null ? null : new HashSet(set));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String str, int i) {
            synchronized (this) {
                this.cSv.put(str, Integer.valueOf(i));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String str, long j) {
            synchronized (this) {
                this.cSv.put(str, Long.valueOf(j));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String str, float f) {
            synchronized (this) {
                this.cSv.put(str, Float.valueOf(f));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String str, boolean z) {
            synchronized (this) {
                this.cSv.put(str, Boolean.valueOf(z));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String str) {
            synchronized (this) {
                this.cSv.put(str, null);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            synchronized (this) {
                this.cSw = true;
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            setValue("apply");
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            return setValue("commit");
        }

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        private boolean setValue(String str) {
            boolean z;
            if (MultiProcessSharedPreferences.this.cSn) {
                return false;
            }
            try {
                MultiProcessSharedPreferences.this.fq(MultiProcessSharedPreferences.this.mContext);
                String[] strArr = {String.valueOf(this.cSw)};
                synchronized (this) {
                    Uri uriWithAppendedPath = Uri.withAppendedPath(Uri.withAppendedPath(MultiProcessSharedPreferences.cSs, MultiProcessSharedPreferences.this.mName), str);
                    ContentValues contentValuesD = c.d((HashMap) this.cSv);
                    ArrayList<String> arrayList = new ArrayList<>();
                    arrayList.addAll(this.cSv.keySet());
                    try {
                        try {
                            z = MultiProcessSharedPreferences.this.mContext.getContentResolver().update(uriWithAppendedPath, contentValuesD, null, strArr) > 0;
                            try {
                                Intent intent = new Intent(MultiProcessSharedPreferences.this.lM(MultiProcessSharedPreferences.this.mName));
                                intent.putExtra("name", MultiProcessSharedPreferences.this.mName);
                                intent.putStringArrayListExtra("value", arrayList);
                                MultiProcessSharedPreferences.this.mContext.sendBroadcast(intent);
                                this.cSv.clear();
                            } catch (IllegalArgumentException unused) {
                                this.cSv.clear();
                            } catch (RuntimeException e) {
                                e = e;
                                if (!MultiProcessSharedPreferences.this.l(e)) {
                                    throw e;
                                }
                                this.cSv.clear();
                                this.cSw = false;
                                return z;
                            }
                        } catch (Throwable th) {
                            this.cSv.clear();
                            this.cSw = false;
                            throw th;
                        }
                    } catch (IllegalArgumentException unused2) {
                        z = false;
                    } catch (RuntimeException e2) {
                        e = e2;
                        z = false;
                    }
                    this.cSw = false;
                    return z;
                }
            } catch (RuntimeException e3) {
                if (MultiProcessSharedPreferences.this.l(e3)) {
                    return false;
                }
                throw e3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String lM(String str) {
        return String.format("%1$s_%2$s", MultiProcessSharedPreferences.class.getName(), str);
    }

    private Object b(String str, String str2, Object obj) {
        Cursor cursorQuery;
        Bundle extras;
        if (this.cSn) {
            com.ximalaya.ting.android.xmutil.d.e("cf_test", "设备处于安全模式");
            return obj;
        }
        try {
            fq(this.mContext);
            Uri uriWithAppendedPath = Uri.withAppendedPath(Uri.withAppendedPath(cSs, this.mName), str);
            String[] strArr = new String[2];
            strArr[0] = str2;
            Object obj2 = null;
            strArr[1] = obj == null ? null : String.valueOf(obj);
            try {
                cursorQuery = this.mContext.getContentResolver().query(uriWithAppendedPath, null, null, strArr, null);
            } catch (SecurityException unused) {
                com.ximalaya.ting.android.xmutil.d.e("cf_test", "多进程sharepreference发生崩溃：");
                cursorQuery = null;
            } catch (RuntimeException e) {
                com.ximalaya.ting.android.xmutil.d.e("cf_test", "多进程sharepreference发生崩溃：");
                e.printStackTrace();
                if (l(e)) {
                    return obj;
                }
                throw e;
            }
            if (cursorQuery != null) {
                try {
                    extras = cursorQuery.getExtras();
                } catch (RuntimeException unused2) {
                    com.ximalaya.ting.android.xmutil.d.e("cf_test", "多进程sharepreference发生崩溃：");
                    extras = null;
                }
                if (extras != null) {
                    obj2 = extras.get("value");
                    extras.clear();
                }
                cursorQuery.close();
            }
            return obj2 != null ? obj2 : obj;
        } catch (RuntimeException e2) {
            com.ximalaya.ting.android.xmutil.d.e("cf_test", "多进程sharepreference发生崩溃：");
            e2.printStackTrace();
            if (l(e2)) {
                return obj;
            }
            throw e2;
        }
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        fq(getContext());
        this.cSt = new UriMatcher(-1);
        this.cSt.addURI(cSr, "*/getAll", 1);
        this.cSt.addURI(cSr, "*/getString", 2);
        this.cSt.addURI(cSr, "*/getInt", 3);
        this.cSt.addURI(cSr, "*/getLong", 4);
        this.cSt.addURI(cSr, "*/getFloat", 5);
        this.cSt.addURI(cSr, "*/getBoolean", 6);
        this.cSt.addURI(cSr, "*/contains", 7);
        this.cSt.addURI(cSr, "*/apply", 8);
        this.cSt.addURI(cSr, "*/commit", 9);
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        String str3;
        Thread.currentThread();
        Looper.getMainLooper().getThread();
        String str4 = uri.getPathSegments().get(0);
        String str5 = null;
        if (strArr2 != null) {
            str5 = strArr2[0];
            str3 = strArr2[1];
        } else {
            str3 = null;
        }
        SharedPreferences sharedPreferences = getContext().getSharedPreferences(str4, 0);
        Bundle bundle = new Bundle();
        switch (this.cSt.match(uri)) {
            case 1:
                bundle.putSerializable("value", (HashMap) sharedPreferences.getAll());
                break;
            case 2:
                bundle.putString("value", sharedPreferences.getString(str5, str3));
                break;
            case 3:
                bundle.putInt("value", sharedPreferences.getInt(str5, Integer.parseInt(str3)));
                break;
            case 4:
                bundle.putLong("value", sharedPreferences.getLong(str5, Long.parseLong(str3)));
                break;
            case 5:
                bundle.putFloat("value", sharedPreferences.getFloat(str5, Float.parseFloat(str3)));
                break;
            case 6:
                bundle.putBoolean("value", sharedPreferences.getBoolean(str5, Boolean.parseBoolean(str3)));
                break;
            case 7:
                bundle.putBoolean("value", sharedPreferences.contains(str5));
                break;
            default:
                throw new IllegalArgumentException("This is Unknown Uri：" + uri);
        }
        return new a(bundle);
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        throw new UnsupportedOperationException("No external call");
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException("No external insert");
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        throw new UnsupportedOperationException("No external delete");
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        ArrayList<String> arrayList;
        Map<String, ?> all;
        String str2 = uri.getPathSegments().get(0);
        SharedPreferences sharedPreferences = getContext().getSharedPreferences(str2, 0);
        int iMatch = this.cSt.match(uri);
        switch (iMatch) {
            case 8:
            case 9:
                WeakHashMap<SharedPreferences.OnSharedPreferenceChangeListener, Object> weakHashMap = this.cSp;
                int i = 1;
                boolean z = weakHashMap != null && weakHashMap.size() > 0;
                if (z) {
                    arrayList = new ArrayList<>();
                    all = sharedPreferences.getAll();
                } else {
                    arrayList = null;
                    all = null;
                }
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                if ((TextUtils.isEmpty(strArr[0]) ? null : Boolean.valueOf(Boolean.parseBoolean(strArr[0]))).booleanValue()) {
                    if (z && !all.isEmpty()) {
                        Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next().getKey());
                        }
                    }
                    editorEdit.clear();
                }
                for (Map.Entry<String, Object> entry : contentValues.valueSet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if ((value instanceof b) || value == null) {
                        editorEdit.remove(key);
                        if (z && all.containsKey(key)) {
                            arrayList.add(key);
                        }
                    } else if (z && (!all.containsKey(key) || (all.containsKey(key) && !value.equals(all.get(key))))) {
                        arrayList.add(key);
                    }
                    if (value instanceof String) {
                        editorEdit.putString(key, (String) value);
                    } else if (value instanceof Set) {
                        edit().putStringSet(key, (Set) value);
                    } else if (value instanceof Integer) {
                        editorEdit.putInt(key, ((Integer) value).intValue());
                    } else if (value instanceof Long) {
                        editorEdit.putLong(key, ((Long) value).longValue());
                    } else if (value instanceof Float) {
                        editorEdit.putFloat(key, ((Float) value).floatValue());
                    } else if (value instanceof Boolean) {
                        editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
                    }
                }
                switch (iMatch) {
                    case 8:
                        editorEdit.apply();
                        d(str2, arrayList);
                        break;
                    case 9:
                        if (editorEdit.commit()) {
                            d(str2, arrayList);
                            break;
                        }
                    default:
                        i = 0;
                        break;
                }
                contentValues.clear();
                return i;
            default:
                throw new IllegalArgumentException("This is Unknown Uri：" + uri);
        }
    }

    private void d(String str, ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction(lM(str));
        intent.setPackage(getContext().getPackageName());
        intent.putExtra("name", str);
        intent.putExtra("value", arrayList);
        getContext().sendBroadcast(intent);
    }

    private static class c {
        public static ContentValues d(HashMap<String, Object> map) {
            try {
                Constructor declaredConstructor = ContentValues.class.getDeclaredConstructor(HashMap.class);
                declaredConstructor.setAccessible(true);
                return (ContentValues) declaredConstructor.newInstance(map);
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            } catch (IllegalArgumentException e2) {
                throw new RuntimeException(e2);
            } catch (InstantiationException e3) {
                throw new RuntimeException(e3);
            } catch (NoSuchMethodException e4) {
                throw new RuntimeException(e4);
            } catch (InvocationTargetException e5) {
                throw new RuntimeException(e5);
            }
        }
    }

    private static final class a extends MatrixCursor {
        private Bundle Jd;

        public a(Bundle bundle) {
            super(new String[0], 0);
            this.Jd = bundle;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public Bundle getExtras() {
            return this.Jd;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        public Bundle respond(Bundle bundle) {
            this.Jd = bundle;
            return this.Jd;
        }
    }
}
