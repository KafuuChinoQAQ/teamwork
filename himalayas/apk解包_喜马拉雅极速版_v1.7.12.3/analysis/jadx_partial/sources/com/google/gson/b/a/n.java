package com.google.gson.b.a;

import com.google.gson.Gson;
import com.google.gson.q;
import com.google.gson.t;
import com.google.gson.v;
import com.google.gson.w;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    public static final v<Class> aSz = new v<Class>() { // from class: com.google.gson.b.a.n.1
        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, Class cls) throws IOException {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }

        @Override // com.google.gson.v
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public Class b(com.google.gson.d.a aVar) throws IOException {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }
    }.zg();
    public static final w aSA = a(Class.class, aSz);
    public static final v<BitSet> aSB = new v<BitSet>() { // from class: com.google.gson.b.a.n.12
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public BitSet b(com.google.gson.d.a aVar) throws IOException {
            BitSet bitSet = new BitSet();
            aVar.beginArray();
            com.google.gson.d.b bVarZw = aVar.zw();
            int i = 0;
            while (bVarZw != com.google.gson.d.b.END_ARRAY) {
                boolean zNextBoolean = true;
                switch (AnonymousClass29.aSg[bVarZw.ordinal()]) {
                    case 1:
                        if (aVar.nextInt() == 0) {
                            zNextBoolean = false;
                        }
                        break;
                    case 2:
                        zNextBoolean = aVar.nextBoolean();
                        break;
                    case 3:
                        String strNextString = aVar.nextString();
                        try {
                            if (Integer.parseInt(strNextString) == 0) {
                                zNextBoolean = false;
                            }
                        } catch (NumberFormatException unused) {
                            throw new t("Error: Expecting: bitset number value (1, 0), Found: " + strNextString);
                        }
                        break;
                    default:
                        throw new t("Invalid bitset value type: " + bVarZw);
                }
                if (zNextBoolean) {
                    bitSet.set(i);
                }
                i++;
                bVarZw = aVar.zw();
            }
            aVar.endArray();
            return bitSet;
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, BitSet bitSet) throws IOException {
            cVar.zD();
            int length = bitSet.length();
            for (int i = 0; i < length; i++) {
                cVar.C(bitSet.get(i) ? 1L : 0L);
            }
            cVar.zE();
        }
    }.zg();
    public static final w aSC = a(BitSet.class, aSB);
    public static final v<Boolean> aSD = new v<Boolean>() { // from class: com.google.gson.b.a.n.23
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public Boolean b(com.google.gson.d.a aVar) throws IOException {
            com.google.gson.d.b bVarZw = aVar.zw();
            if (bVarZw == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            if (bVarZw == com.google.gson.d.b.STRING) {
                return Boolean.valueOf(Boolean.parseBoolean(aVar.nextString()));
            }
            return Boolean.valueOf(aVar.nextBoolean());
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, Boolean bool) throws IOException {
            cVar.a(bool);
        }
    };
    public static final v<Boolean> aSE = new v<Boolean>() { // from class: com.google.gson.b.a.n.30
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public Boolean b(com.google.gson.d.a aVar) throws IOException {
            if (aVar.zw() == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            return Boolean.valueOf(aVar.nextString());
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, Boolean bool) throws IOException {
            cVar.cc(bool == null ? "null" : bool.toString());
        }
    };
    public static final w aSF = a(Boolean.TYPE, Boolean.class, aSD);
    public static final v<Number> aSG = new v<Number>() { // from class: com.google.gson.b.a.n.31
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(com.google.gson.d.a aVar) throws IOException {
            if (aVar.zw() == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            try {
                return Byte.valueOf((byte) aVar.nextInt());
            } catch (NumberFormatException e) {
                throw new t(e);
            }
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, Number number) throws IOException {
            cVar.b(number);
        }
    };
    public static final w aSH = a(Byte.TYPE, Byte.class, aSG);
    public static final v<Number> aSI = new v<Number>() { // from class: com.google.gson.b.a.n.32
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(com.google.gson.d.a aVar) throws IOException {
            if (aVar.zw() == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            try {
                return Short.valueOf((short) aVar.nextInt());
            } catch (NumberFormatException e) {
                throw new t(e);
            }
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, Number number) throws IOException {
            cVar.b(number);
        }
    };
    public static final w aSJ = a(Short.TYPE, Short.class, aSI);
    public static final v<Number> aSK = new v<Number>() { // from class: com.google.gson.b.a.n.33
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(com.google.gson.d.a aVar) throws IOException {
            if (aVar.zw() == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            try {
                return Integer.valueOf(aVar.nextInt());
            } catch (NumberFormatException e) {
                throw new t(e);
            }
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, Number number) throws IOException {
            cVar.b(number);
        }
    };
    public static final w aSL = a(Integer.TYPE, Integer.class, aSK);
    public static final v<AtomicInteger> aSM = new v<AtomicInteger>() { // from class: com.google.gson.b.a.n.34
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public AtomicInteger b(com.google.gson.d.a aVar) throws IOException {
            try {
                return new AtomicInteger(aVar.nextInt());
            } catch (NumberFormatException e) {
                throw new t(e);
            }
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, AtomicInteger atomicInteger) throws IOException {
            cVar.C(atomicInteger.get());
        }
    }.zg();
    public static final w aSN = a(AtomicInteger.class, aSM);
    public static final v<AtomicBoolean> aSO = new v<AtomicBoolean>() { // from class: com.google.gson.b.a.n.35
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public AtomicBoolean b(com.google.gson.d.a aVar) throws IOException {
            return new AtomicBoolean(aVar.nextBoolean());
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, AtomicBoolean atomicBoolean) throws IOException {
            cVar.bi(atomicBoolean.get());
        }
    }.zg();
    public static final w aSP = a(AtomicBoolean.class, aSO);
    public static final v<AtomicIntegerArray> aSQ = new v<AtomicIntegerArray>() { // from class: com.google.gson.b.a.n.2
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public AtomicIntegerArray b(com.google.gson.d.a aVar) throws IOException {
            ArrayList arrayList = new ArrayList();
            aVar.beginArray();
            while (aVar.hasNext()) {
                try {
                    arrayList.add(Integer.valueOf(aVar.nextInt()));
                } catch (NumberFormatException e) {
                    throw new t(e);
                }
            }
            aVar.endArray();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i = 0; i < size; i++) {
                atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, AtomicIntegerArray atomicIntegerArray) throws IOException {
            cVar.zD();
            int length = atomicIntegerArray.length();
            for (int i = 0; i < length; i++) {
                cVar.C(atomicIntegerArray.get(i));
            }
            cVar.zE();
        }
    }.zg();
    public static final w aSR = a(AtomicIntegerArray.class, aSQ);
    public static final v<Number> aSS = new v<Number>() { // from class: com.google.gson.b.a.n.3
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(com.google.gson.d.a aVar) throws IOException {
            if (aVar.zw() == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            try {
                return Long.valueOf(aVar.nextLong());
            } catch (NumberFormatException e) {
                throw new t(e);
            }
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, Number number) throws IOException {
            cVar.b(number);
        }
    };
    public static final v<Number> aST = new v<Number>() { // from class: com.google.gson.b.a.n.4
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(com.google.gson.d.a aVar) throws IOException {
            if (aVar.zw() == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            return Float.valueOf((float) aVar.nextDouble());
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, Number number) throws IOException {
            cVar.b(number);
        }
    };
    public static final v<Number> aSU = new v<Number>() { // from class: com.google.gson.b.a.n.5
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(com.google.gson.d.a aVar) throws IOException {
            if (aVar.zw() == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            return Double.valueOf(aVar.nextDouble());
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, Number number) throws IOException {
            cVar.b(number);
        }
    };
    public static final v<Number> aSV = new v<Number>() { // from class: com.google.gson.b.a.n.6
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(com.google.gson.d.a aVar) throws IOException {
            com.google.gson.d.b bVarZw = aVar.zw();
            int i = AnonymousClass29.aSg[bVarZw.ordinal()];
            if (i != 1) {
                switch (i) {
                    case 3:
                        break;
                    case 4:
                        aVar.nextNull();
                        return null;
                    default:
                        throw new t("Expecting number, got: " + bVarZw);
                }
            }
            return new com.google.gson.b.g(aVar.nextString());
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, Number number) throws IOException {
            cVar.b(number);
        }
    };
    public static final w aSW = a(Number.class, aSV);
    public static final v<Character> aSX = new v<Character>() { // from class: com.google.gson.b.a.n.7
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public Character b(com.google.gson.d.a aVar) throws IOException {
            if (aVar.zw() == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            String strNextString = aVar.nextString();
            if (strNextString.length() != 1) {
                throw new t("Expecting character, got: " + strNextString);
            }
            return Character.valueOf(strNextString.charAt(0));
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, Character ch) throws IOException {
            cVar.cc(ch == null ? null : String.valueOf(ch));
        }
    };
    public static final w aSY = a(Character.TYPE, Character.class, aSX);
    public static final v<String> aSZ = new v<String>() { // from class: com.google.gson.b.a.n.8
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public String b(com.google.gson.d.a aVar) throws IOException {
            com.google.gson.d.b bVarZw = aVar.zw();
            if (bVarZw == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            if (bVarZw == com.google.gson.d.b.BOOLEAN) {
                return Boolean.toString(aVar.nextBoolean());
            }
            return aVar.nextString();
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, String str) throws IOException {
            cVar.cc(str);
        }
    };
    public static final v<BigDecimal> aTa = new v<BigDecimal>() { // from class: com.google.gson.b.a.n.9
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public BigDecimal b(com.google.gson.d.a aVar) throws IOException {
            if (aVar.zw() == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            try {
                return new BigDecimal(aVar.nextString());
            } catch (NumberFormatException e) {
                throw new t(e);
            }
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, BigDecimal bigDecimal) throws IOException {
            cVar.b(bigDecimal);
        }
    };
    public static final v<BigInteger> aTb = new v<BigInteger>() { // from class: com.google.gson.b.a.n.10
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public BigInteger b(com.google.gson.d.a aVar) throws IOException {
            if (aVar.zw() == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            try {
                return new BigInteger(aVar.nextString());
            } catch (NumberFormatException e) {
                throw new t(e);
            }
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, BigInteger bigInteger) throws IOException {
            cVar.b(bigInteger);
        }
    };
    public static final w aTc = a(String.class, aSZ);
    public static final v<StringBuilder> aTd = new v<StringBuilder>() { // from class: com.google.gson.b.a.n.11
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public StringBuilder b(com.google.gson.d.a aVar) throws IOException {
            if (aVar.zw() == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            return new StringBuilder(aVar.nextString());
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, StringBuilder sb) throws IOException {
            cVar.cc(sb == null ? null : sb.toString());
        }
    };
    public static final w aTe = a(StringBuilder.class, aTd);
    public static final v<StringBuffer> aTf = new v<StringBuffer>() { // from class: com.google.gson.b.a.n.13
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public StringBuffer b(com.google.gson.d.a aVar) throws IOException {
            if (aVar.zw() == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            return new StringBuffer(aVar.nextString());
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, StringBuffer stringBuffer) throws IOException {
            cVar.cc(stringBuffer == null ? null : stringBuffer.toString());
        }
    };
    public static final w aTg = a(StringBuffer.class, aTf);
    public static final v<URL> aTh = new v<URL>() { // from class: com.google.gson.b.a.n.14
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public URL b(com.google.gson.d.a aVar) throws IOException {
            if (aVar.zw() == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            String strNextString = aVar.nextString();
            if ("null".equals(strNextString)) {
                return null;
            }
            return new URL(strNextString);
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, URL url) throws IOException {
            cVar.cc(url == null ? null : url.toExternalForm());
        }
    };
    public static final w aTi = a(URL.class, aTh);
    public static final v<URI> aTj = new v<URI>() { // from class: com.google.gson.b.a.n.15
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public URI b(com.google.gson.d.a aVar) throws IOException {
            if (aVar.zw() == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            try {
                String strNextString = aVar.nextString();
                if ("null".equals(strNextString)) {
                    return null;
                }
                return new URI(strNextString);
            } catch (URISyntaxException e) {
                throw new com.google.gson.l(e);
            }
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, URI uri) throws IOException {
            cVar.cc(uri == null ? null : uri.toASCIIString());
        }
    };
    public static final w aTk = a(URI.class, aTj);
    public static final v<InetAddress> aTl = new v<InetAddress>() { // from class: com.google.gson.b.a.n.16
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public InetAddress b(com.google.gson.d.a aVar) throws IOException {
            if (aVar.zw() == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            return InetAddress.getByName(aVar.nextString());
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, InetAddress inetAddress) throws IOException {
            cVar.cc(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    };
    public static final w aTm = b(InetAddress.class, aTl);
    public static final v<UUID> aTn = new v<UUID>() { // from class: com.google.gson.b.a.n.17
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public UUID b(com.google.gson.d.a aVar) throws IOException {
            if (aVar.zw() == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            return UUID.fromString(aVar.nextString());
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, UUID uuid) throws IOException {
            cVar.cc(uuid == null ? null : uuid.toString());
        }
    };
    public static final w aTo = a(UUID.class, aTn);
    public static final v<Currency> aTp = new v<Currency>() { // from class: com.google.gson.b.a.n.18
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public Currency b(com.google.gson.d.a aVar) throws IOException {
            return Currency.getInstance(aVar.nextString());
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, Currency currency) throws IOException {
            cVar.cc(currency.getCurrencyCode());
        }
    }.zg();
    public static final w aTq = a(Currency.class, aTp);
    public static final w aTr = new w() { // from class: com.google.gson.b.a.n.19
        @Override // com.google.gson.w
        public <T> v<T> a(Gson gson, com.google.gson.c.a<T> aVar) {
            if (aVar.getRawType() != Timestamp.class) {
                return null;
            }
            final v<T> adapter = gson.getAdapter(Date.class);
            return (v<T>) new v<Timestamp>() { // from class: com.google.gson.b.a.n.19.1
                @Override // com.google.gson.v
                /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
                public Timestamp b(com.google.gson.d.a aVar2) throws IOException {
                    Date date = (Date) adapter.b(aVar2);
                    if (date != null) {
                        return new Timestamp(date.getTime());
                    }
                    return null;
                }

                @Override // com.google.gson.v
                public void a(com.google.gson.d.c cVar, Timestamp timestamp) throws IOException {
                    adapter.a(cVar, timestamp);
                }
            };
        }
    };
    public static final v<Calendar> aTs = new v<Calendar>() { // from class: com.google.gson.b.a.n.20
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public Calendar b(com.google.gson.d.a aVar) throws IOException {
            if (aVar.zw() == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            aVar.beginObject();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (aVar.zw() != com.google.gson.d.b.END_OBJECT) {
                String strNextName = aVar.nextName();
                int iNextInt = aVar.nextInt();
                if ("year".equals(strNextName)) {
                    i = iNextInt;
                } else if ("month".equals(strNextName)) {
                    i2 = iNextInt;
                } else if ("dayOfMonth".equals(strNextName)) {
                    i3 = iNextInt;
                } else if ("hourOfDay".equals(strNextName)) {
                    i4 = iNextInt;
                } else if ("minute".equals(strNextName)) {
                    i5 = iNextInt;
                } else if ("second".equals(strNextName)) {
                    i6 = iNextInt;
                }
            }
            aVar.endObject();
            return new GregorianCalendar(i, i2, i3, i4, i5, i6);
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, Calendar calendar) throws IOException {
            if (calendar == null) {
                cVar.zH();
                return;
            }
            cVar.zF();
            cVar.cb("year");
            cVar.C(calendar.get(1));
            cVar.cb("month");
            cVar.C(calendar.get(2));
            cVar.cb("dayOfMonth");
            cVar.C(calendar.get(5));
            cVar.cb("hourOfDay");
            cVar.C(calendar.get(11));
            cVar.cb("minute");
            cVar.C(calendar.get(12));
            cVar.cb("second");
            cVar.C(calendar.get(13));
            cVar.zG();
        }
    };
    public static final w aTt = b(Calendar.class, GregorianCalendar.class, aTs);
    public static final v<Locale> aTu = new v<Locale>() { // from class: com.google.gson.b.a.n.21
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public Locale b(com.google.gson.d.a aVar) throws IOException {
            if (aVar.zw() == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(aVar.nextString(), "_");
            String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            if (strNextToken2 == null && strNextToken3 == null) {
                return new Locale(strNextToken);
            }
            if (strNextToken3 == null) {
                return new Locale(strNextToken, strNextToken2);
            }
            return new Locale(strNextToken, strNextToken2, strNextToken3);
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, Locale locale) throws IOException {
            cVar.cc(locale == null ? null : locale.toString());
        }
    };
    public static final w aTv = a(Locale.class, aTu);
    public static final v<com.google.gson.k> aTw = new v<com.google.gson.k>() { // from class: com.google.gson.b.a.n.22
        @Override // com.google.gson.v
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public com.google.gson.k b(com.google.gson.d.a aVar) throws IOException {
            switch (AnonymousClass29.aSg[aVar.zw().ordinal()]) {
                case 1:
                    return new q((Number) new com.google.gson.b.g(aVar.nextString()));
                case 2:
                    return new q(Boolean.valueOf(aVar.nextBoolean()));
                case 3:
                    return new q(aVar.nextString());
                case 4:
                    aVar.nextNull();
                    return com.google.gson.m.aQC;
                case 5:
                    com.google.gson.h hVar = new com.google.gson.h();
                    aVar.beginArray();
                    while (aVar.hasNext()) {
                        hVar.a(b(aVar));
                    }
                    aVar.endArray();
                    return hVar;
                case 6:
                    com.google.gson.n nVar = new com.google.gson.n();
                    aVar.beginObject();
                    while (aVar.hasNext()) {
                        nVar.a(aVar.nextName(), b(aVar));
                    }
                    aVar.endObject();
                    return nVar;
                default:
                    throw new IllegalArgumentException();
            }
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, com.google.gson.k kVar) throws IOException {
            if (kVar == null || kVar.zb()) {
                cVar.zH();
                return;
            }
            if (kVar.za()) {
                q qVarZe = kVar.ze();
                if (qVarZe.isNumber()) {
                    cVar.b(qVarZe.yV());
                    return;
                } else if (qVarZe.isBoolean()) {
                    cVar.bi(qVarZe.getAsBoolean());
                    return;
                } else {
                    cVar.cc(qVarZe.yW());
                    return;
                }
            }
            if (kVar.yY()) {
                cVar.zD();
                Iterator<com.google.gson.k> it = kVar.zd().iterator();
                while (it.hasNext()) {
                    a(cVar, it.next());
                }
                cVar.zE();
                return;
            }
            if (kVar.yZ()) {
                cVar.zF();
                for (Map.Entry<String, com.google.gson.k> entry : kVar.zc().entrySet()) {
                    cVar.cb(entry.getKey());
                    a(cVar, entry.getValue());
                }
                cVar.zG();
                return;
            }
            throw new IllegalArgumentException("Couldn't write " + kVar.getClass());
        }
    };
    public static final w aTx = b(com.google.gson.k.class, aTw);
    public static final w aTy = new w() { // from class: com.google.gson.b.a.n.24
        @Override // com.google.gson.w
        public <T> v<T> a(Gson gson, com.google.gson.c.a<T> aVar) {
            Class<? super T> rawType = aVar.getRawType();
            if (!Enum.class.isAssignableFrom(rawType) || rawType == Enum.class) {
                return null;
            }
            if (!rawType.isEnum()) {
                rawType = rawType.getSuperclass();
            }
            return new a(rawType);
        }
    };

    /* JADX INFO: renamed from: com.google.gson.b.a.n$29, reason: invalid class name */
    static /* synthetic */ class AnonymousClass29 {
        static final /* synthetic */ int[] aSg = new int[com.google.gson.d.b.values().length];

        static {
            try {
                aSg[com.google.gson.d.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                aSg[com.google.gson.d.b.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                aSg[com.google.gson.d.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                aSg[com.google.gson.d.b.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                aSg[com.google.gson.d.b.BEGIN_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                aSg[com.google.gson.d.b.BEGIN_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                aSg[com.google.gson.d.b.END_DOCUMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                aSg[com.google.gson.d.b.NAME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                aSg[com.google.gson.d.b.END_OBJECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                aSg[com.google.gson.d.b.END_ARRAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    private static final class a<T extends Enum<T>> extends v<T> {
        private final Map<String, T> aTJ = new HashMap();
        private final Map<T, String> aTK = new HashMap();

        /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
        public a(Class<T> cls) {
            try {
                for (T t : cls.getEnumConstants()) {
                    String strName = t.name();
                    com.google.gson.a.c cVar = (com.google.gson.a.c) cls.getField(strName).getAnnotation(com.google.gson.a.c.class);
                    if (cVar != null) {
                        strName = cVar.value();
                        for (String str : cVar.zk()) {
                            this.aTJ.put(str, t);
                        }
                    }
                    this.aTJ.put(strName, t);
                    this.aTK.put(t, strName);
                }
            } catch (NoSuchFieldException e) {
                throw new AssertionError(e);
            }
        }

        @Override // com.google.gson.v
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public T b(com.google.gson.d.a aVar) throws IOException {
            if (aVar.zw() == com.google.gson.d.b.NULL) {
                aVar.nextNull();
                return null;
            }
            return this.aTJ.get(aVar.nextString());
        }

        @Override // com.google.gson.v
        public void a(com.google.gson.d.c cVar, T t) throws IOException {
            cVar.cc(t == null ? null : this.aTK.get(t));
        }
    }

    public static <TT> w a(final Class<TT> cls, final v<TT> vVar) {
        return new w() { // from class: com.google.gson.b.a.n.25
            @Override // com.google.gson.w
            public <T> v<T> a(Gson gson, com.google.gson.c.a<T> aVar) {
                if (aVar.getRawType() == cls) {
                    return vVar;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls.getName() + ",adapter=" + vVar + "]";
            }
        };
    }

    public static <TT> w a(final Class<TT> cls, final Class<TT> cls2, final v<? super TT> vVar) {
        return new w() { // from class: com.google.gson.b.a.n.26
            @Override // com.google.gson.w
            public <T> v<T> a(Gson gson, com.google.gson.c.a<T> aVar) {
                Class<? super T> rawType = aVar.getRawType();
                if (rawType == cls || rawType == cls2) {
                    return vVar;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls2.getName() + "+" + cls.getName() + ",adapter=" + vVar + "]";
            }
        };
    }

    public static <TT> w b(final Class<TT> cls, final Class<? extends TT> cls2, final v<? super TT> vVar) {
        return new w() { // from class: com.google.gson.b.a.n.27
            @Override // com.google.gson.w
            public <T> v<T> a(Gson gson, com.google.gson.c.a<T> aVar) {
                Class<? super T> rawType = aVar.getRawType();
                if (rawType == cls || rawType == cls2) {
                    return vVar;
                }
                return null;
            }

            public String toString() {
                return "Factory[type=" + cls.getName() + "+" + cls2.getName() + ",adapter=" + vVar + "]";
            }
        };
    }

    public static <T1> w b(final Class<T1> cls, final v<T1> vVar) {
        return new w() { // from class: com.google.gson.b.a.n.28
            @Override // com.google.gson.w
            public <T2> v<T2> a(Gson gson, com.google.gson.c.a<T2> aVar) {
                final Class<? super T2> rawType = aVar.getRawType();
                if (cls.isAssignableFrom(rawType)) {
                    return (v<T2>) new v<T1>() { // from class: com.google.gson.b.a.n.28.1
                        @Override // com.google.gson.v
                        public void a(com.google.gson.d.c cVar, T1 t1) throws IOException {
                            vVar.a(cVar, t1);
                        }

                        @Override // com.google.gson.v
                        public T1 b(com.google.gson.d.a aVar2) throws IOException {
                            T1 t1 = (T1) vVar.b(aVar2);
                            if (t1 == null || rawType.isInstance(t1)) {
                                return t1;
                            }
                            throw new t("Expected a " + rawType.getName() + " but was " + t1.getClass().getName());
                        }
                    };
                }
                return null;
            }

            public String toString() {
                return "Factory[typeHierarchy=" + cls.getName() + ",adapter=" + vVar + "]";
            }
        };
    }
}
