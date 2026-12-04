package com.ta.utdid2.c.a;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private static final Object c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private File f3354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f3355b = new Object();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private HashMap<File, a> f20a = new HashMap<>();

    public d(String str) {
        if (str != null && str.length() > 0) {
            this.f3354a = new File(str);
            return;
        }
        throw new RuntimeException("Directory can not be empty");
    }

    private File a(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException("File " + str + " contains a path separator");
    }

    private File a() {
        File file;
        synchronized (this.f3355b) {
            file = this.f3354a;
        }
        return file;
    }

    private File b(String str) {
        return a(a(), String.valueOf(str) + ".xml");
    }

    /* JADX WARN: Code duplicated, block: B:111:0x00c9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x00cf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x006e A[EXC_TOP_SPLITTER, PHI: r0 r2
      0x006e: PHI (r0v22 java.util.HashMap) = (r0v11 java.util.HashMap), (r0v21 java.util.HashMap), (r0v23 java.util.HashMap) binds: [B:38:0x006c, B:45:0x007a, B:49:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x006e: PHI (r2v13 java.io.FileInputStream) = (r2v6 java.io.FileInputStream), (r2v12 java.io.FileInputStream), (r2v14 java.io.FileInputStream) binds: [B:38:0x006c, B:45:0x007a, B:49:0x0080] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c1 A[Catch: Throwable -> 0x00d3, TRY_ENTER, TRY_LEAVE, TryCatch #16 {Throwable -> 0x00d3, blocks: (B:23:0x004c, B:76:0x00c1), top: B:108:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:90:0x00d9 A[Catch: all -> 0x00f3, TRY_ENTER, TryCatch #13 {all -> 0x00f3, blocks: (B:90:0x00d9, B:94:0x00f1, B:91:0x00dd, B:93:0x00e7), top: B:113:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x00dd A[Catch: all -> 0x00f3, TryCatch #13 {all -> 0x00f3, blocks: (B:90:0x00d9, B:94:0x00f1, B:91:0x00dd, B:93:0x00e7), top: B:113:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x00e7 A[Catch: all -> 0x00f3, TryCatch #13 {all -> 0x00f3, blocks: (B:90:0x00d9, B:94:0x00f1, B:91:0x00dd, B:93:0x00e7), top: B:113:0x00d7 }] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public b a(String str, int i) throws Throwable {
        HashMap map;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        FileInputStream fileInputStream3;
        IOException e;
        FileNotFoundException e2;
        File fileB = b(str);
        synchronized (c) {
            a aVar = this.f20a.get(fileB);
            if (aVar != null && !aVar.c()) {
                return aVar;
            }
            File fileA = a(fileB);
            if (fileA.exists()) {
                fileB.delete();
                fileA.renameTo(fileB);
            }
            if (fileB.exists()) {
                fileB.canRead();
            }
            HashMap mapA = null;
            mapA = null;
            mapA = null;
            mapA = null;
            mapA = null;
            fileInputStream = null;
            fileInputStream = null;
            mapA = null;
            FileInputStream fileInputStream4 = null;
            mapA = null;
            FileInputStream fileInputStream5 = null;
            mapA = null;
            if (fileB.exists()) {
                try {
                    try {
                        if (fileB.canRead()) {
                            try {
                                fileInputStream = new FileInputStream(fileB);
                                try {
                                    mapA = e.a(fileInputStream);
                                    fileInputStream.close();
                                    fileInputStream.close();
                                } catch (FileNotFoundException e3) {
                                    e = e3;
                                    HashMap map2 = mapA;
                                    fileInputStream4 = fileInputStream;
                                    map = map2;
                                    e.printStackTrace();
                                    if (fileInputStream4 != null) {
                                        try {
                                            fileInputStream4.close();
                                        } catch (Throwable unused) {
                                        }
                                    }
                                    synchronized (c) {
                                        try {
                                            if (aVar != null) {
                                                aVar.a(map);
                                            } else {
                                                aVar = this.f20a.get(fileB);
                                                if (aVar == null) {
                                                    aVar = new a(fileB, i, map);
                                                    this.f20a.put(fileB, aVar);
                                                }
                                            }
                                            return aVar;
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                } catch (IOException e4) {
                                    e = e4;
                                    HashMap map3 = mapA;
                                    fileInputStream4 = fileInputStream;
                                    map = map3;
                                    e.printStackTrace();
                                    if (fileInputStream4 != null) {
                                        fileInputStream4.close();
                                    }
                                    synchronized (c) {
                                        if (aVar != null) {
                                            aVar.a(map);
                                        } else {
                                            aVar = this.f20a.get(fileB);
                                            if (aVar == null) {
                                                aVar = new a(fileB, i, map);
                                                this.f20a.put(fileB, aVar);
                                            }
                                        }
                                        return aVar;
                                    }
                                } catch (XmlPullParserException unused2) {
                                    try {
                                        fileInputStream3 = new FileInputStream(fileB);
                                        try {
                                            try {
                                                byte[] bArr = new byte[fileInputStream3.available()];
                                                fileInputStream3.read(bArr);
                                                new String(bArr, 0, bArr.length, "UTF-8");
                                            } catch (Throwable th2) {
                                                th = th2;
                                                fileInputStream2 = fileInputStream3;
                                                if (fileInputStream2 != null) {
                                                    try {
                                                        fileInputStream2.close();
                                                    } catch (Throwable unused3) {
                                                    }
                                                }
                                                throw th;
                                            }
                                        } catch (FileNotFoundException e5) {
                                            e2 = e5;
                                            e2.printStackTrace();
                                            if (fileInputStream3 != null) {
                                                fileInputStream3.close();
                                            }
                                            if (fileInputStream3 != null) {
                                                fileInputStream3.close();
                                            }
                                            map = mapA;
                                            synchronized (c) {
                                                if (aVar != null) {
                                                    aVar.a(map);
                                                } else {
                                                    aVar = this.f20a.get(fileB);
                                                    if (aVar == null) {
                                                        aVar = new a(fileB, i, map);
                                                        this.f20a.put(fileB, aVar);
                                                    }
                                                }
                                                return aVar;
                                            }
                                        } catch (IOException e6) {
                                            e = e6;
                                            e.printStackTrace();
                                            if (fileInputStream3 != null) {
                                                fileInputStream3.close();
                                                if (fileInputStream3 != null) {
                                                    fileInputStream3.close();
                                                }
                                            } else if (fileInputStream3 != null) {
                                                fileInputStream3.close();
                                            }
                                            map = mapA;
                                            synchronized (c) {
                                                if (aVar != null) {
                                                    aVar.a(map);
                                                } else {
                                                    aVar = this.f20a.get(fileB);
                                                    if (aVar == null) {
                                                        aVar = new a(fileB, i, map);
                                                        this.f20a.put(fileB, aVar);
                                                    }
                                                }
                                                return aVar;
                                            }
                                        }
                                    } catch (FileNotFoundException e7) {
                                        fileInputStream3 = fileInputStream;
                                        e2 = e7;
                                    } catch (IOException e8) {
                                        fileInputStream3 = fileInputStream;
                                        e = e8;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        fileInputStream2 = fileInputStream;
                                        if (fileInputStream2 != null) {
                                            fileInputStream2.close();
                                        }
                                        throw th;
                                    }
                                    try {
                                        fileInputStream3.close();
                                    } catch (Throwable th4) {
                                        th = th4;
                                        fileInputStream5 = fileInputStream3;
                                        if (fileInputStream5 != null) {
                                            try {
                                                fileInputStream5.close();
                                            } catch (Throwable unused4) {
                                            }
                                        }
                                        throw th;
                                    }
                                    if (fileInputStream3 != null) {
                                        fileInputStream3.close();
                                    }
                                    map = mapA;
                                    synchronized (c) {
                                        if (aVar != null) {
                                            aVar.a(map);
                                        } else {
                                            aVar = this.f20a.get(fileB);
                                            if (aVar == null) {
                                                aVar = new a(fileB, i, map);
                                                this.f20a.put(fileB, aVar);
                                            }
                                        }
                                        return aVar;
                                    }
                                } catch (Exception e9) {
                                    e = e9;
                                    HashMap map4 = mapA;
                                    fileInputStream4 = fileInputStream;
                                    map = map4;
                                    e.printStackTrace();
                                    if (fileInputStream4 != null) {
                                        fileInputStream4.close();
                                    }
                                    synchronized (c) {
                                        if (aVar != null) {
                                            aVar.a(map);
                                        } else {
                                            aVar = this.f20a.get(fileB);
                                            if (aVar == null) {
                                                aVar = new a(fileB, i, map);
                                                this.f20a.put(fileB, aVar);
                                            }
                                        }
                                        return aVar;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    fileInputStream5 = fileInputStream;
                                    if (fileInputStream5 != null) {
                                        fileInputStream5.close();
                                    }
                                    throw th;
                                }
                            } catch (FileNotFoundException e10) {
                                e = e10;
                                map = null;
                            } catch (IOException e11) {
                                e = e11;
                                map = null;
                            } catch (XmlPullParserException unused5) {
                                fileInputStream = null;
                            } catch (Exception e12) {
                                e = e12;
                                map = null;
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } catch (Throwable unused6) {
                }
                map = mapA;
            } else {
                map = mapA;
            }
            synchronized (c) {
                if (aVar != null) {
                    aVar.a(map);
                } else {
                    aVar = this.f20a.get(fileB);
                    if (aVar == null) {
                        aVar = new a(fileB, i, map);
                        this.f20a.put(fileB, aVar);
                    }
                }
            }
            return aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static File a(File file) {
        return new File(String.valueOf(file.getPath()) + ".bak");
    }

    private static final class a implements b {
        private static final Object d = new Object();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakHashMap<b.InterfaceC0155b, Object> f3356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final File f3357b;
        private final int c;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private final File f21c;

        /* JADX INFO: renamed from: c, reason: collision with other field name */
        private Map f22c;
        private boolean k = false;

        a(File file, int i, Map map) {
            this.f3357b = file;
            this.f21c = d.a(file);
            this.c = i;
            this.f22c = map == null ? new HashMap() : map;
            this.f3356a = new WeakHashMap<>();
        }

        @Override // com.ta.utdid2.c.a.b
        /* JADX INFO: renamed from: a */
        public boolean mo9a() {
            File file = this.f3357b;
            return file != null && new File(file.getAbsolutePath()).exists();
        }

        public void a(boolean z) {
            synchronized (this) {
                this.k = z;
            }
        }

        public boolean c() {
            boolean z;
            synchronized (this) {
                z = this.k;
            }
            return z;
        }

        public void a(Map map) {
            if (map != null) {
                synchronized (this) {
                    this.f22c = map;
                }
            }
        }

        @Override // com.ta.utdid2.c.a.b
        public Map<String, ?> getAll() {
            HashMap map;
            synchronized (this) {
                map = new HashMap(this.f22c);
            }
            return map;
        }

        @Override // com.ta.utdid2.c.a.b
        public String getString(String str, String str2) {
            String str3;
            synchronized (this) {
                str3 = (String) this.f22c.get(str);
                if (str3 == null) {
                    str3 = str2;
                }
            }
            return str3;
        }

        @Override // com.ta.utdid2.c.a.b
        public long getLong(String str, long j) {
            synchronized (this) {
                Long l = (Long) this.f22c.get(str);
                if (l != null) {
                    j = l.longValue();
                }
            }
            return j;
        }

        /* JADX INFO: renamed from: com.ta.utdid2.c.a.d$a$a, reason: collision with other inner class name */
        public final class C0156a implements b.a {
            private final Map<String, Object> d = new HashMap();
            private boolean l = false;

            public C0156a() {
            }

            @Override // com.ta.utdid2.c.a.b.a
            public b.a a(String str, String str2) {
                synchronized (this) {
                    this.d.put(str, str2);
                }
                return this;
            }

            @Override // com.ta.utdid2.c.a.b.a
            public b.a a(String str, int i) {
                synchronized (this) {
                    this.d.put(str, Integer.valueOf(i));
                }
                return this;
            }

            @Override // com.ta.utdid2.c.a.b.a
            public b.a a(String str, long j) {
                synchronized (this) {
                    this.d.put(str, Long.valueOf(j));
                }
                return this;
            }

            @Override // com.ta.utdid2.c.a.b.a
            public b.a a(String str, float f) {
                synchronized (this) {
                    this.d.put(str, Float.valueOf(f));
                }
                return this;
            }

            @Override // com.ta.utdid2.c.a.b.a
            public b.a a(String str, boolean z) {
                synchronized (this) {
                    this.d.put(str, Boolean.valueOf(z));
                }
                return this;
            }

            @Override // com.ta.utdid2.c.a.b.a
            public b.a a(String str) {
                synchronized (this) {
                    this.d.put(str, this);
                }
                return this;
            }

            @Override // com.ta.utdid2.c.a.b.a
            public b.a b() {
                synchronized (this) {
                    this.l = true;
                }
                return this;
            }

            /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
            @Override // com.ta.utdid2.c.a.b.a
            public boolean commit() {
                boolean z;
                ArrayList arrayList;
                HashSet<b.InterfaceC0155b> hashSet;
                boolean zD;
                synchronized (d.c) {
                    z = a.this.f3356a.size() > 0;
                    arrayList = null;
                    if (z) {
                        arrayList = new ArrayList();
                        hashSet = new HashSet(a.this.f3356a.keySet());
                    } else {
                        hashSet = null;
                    }
                    synchronized (this) {
                        if (this.l) {
                            a.this.f22c.clear();
                            this.l = false;
                        }
                        for (Map.Entry<String, Object> entry : this.d.entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if (value == this) {
                                a.this.f22c.remove(key);
                            } else {
                                a.this.f22c.put(key, value);
                            }
                            if (z) {
                                arrayList.add(key);
                            }
                        }
                        this.d.clear();
                    }
                    zD = a.this.d();
                    if (zD) {
                        a.this.a(true);
                    }
                }
                if (z) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        String str = (String) arrayList.get(size);
                        for (b.InterfaceC0155b interfaceC0155b : hashSet) {
                            if (interfaceC0155b != null) {
                                interfaceC0155b.a(a.this, str);
                            }
                        }
                    }
                }
                return zD;
            }
        }

        @Override // com.ta.utdid2.c.a.b
        public b.a a() {
            return new C0156a();
        }

        private FileOutputStream a(File file) {
            try {
                return new FileOutputStream(file);
            } catch (FileNotFoundException unused) {
                if (!file.getParentFile().mkdir()) {
                    return null;
                }
                try {
                    return new FileOutputStream(file);
                } catch (FileNotFoundException unused2) {
                    return null;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean d() {
            if (this.f3357b.exists()) {
                if (!this.f21c.exists()) {
                    if (!this.f3357b.renameTo(this.f21c)) {
                        return false;
                    }
                } else {
                    this.f3357b.delete();
                }
            }
            try {
                FileOutputStream fileOutputStreamA = a(this.f3357b);
                if (fileOutputStreamA == null) {
                    return false;
                }
                e.a(this.f22c, fileOutputStreamA);
                fileOutputStreamA.close();
                this.f21c.delete();
                return true;
            } catch (IOException | XmlPullParserException unused) {
                if (this.f3357b.exists()) {
                    this.f3357b.delete();
                }
                return false;
            }
        }
    }
}
