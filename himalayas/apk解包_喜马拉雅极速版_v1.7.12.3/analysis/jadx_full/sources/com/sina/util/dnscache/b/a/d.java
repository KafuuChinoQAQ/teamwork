package com.sina.util.dnscache.b.a;

import com.sina.util.dnscache.c.e;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.xiaomi.mipush.sdk.Constants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d implements com.sina.util.dnscache.b.d {
    public int FE;
    public String aWe;

    @Override // com.sina.util.dnscache.b.d
    public e cw(String str) {
        try {
            a.C0119a c0119aU = a.u(com.sina.util.dnscache.b.a.aVU, str);
            if (c0119aU != null && c0119aU.aWh.size() > 0) {
                e eVar = new e();
                String strValueOf = String.valueOf(c0119aU.aWg);
                eVar.aWU = "domain : " + str + "\n" + c0119aU.toString();
                eVar.domain = str;
                eVar.aWP = com.sina.util.dnscache.net.networktype.b.a.Az();
                eVar.aWQ = com.sina.util.dnscache.net.networktype.b.Ax().Ay();
                eVar.aWQ.replaceAll("\"", "");
                eVar.aWR = new e.a[0];
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < c0119aU.aWh.size(); i++) {
                    if (com.sina.util.dnscache.net.a.Av().g(c0119aU.aWh.get(i), str, this.aWe)) {
                        e.a aVar = new e.a();
                        aVar.ip = c0119aU.aWh.get(i);
                        aVar.aWM = strValueOf;
                        aVar.aWV = com.ximalaya.ting.android.host.model.v.a.DOWNLOAD_TYPE_DEFAULT;
                        arrayList.add(aVar);
                    }
                }
                if (arrayList.size() == 0) {
                    return null;
                }
                eVar.aWR = new e.a[arrayList.size()];
                arrayList.toArray(eVar.aWR);
                return eVar;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    static class a {

        /* JADX INFO: renamed from: com.sina.util.dnscache.b.a.d$a$a, reason: collision with other inner class name */
        static class C0119a {
            public int aWg;
            public List<String> aWh = new ArrayList();

            C0119a() {
            }

            public String toString() {
                StringBuilder sb = new StringBuilder();
                sb.append("ttl : " + this.aWg + "\n");
                sb.append("ipArray : ");
                if (this.aWh != null) {
                    for (int i = 0; i < this.aWh.size(); i++) {
                        sb.append(this.aWh.get(i) + Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                } else {
                    sb.append("null   ");
                }
                return sb.toString();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static C0119a u(String str, String str2) throws IOException {
            C0119a c0119a = new C0119a();
            DatagramSocket datagramSocket = new DatagramSocket(0);
            datagramSocket.setSoTimeout(2000);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
            a(new DataOutputStream(byteArrayOutputStream), str2);
            datagramSocket.send(new DatagramPacket(byteArrayOutputStream.toByteArray(), byteArrayOutputStream.size(), InetAddress.getByName(str), 53));
            byte[] bArr = new byte[WXMediaMessage.DESCRIPTION_LENGTH_LIMIT];
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
            datagramSocket.receive(new DatagramPacket(bArr, bArr.length));
            a(dataInputStream, c0119a);
            datagramSocket.close();
            return c0119a;
        }

        private static void a(DataOutputStream dataOutputStream, String str) throws IOException {
            dataOutputStream.writeShort(1);
            dataOutputStream.writeShort(256);
            dataOutputStream.writeShort(1);
            dataOutputStream.writeShort(0);
            dataOutputStream.writeShort(0);
            dataOutputStream.writeShort(0);
            b(dataOutputStream, str);
            dataOutputStream.writeShort(1);
            dataOutputStream.writeShort(1);
            dataOutputStream.flush();
        }

        private static void b(DataOutputStream dataOutputStream, String str) throws IOException {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit == null) {
                return;
            }
            for (int i = 0; i < strArrSplit.length; i++) {
                dataOutputStream.writeByte((byte) strArrSplit[i].length());
                dataOutputStream.write(strArrSplit[i].getBytes());
            }
            dataOutputStream.writeByte(0);
        }

        private static void a(DataInputStream dataInputStream, C0119a c0119a) throws IOException {
            dataInputStream.skip(2L);
            dataInputStream.skip(2L);
            dataInputStream.skip(2L);
            short s = dataInputStream.readShort();
            dataInputStream.skip(2L);
            dataInputStream.skip(2L);
            a(dataInputStream);
            dataInputStream.skip(2L);
            dataInputStream.skip(2L);
            for (int i = 0; i < s; i++) {
                dataInputStream.mark(1);
                byte b2 = dataInputStream.readByte();
                dataInputStream.reset();
                if ((b2 & 192) == 192) {
                    dataInputStream.skip(2L);
                } else {
                    a(dataInputStream);
                }
                short s2 = dataInputStream.readShort();
                dataInputStream.skip(2L);
                c0119a.aWg = dataInputStream.readInt();
                short s3 = dataInputStream.readShort();
                if (s2 == 1 && s3 == 4) {
                    c0119a.aWh.add(G(dataInputStream.readInt()));
                } else {
                    dataInputStream.skip(s3);
                }
            }
        }

        private static void a(DataInputStream dataInputStream) throws IOException {
            byte b2;
            do {
                b2 = dataInputStream.readByte();
                dataInputStream.skip(b2);
            } while (b2 != 0);
        }

        private static String G(long j) {
            return ((j >> 24) & 255) + "." + ((j >> 16) & 255) + "." + ((j >> 8) & 255) + "." + (j & 255);
        }
    }

    @Override // com.sina.util.dnscache.b.d
    public boolean Au() {
        return com.sina.util.dnscache.b.a.aVR;
    }

    @Override // com.sina.util.dnscache.b.d
    public int getPriority() {
        return this.FE;
    }
}
