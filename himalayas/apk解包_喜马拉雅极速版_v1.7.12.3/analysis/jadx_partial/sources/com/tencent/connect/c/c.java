package com.tencent.connect.c;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.tencent.open.a.f;
import com.tencent.open.d.i;
import com.tencent.smtt.sdk.TbsListener;
import com.vivo.push.util.VivoPushException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static final void a(Context context, final String str, final com.tencent.open.d.c cVar) {
        f.b("openSDK_LOG.AsynScaleCompressImage", "scaleCompressImage");
        if (TextUtils.isEmpty(str)) {
            cVar.a(1, (String) null);
        } else if (!i.b()) {
            cVar.a(2, (String) null);
        } else {
            final Handler handler = new Handler(context.getMainLooper()) { // from class: com.tencent.connect.c.c.1
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    switch (message.what) {
                        case 101:
                            cVar.a(0, (String) message.obj);
                            break;
                        case 102:
                            cVar.a(message.arg1, (String) null);
                            break;
                        default:
                            super.handleMessage(message);
                            break;
                    }
                }
            };
            new Thread(new Runnable() { // from class: com.tencent.connect.c.c.2
                @Override // java.lang.Runnable
                public void run() {
                    String strA;
                    Bitmap bitmapL = c.l(str, TbsListener.ErrorCode.NEEDDOWNLOAD_1);
                    if (bitmapL != null) {
                        String str2 = Environment.getExternalStorageDirectory() + "/tmp/";
                        String str3 = "share2qq_temp" + i.f(str) + ".jpg";
                        if (!c.g(str, TbsListener.ErrorCode.NEEDDOWNLOAD_1, TbsListener.ErrorCode.NEEDDOWNLOAD_1)) {
                            f.b("openSDK_LOG.AsynScaleCompressImage", "not out of bound,not compress!");
                            strA = str;
                        } else {
                            f.b("openSDK_LOG.AsynScaleCompressImage", "out of bound,compress!");
                            strA = c.a(bitmapL, str2, str3);
                        }
                        f.b("openSDK_LOG.AsynScaleCompressImage", "-->destFilePath: " + strA);
                        if (strA != null) {
                            Message messageObtainMessage = handler.obtainMessage(101);
                            messageObtainMessage.obj = strA;
                            handler.sendMessage(messageObtainMessage);
                            return;
                        }
                    }
                    Message messageObtainMessage2 = handler.obtainMessage(102);
                    messageObtainMessage2.arg1 = 3;
                    handler.sendMessage(messageObtainMessage2);
                }
            }).start();
        }
    }

    public static final void a(Context context, final ArrayList<String> arrayList, final com.tencent.open.d.c cVar) {
        f.b("openSDK_LOG.AsynScaleCompressImage", "batchScaleCompressImage");
        if (arrayList == null) {
            cVar.a(1, (String) null);
        } else {
            final Handler handler = new Handler(context.getMainLooper()) { // from class: com.tencent.connect.c.c.3
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    if (message.what == 101) {
                        cVar.a(0, message.getData().getStringArrayList("images"));
                    } else {
                        super.handleMessage(message);
                    }
                }
            };
            new Thread(new Runnable() { // from class: com.tencent.connect.c.c.4
                @Override // java.lang.Runnable
                public void run() {
                    Bitmap bitmapL;
                    for (int i = 0; i < arrayList.size(); i++) {
                        String strA = (String) arrayList.get(i);
                        if (!i.ex(strA) && i.ey(strA) && (bitmapL = c.l(strA, VivoPushException.REASON_CODE_ACCESS)) != null) {
                            String str = Environment.getExternalStorageDirectory() + "/tmp/";
                            String str2 = "share2qzone_temp" + i.f(strA) + ".jpg";
                            if (!c.g(strA, 640, VivoPushException.REASON_CODE_ACCESS)) {
                                f.b("openSDK_LOG.AsynScaleCompressImage", "not out of bound,not compress!");
                            } else {
                                f.b("openSDK_LOG.AsynScaleCompressImage", "out of bound, compress!");
                                strA = c.a(bitmapL, str, str2);
                            }
                            if (strA != null) {
                                arrayList.set(i, strA);
                            }
                        }
                    }
                    Message messageObtainMessage = handler.obtainMessage(101);
                    Bundle bundle = new Bundle();
                    bundle.putStringArrayList("images", arrayList);
                    messageObtainMessage.setData(bundle);
                    handler.sendMessage(messageObtainMessage);
                }
            }).start();
        }
    }

    private static Bitmap a(Bitmap bitmap, int i) {
        Matrix matrix = new Matrix();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= height) {
            width = height;
        }
        float f = i / width;
        matrix.postScale(f, f);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    protected static final String a(Bitmap bitmap, String str, String str2) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuffer stringBuffer = new StringBuffer(str);
        stringBuffer.append(str2);
        String string = stringBuffer.toString();
        File file2 = new File(string);
        if (file2.exists()) {
            file2.delete();
        }
        if (bitmap == null) {
            return null;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 80, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            bitmap.recycle();
            return string;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean g(String str, int i, int i2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            BitmapFactory.decodeFile(str, options);
        } catch (OutOfMemoryError e) {
            e.printStackTrace();
        }
        int i3 = options.outWidth;
        int i4 = options.outHeight;
        if (options.mCancel || options.outWidth == -1 || options.outHeight == -1) {
            return false;
        }
        int i5 = i3 > i4 ? i3 : i4;
        if (i3 >= i4) {
            i3 = i4;
        }
        f.b("openSDK_LOG.AsynScaleCompressImage", "longSide=" + i5 + "shortSide=" + i3);
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        return i5 > i2 || i3 > i;
    }

    public static final Bitmap l(String str, int i) {
        Bitmap bitmapDecodeFile;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            BitmapFactory.decodeFile(str, options);
        } catch (OutOfMemoryError e) {
            e.printStackTrace();
        }
        int i2 = options.outWidth;
        int i3 = options.outHeight;
        if (options.mCancel || options.outWidth == -1 || options.outHeight == -1) {
            return null;
        }
        if (i2 <= i3) {
            i2 = i3;
        }
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        if (i2 > i) {
            options.inSampleSize = a(options, -1, i * i);
        }
        options.inJustDecodeBounds = false;
        try {
            bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
        } catch (OutOfMemoryError e2) {
            e2.printStackTrace();
            bitmapDecodeFile = null;
        }
        if (bitmapDecodeFile == null) {
            return null;
        }
        int i4 = options.outWidth;
        int i5 = options.outHeight;
        if (i4 > i5) {
            i5 = i4;
        }
        return i5 > i ? a(bitmapDecodeFile, i) : bitmapDecodeFile;
    }

    public static final int a(BitmapFactory.Options options, int i, int i2) {
        int iB = b(options, i, i2);
        if (iB > 8) {
            return ((iB + 7) / 8) * 8;
        }
        int i3 = 1;
        while (i3 < iB) {
            i3 <<= 1;
        }
        return i3;
    }

    private static int b(BitmapFactory.Options options, int i, int i2) {
        int iCeil;
        int iMin;
        double d = options.outWidth;
        double d2 = options.outHeight;
        if (i2 == -1) {
            iCeil = 1;
        } else {
            Double.isNaN(d);
            Double.isNaN(d2);
            double d3 = i2;
            Double.isNaN(d3);
            iCeil = (int) Math.ceil(Math.sqrt((d * d2) / d3));
        }
        if (i == -1) {
            iMin = TbsListener.ErrorCode.DOWNLOAD_INTERRUPT;
        } else {
            double d4 = i;
            Double.isNaN(d);
            Double.isNaN(d4);
            double dFloor = Math.floor(d / d4);
            Double.isNaN(d2);
            Double.isNaN(d4);
            iMin = (int) Math.min(dFloor, Math.floor(d2 / d4));
        }
        if (iMin < iCeil) {
            return iCeil;
        }
        if (i2 == -1 && i == -1) {
            return 1;
        }
        return i == -1 ? iCeil : iMin;
    }
}
