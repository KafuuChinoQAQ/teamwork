package com.xiaomi.push;

import android.text.TextUtils;
import com.coloros.mcssdk.mode.Message;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes.dex */
public class gl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static XmlPullParser f4703a;

    public static ga a(String str, String str2, XmlPullParser xmlPullParser) {
        Object objM337a = gk.a().m337a("all", "xm:chat");
        if (objM337a == null || !(objM337a instanceof com.xiaomi.push.service.e)) {
            return null;
        }
        return ((com.xiaomi.push.service.e) objM337a).b(xmlPullParser);
    }

    public static gb a(XmlPullParser xmlPullParser, fm fmVar) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue("", "id");
        String attributeValue2 = xmlPullParser.getAttributeValue("", "to");
        String attributeValue3 = xmlPullParser.getAttributeValue("", "from");
        String attributeValue4 = xmlPullParser.getAttributeValue("", "chid");
        gb.a aVarA = gb.a.a(xmlPullParser.getAttributeValue("", "type"));
        HashMap map = new HashMap();
        boolean z = false;
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            map.put(attributeName, xmlPullParser.getAttributeValue("", attributeName));
        }
        gb gnVar = null;
        gh ghVarM341a = null;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (name.equals("error")) {
                    ghVarM341a = m341a(xmlPullParser);
                } else {
                    gnVar = new gb();
                    gnVar.a(a(name, namespace, xmlPullParser));
                }
            } else if (next == 3 && xmlPullParser.getName().equals("iq")) {
                z = true;
            }
        }
        if (gnVar == null) {
            if (gb.a.f4684a == aVarA || gb.a.f4685b == aVarA) {
                gm gmVar = new gm();
                gmVar.k(attributeValue);
                gmVar.m(attributeValue3);
                gmVar.n(attributeValue2);
                gmVar.a(gb.a.d);
                gmVar.l(attributeValue4);
                gmVar.a(new gh(gh.a.e));
                fmVar.a(gmVar);
                com.xiaomi.channel.commonutils.logger.b.d("iq usage error. send packet in packet parser.");
                return null;
            }
            gnVar = new gn();
        }
        gnVar.k(attributeValue);
        gnVar.m(attributeValue2);
        gnVar.l(attributeValue4);
        gnVar.n(attributeValue3);
        gnVar.a(aVarA);
        gnVar.a(ghVarM341a);
        gnVar.a(map);
        return gnVar;
    }

    public static gd a(XmlPullParser xmlPullParser) throws XmlPullParserException, fx, IOException {
        String attributeValue;
        boolean z = false;
        String strNextText = null;
        if ("1".equals(xmlPullParser.getAttributeValue("", com.umeng.commonsdk.proguard.e.ap))) {
            String attributeValue2 = xmlPullParser.getAttributeValue("", "chid");
            String attributeValue3 = xmlPullParser.getAttributeValue("", "id");
            String attributeValue4 = xmlPullParser.getAttributeValue("", "from");
            String attributeValue5 = xmlPullParser.getAttributeValue("", "to");
            String attributeValue6 = xmlPullParser.getAttributeValue("", "type");
            com.xiaomi.push.service.al.b bVarA = com.xiaomi.push.service.al.a().a(attributeValue2, attributeValue5);
            if (bVarA == null) {
                bVarA = com.xiaomi.push.service.al.a().a(attributeValue2, attributeValue4);
            }
            if (bVarA == null) {
                throw new fx("the channel id is wrong while receiving a encrypted message");
            }
            gd gdVarA = null;
            while (!z) {
                int next = xmlPullParser.next();
                if (next == 2) {
                    if (!com.umeng.commonsdk.proguard.e.ap.equals(xmlPullParser.getName())) {
                        throw new fx("error while receiving a encrypted message with wrong format");
                    }
                    if (xmlPullParser.next() != 4) {
                        throw new fx("error while receiving a encrypted message with wrong format");
                    }
                    String text = xmlPullParser.getText();
                    if ("5".equals(attributeValue2) || "6".equals(attributeValue2)) {
                        gc gcVar = new gc();
                        gcVar.l(attributeValue2);
                        gcVar.b(true);
                        gcVar.n(attributeValue4);
                        gcVar.m(attributeValue5);
                        gcVar.k(attributeValue3);
                        gcVar.f(attributeValue6);
                        String[] strArr = (String[]) null;
                        ga gaVar = new ga(com.umeng.commonsdk.proguard.e.ap, null, strArr, strArr);
                        gaVar.m328a(text);
                        gcVar.a(gaVar);
                        return gcVar;
                    }
                    a(com.xiaomi.push.service.au.a(com.xiaomi.push.service.au.a(bVarA.h, attributeValue3), text));
                    f4703a.next();
                    gdVarA = a(f4703a);
                } else if (next == 3 && xmlPullParser.getName().equals(Message.MESSAGE)) {
                    z = true;
                }
            }
            if (gdVarA != null) {
                return gdVarA;
            }
            throw new fx("error while receiving a encrypted message with wrong format");
        }
        gc gcVar2 = new gc();
        String attributeValue7 = xmlPullParser.getAttributeValue("", "id");
        if (attributeValue7 == null) {
            attributeValue7 = "ID_NOT_AVAILABLE";
        }
        gcVar2.k(attributeValue7);
        gcVar2.m(xmlPullParser.getAttributeValue("", "to"));
        gcVar2.n(xmlPullParser.getAttributeValue("", "from"));
        gcVar2.l(xmlPullParser.getAttributeValue("", "chid"));
        gcVar2.a(xmlPullParser.getAttributeValue("", "appid"));
        try {
            attributeValue = xmlPullParser.getAttributeValue("", "transient");
        } catch (Exception unused) {
            attributeValue = null;
        }
        try {
            String attributeValue8 = xmlPullParser.getAttributeValue("", "seq");
            if (!TextUtils.isEmpty(attributeValue8)) {
                gcVar2.b(attributeValue8);
            }
        } catch (Exception unused2) {
        }
        try {
            String attributeValue9 = xmlPullParser.getAttributeValue("", "mseq");
            if (!TextUtils.isEmpty(attributeValue9)) {
                gcVar2.c(attributeValue9);
            }
        } catch (Exception unused3) {
        }
        try {
            String attributeValue10 = xmlPullParser.getAttributeValue("", "fseq");
            if (!TextUtils.isEmpty(attributeValue10)) {
                gcVar2.d(attributeValue10);
            }
        } catch (Exception unused4) {
        }
        try {
            String attributeValue11 = xmlPullParser.getAttributeValue("", "status");
            if (!TextUtils.isEmpty(attributeValue11)) {
                gcVar2.e(attributeValue11);
            }
        } catch (Exception unused5) {
        }
        gcVar2.a(!TextUtils.isEmpty(attributeValue) && attributeValue.equalsIgnoreCase("true"));
        gcVar2.f(xmlPullParser.getAttributeValue("", "type"));
        String strB = b(xmlPullParser);
        if (strB == null || "".equals(strB.trim())) {
            gd.q();
        } else {
            gcVar2.j(strB);
        }
        while (!z) {
            int next2 = xmlPullParser.next();
            if (next2 == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (TextUtils.isEmpty(namespace)) {
                    namespace = "xm";
                }
                if (name.equals("subject")) {
                    b(xmlPullParser);
                    gcVar2.g(m342a(xmlPullParser));
                } else if (name.equals("body")) {
                    String attributeValue12 = xmlPullParser.getAttributeValue("", "encode");
                    String strM342a = m342a(xmlPullParser);
                    if (TextUtils.isEmpty(attributeValue12)) {
                        gcVar2.h(strM342a);
                    } else {
                        gcVar2.a(strM342a, attributeValue12);
                    }
                } else if (name.equals("thread")) {
                    if (strNextText == null) {
                        strNextText = xmlPullParser.nextText();
                    }
                } else if (name.equals("error")) {
                    gcVar2.a(m341a(xmlPullParser));
                } else {
                    gcVar2.a(a(name, namespace, xmlPullParser));
                }
            } else if (next2 == 3 && xmlPullParser.getName().equals(Message.MESSAGE)) {
                z = true;
            }
        }
        gcVar2.i(strNextText);
        return gcVar2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static gf m339a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        gf.b bVarValueOf = gf.b.available;
        String attributeValue = xmlPullParser.getAttributeValue("", "type");
        if (attributeValue != null && !attributeValue.equals("")) {
            try {
                bVarValueOf = gf.b.valueOf(attributeValue);
            } catch (IllegalArgumentException unused) {
                System.err.println("Found invalid presence type " + attributeValue);
            }
        }
        gf gfVar = new gf(bVarValueOf);
        gfVar.m(xmlPullParser.getAttributeValue("", "to"));
        gfVar.n(xmlPullParser.getAttributeValue("", "from"));
        gfVar.l(xmlPullParser.getAttributeValue("", "chid"));
        String attributeValue2 = xmlPullParser.getAttributeValue("", "id");
        if (attributeValue2 == null) {
            attributeValue2 = "ID_NOT_AVAILABLE";
        }
        gfVar.k(attributeValue2);
        boolean z = false;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (name.equals("status")) {
                    gfVar.a(xmlPullParser.nextText());
                } else if (name.equals(Message.PRIORITY)) {
                    try {
                        gfVar.a(Integer.parseInt(xmlPullParser.nextText()));
                    } catch (NumberFormatException unused2) {
                    } catch (IllegalArgumentException unused3) {
                        gfVar.a(0);
                    }
                } else if (name.equals(com.ximalaya.ting.android.host.model.ad.c.TYPE_TOUTIAO_SHOW)) {
                    String strNextText = xmlPullParser.nextText();
                    try {
                        gfVar.a(gf.a.valueOf(strNextText));
                    } catch (IllegalArgumentException unused4) {
                        System.err.println("Found invalid presence mode " + strNextText);
                    }
                } else if (name.equals("error")) {
                    gfVar.a(m341a(xmlPullParser));
                } else {
                    gfVar.a(a(name, namespace, xmlPullParser));
                }
            } else if (next == 3 && xmlPullParser.getName().equals("presence")) {
                z = true;
            }
        }
        return gfVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static gg m340a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        gg ggVar = null;
        boolean z = false;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                ggVar = new gg(xmlPullParser.getName());
            } else if (next == 3 && xmlPullParser.getName().equals("error")) {
                z = true;
            }
        }
        return ggVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static gh m341a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        String attributeValue = "-1";
        String attributeValue2 = null;
        String attributeValue3 = null;
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            if (xmlPullParser.getAttributeName(i).equals("code")) {
                attributeValue = xmlPullParser.getAttributeValue("", "code");
            }
            if (xmlPullParser.getAttributeName(i).equals("type")) {
                attributeValue2 = xmlPullParser.getAttributeValue("", "type");
            }
            if (xmlPullParser.getAttributeName(i).equals("reason")) {
                attributeValue3 = xmlPullParser.getAttributeValue("", "reason");
            }
        }
        String str = null;
        String strNextText = null;
        while (!z) {
            int next = xmlPullParser.next();
            if (next == 2) {
                if (xmlPullParser.getName().equals("text")) {
                    strNextText = xmlPullParser.nextText();
                } else {
                    String name = xmlPullParser.getName();
                    String namespace = xmlPullParser.getNamespace();
                    if ("urn:ietf:params:xml:ns:xmpp-stanzas".equals(namespace)) {
                        str = name;
                    } else {
                        arrayList.add(a(name, namespace, xmlPullParser));
                    }
                }
            } else if (next == 3) {
                if (xmlPullParser.getName().equals("error")) {
                    z = true;
                }
            } else if (next == 4) {
                strNextText = xmlPullParser.getText();
            }
        }
        return new gh(Integer.parseInt(attributeValue), attributeValue2 == null ? "cancel" : attributeValue2, attributeValue3, str, strNextText, arrayList);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static String m342a(XmlPullParser xmlPullParser) {
        String str = "";
        int depth = xmlPullParser.getDepth();
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getDepth() == depth) {
                return str;
            }
            str = str + xmlPullParser.getText();
        }
    }

    private static void a(byte[] bArr) throws XmlPullParserException {
        if (f4703a == null) {
            try {
                f4703a = XmlPullParserFactory.newInstance().newPullParser();
                f4703a.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
            } catch (XmlPullParserException e) {
                e.printStackTrace();
            }
        }
        f4703a.setInput(new InputStreamReader(new ByteArrayInputStream(bArr)));
    }

    private static String b(XmlPullParser xmlPullParser) {
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            if ("xml:lang".equals(attributeName) || ("lang".equals(attributeName) && "xml".equals(xmlPullParser.getAttributePrefix(i)))) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }
}
