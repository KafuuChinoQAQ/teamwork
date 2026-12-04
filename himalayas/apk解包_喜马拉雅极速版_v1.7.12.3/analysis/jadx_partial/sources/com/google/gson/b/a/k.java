package com.google.gson.b.a;

import com.google.gson.Gson;
import com.google.gson.t;
import com.google.gson.v;
import com.google.gson.w;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final class k extends v<Time> {
    public static final w aRM = new w() { // from class: com.google.gson.b.a.k.1
        @Override // com.google.gson.w
        public <T> v<T> a(Gson gson, com.google.gson.c.a<T> aVar) {
            if (aVar.getRawType() == Time.class) {
                return new k();
            }
            return null;
        }
    };
    private final DateFormat aSr = new SimpleDateFormat("hh:mm:ss a");

    @Override // com.google.gson.v
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public synchronized Time b(com.google.gson.d.a aVar) throws IOException {
        if (aVar.zw() == com.google.gson.d.b.NULL) {
            aVar.nextNull();
            return null;
        }
        try {
            return new Time(this.aSr.parse(aVar.nextString()).getTime());
        } catch (ParseException e) {
            throw new t(e);
        }
    }

    @Override // com.google.gson.v
    public synchronized void a(com.google.gson.d.c cVar, Time time) throws IOException {
        cVar.cc(time == null ? null : this.aSr.format((Date) time));
    }
}
