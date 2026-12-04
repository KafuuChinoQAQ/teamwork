package com.xiaomi.push;

import com.coloros.mcssdk.mode.Message;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes.dex */
public class fi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private XmlPullParser f4662a;

    fi() {
        try {
            this.f4662a = XmlPullParserFactory.newInstance().newPullParser();
            this.f4662a.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
        } catch (XmlPullParserException unused) {
        }
    }

    gd a(byte[] bArr, fm fmVar) throws XmlPullParserException, fx, IOException {
        this.f4662a.setInput(new InputStreamReader(new ByteArrayInputStream(bArr)));
        this.f4662a.next();
        int eventType = this.f4662a.getEventType();
        String name = this.f4662a.getName();
        if (eventType != 2) {
            return null;
        }
        if (name.equals(Message.MESSAGE)) {
            return gl.a(this.f4662a);
        }
        if (name.equals("iq")) {
            return gl.a(this.f4662a, fmVar);
        }
        if (name.equals("presence")) {
            return gl.m339a(this.f4662a);
        }
        if (this.f4662a.getName().equals("stream")) {
            return null;
        }
        if (this.f4662a.getName().equals("error")) {
            throw new fx(gl.m340a(this.f4662a));
        }
        if (!this.f4662a.getName().equals("warning")) {
            this.f4662a.getName().equals("bind");
            return null;
        }
        this.f4662a.next();
        this.f4662a.getName().equals("multi-login");
        return null;
    }
}
