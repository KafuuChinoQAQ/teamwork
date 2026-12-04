package com.google.gson;

import java.io.IOException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class a extends v<Date> {
    private final Class<? extends Date> aQl;
    private final List<DateFormat> aQm = new ArrayList();

    a(Class<? extends Date> cls, String str) {
        this.aQl = l(cls);
        this.aQm.add(new SimpleDateFormat(str, Locale.US));
        if (Locale.getDefault().equals(Locale.US)) {
            return;
        }
        this.aQm.add(new SimpleDateFormat(str));
    }

    public a(Class<? extends Date> cls, int i, int i2) {
        this.aQl = l(cls);
        this.aQm.add(DateFormat.getDateTimeInstance(i, i2, Locale.US));
        if (!Locale.getDefault().equals(Locale.US)) {
            this.aQm.add(DateFormat.getDateTimeInstance(i, i2));
        }
        if (com.google.gson.b.e.zr()) {
            this.aQm.add(com.google.gson.b.j.bd(i, i2));
        }
    }

    private static Class<? extends Date> l(Class<? extends Date> cls) {
        if (cls == Date.class || cls == java.sql.Date.class || cls == Timestamp.class) {
            return cls;
        }
        throw new IllegalArgumentException("Date type must be one of " + Date.class + ", " + Timestamp.class + ", or " + java.sql.Date.class + " but was " + cls);
    }

    @Override // com.google.gson.v
    public void a(com.google.gson.d.c cVar, Date date) throws IOException {
        if (date == null) {
            cVar.zH();
            return;
        }
        synchronized (this.aQm) {
            cVar.cc(this.aQm.get(0).format(date));
        }
    }

    @Override // com.google.gson.v
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Date b(com.google.gson.d.a aVar) throws IOException {
        if (aVar.zw() == com.google.gson.d.b.NULL) {
            aVar.nextNull();
            return null;
        }
        Date dateBS = bS(aVar.nextString());
        Class<? extends Date> cls = this.aQl;
        if (cls == Date.class) {
            return dateBS;
        }
        if (cls == Timestamp.class) {
            return new Timestamp(dateBS.getTime());
        }
        if (cls == java.sql.Date.class) {
            return new java.sql.Date(dateBS.getTime());
        }
        throw new AssertionError();
    }

    private Date bS(String str) {
        synchronized (this.aQm) {
            Iterator<DateFormat> it = this.aQm.iterator();
            while (it.hasNext()) {
                try {
                    return it.next().parse(str);
                } catch (ParseException unused) {
                }
            }
            try {
                return com.google.gson.b.a.a.a.parse(str, new ParsePosition(0));
            } catch (ParseException e) {
                throw new t(str, e);
            }
        }
    }

    public String toString() {
        DateFormat dateFormat = this.aQm.get(0);
        if (dateFormat instanceof SimpleDateFormat) {
            return "DefaultDateTypeAdapter(" + ((SimpleDateFormat) dateFormat).toPattern() + ')';
        }
        return "DefaultDateTypeAdapter(" + dateFormat.getClass().getSimpleName() + ')';
    }
}
