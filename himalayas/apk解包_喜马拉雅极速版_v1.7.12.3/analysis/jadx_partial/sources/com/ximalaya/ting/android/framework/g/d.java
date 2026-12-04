package com.ximalaya.ting.android.framework.g;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.media.ThumbnailUtils;
import android.os.Build;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import com.tencent.smtt.sdk.WebView;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    public static int bwi = 50;
    public static int bwj = 25;
    private static RenderScript bwk;

    public static Bitmap a(Context context, Bitmap bitmap, int i, int i2, String str) {
        Bitmap bitmapCopy;
        int i3 = i;
        if (context == null) {
            return null;
        }
        if (i3 == 0) {
            return bitmap;
        }
        if (Build.VERSION.SDK_INT > 17) {
            try {
                if (bitmap.getWidth() > 70) {
                    bitmapCopy = ThumbnailUtils.extractThumbnail(bitmap, 70, (int) (70 * ((bitmap.getHeight() * 1.0f) / bitmap.getWidth())));
                } else {
                    bitmapCopy = bitmap.copy(bitmap.getConfig() == null ? Bitmap.Config.ARGB_8888 : bitmap.getConfig(), true);
                }
                if (bwk == null) {
                    bwk = RenderScript.create(context);
                }
                Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(bwk, bitmapCopy, Allocation.MipmapControl.MIPMAP_NONE, 1);
                Allocation allocationCreateTyped = Allocation.createTyped(bwk, allocationCreateFromBitmap.getType());
                ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(bwk, Element.U8_4(bwk));
                if (i3 > 25) {
                    i3 = 25;
                }
                scriptIntrinsicBlurCreate.setRadius(i3);
                scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
                scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
                allocationCreateTyped.copyTo(bitmapCopy);
                return i2 != 0 ? c(bitmapCopy, i2) : bitmapCopy;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        int i4 = i3 + 15;
        if (bitmap == null) {
            return null;
        }
        try {
            Thread.currentThread().setPriority(10);
            Bitmap bitmapCopy2 = bitmap.copy(bitmap.getConfig() == null ? Bitmap.Config.ARGB_8888 : bitmap.getConfig(), true);
            if (i4 < 1) {
                return null;
            }
            int width = bitmapCopy2.getWidth();
            int height = bitmapCopy2.getHeight();
            int i5 = width * height;
            int[] iArr = new int[i5];
            bitmapCopy2.getPixels(iArr, 0, width, 0, 0, width, height);
            int i6 = width - 1;
            int i7 = height - 1;
            int i8 = i4 + i4 + 1;
            int[] iArr2 = new int[i5];
            int[] iArr3 = new int[i5];
            int[] iArr4 = new int[i5];
            int[] iArr5 = new int[Math.max(width, height)];
            int i9 = (i8 + 1) >> 1;
            int i10 = i9 * i9;
            int i11 = i10 * 256;
            int[] iArr6 = new int[i11];
            for (int i12 = 0; i12 < i11; i12++) {
                iArr6[i12] = i12 / i10;
            }
            int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) int.class, i8, 3);
            int i13 = i4 + 1;
            int i14 = 0;
            int i15 = 0;
            int i16 = 0;
            while (i14 < height) {
                Bitmap bitmap2 = bitmapCopy2;
                int i17 = -i4;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                int i24 = 0;
                int i25 = 0;
                int i26 = 0;
                while (i17 <= i4) {
                    int i27 = height;
                    int i28 = iArr[i15 + Math.min(i6, Math.max(i17, 0))];
                    int[] iArr8 = iArr7[i17 + i4];
                    iArr8[0] = (i28 & 16711680) >> 16;
                    iArr8[1] = (i28 & 65280) >> 8;
                    iArr8[2] = i28 & 255;
                    int iAbs = i13 - Math.abs(i17);
                    i18 += iArr8[0] * iAbs;
                    i19 += iArr8[1] * iAbs;
                    i20 += iArr8[2] * iAbs;
                    if (i17 > 0) {
                        i22 += iArr8[0];
                        i24 += iArr8[1];
                        i26 += iArr8[2];
                    } else {
                        i21 += iArr8[0];
                        i23 += iArr8[1];
                        i25 += iArr8[2];
                    }
                    i17++;
                    height = i27;
                }
                int i29 = height;
                int i30 = i4;
                int i31 = 0;
                while (i31 < width) {
                    iArr2[i15] = iArr6[i18];
                    iArr3[i15] = iArr6[i19];
                    iArr4[i15] = iArr6[i20];
                    int i32 = i18 - i21;
                    int i33 = i19 - i23;
                    int i34 = i20 - i25;
                    int[] iArr9 = iArr7[((i30 - i4) + i8) % i8];
                    int i35 = i21 - iArr9[0];
                    int i36 = i23 - iArr9[1];
                    int i37 = i25 - iArr9[2];
                    if (i14 == 0) {
                        iArr5[i31] = Math.min(i31 + i4 + 1, i6);
                    }
                    int i38 = iArr[i16 + iArr5[i31]];
                    iArr9[0] = (i38 & 16711680) >> 16;
                    iArr9[1] = (i38 & 65280) >> 8;
                    iArr9[2] = i38 & 255;
                    int i39 = i22 + iArr9[0];
                    int i40 = i24 + iArr9[1];
                    int i41 = i26 + iArr9[2];
                    i18 = i32 + i39;
                    i19 = i33 + i40;
                    i20 = i34 + i41;
                    i30 = (i30 + 1) % i8;
                    int[] iArr10 = iArr7[i30 % i8];
                    i21 = i35 + iArr10[0];
                    i23 = i36 + iArr10[1];
                    i25 = i37 + iArr10[2];
                    i22 = i39 - iArr10[0];
                    i24 = i40 - iArr10[1];
                    i26 = i41 - iArr10[2];
                    i15++;
                    i31++;
                    iArr6 = iArr6;
                }
                i16 += width;
                i14++;
                bitmapCopy2 = bitmap2;
                height = i29;
            }
            Bitmap bitmap3 = bitmapCopy2;
            int[] iArr11 = iArr6;
            int i42 = height;
            int i43 = 0;
            while (i43 < width) {
                int i44 = -i4;
                int i45 = i44 * width;
                int i46 = 0;
                int i47 = 0;
                int i48 = 0;
                int i49 = 0;
                int i50 = 0;
                int i51 = 0;
                int i52 = 0;
                int i53 = 0;
                int i54 = 0;
                while (i44 <= i4) {
                    int[] iArr12 = iArr5;
                    int iMax = Math.max(0, i45) + i43;
                    int[] iArr13 = iArr7[i44 + i4];
                    iArr13[0] = iArr2[iMax];
                    iArr13[1] = iArr3[iMax];
                    iArr13[2] = iArr4[iMax];
                    int iAbs2 = i13 - Math.abs(i44);
                    i46 += iArr2[iMax] * iAbs2;
                    i47 += iArr3[iMax] * iAbs2;
                    i48 += iArr4[iMax] * iAbs2;
                    if (i44 > 0) {
                        i50 += iArr13[0];
                        i52 += iArr13[1];
                        i54 += iArr13[2];
                    } else {
                        i49 += iArr13[0];
                        i51 += iArr13[1];
                        i53 += iArr13[2];
                    }
                    if (i44 < i7) {
                        i45 += width;
                    }
                    i44++;
                    iArr5 = iArr12;
                }
                int[] iArr14 = iArr5;
                int i55 = i42;
                int i56 = i47;
                int i57 = i54;
                int i58 = 0;
                int i59 = i46;
                int i60 = i52;
                int i61 = i43;
                int i62 = i50;
                int i63 = i49;
                int i64 = i4;
                while (i58 < i55) {
                    iArr[i61] = (iArr[i61] & WebView.NIGHT_MODE_COLOR) | (iArr11[i59] << 16) | (iArr11[i56] << 8) | iArr11[i48];
                    int i65 = i55;
                    if (i2 != 0) {
                        iArr[i61] = bL(iArr[i61], i2);
                    }
                    int i66 = i59 - i63;
                    int i67 = i56 - i51;
                    int i68 = i48 - i53;
                    int[] iArr15 = iArr7[((i64 - i4) + i8) % i8];
                    int i69 = i63 - iArr15[0];
                    int i70 = i51 - iArr15[1];
                    int i71 = i53 - iArr15[2];
                    if (i43 == 0) {
                        iArr14[i58] = Math.min(i58 + i13, i7) * width;
                    }
                    int i72 = iArr14[i58] + i43;
                    iArr15[0] = iArr2[i72];
                    iArr15[1] = iArr3[i72];
                    iArr15[2] = iArr4[i72];
                    int i73 = i62 + iArr15[0];
                    int i74 = i60 + iArr15[1];
                    int i75 = i57 + iArr15[2];
                    i59 = i66 + i73;
                    i56 = i67 + i74;
                    i48 = i68 + i75;
                    i64 = (i64 + 1) % i8;
                    int[] iArr16 = iArr7[i64];
                    i63 = i69 + iArr16[0];
                    i51 = i70 + iArr16[1];
                    i53 = i71 + iArr16[2];
                    i62 = i73 - iArr16[0];
                    i60 = i74 - iArr16[1];
                    i57 = i75 - iArr16[2];
                    i61 += width;
                    i58++;
                    i55 = i65;
                    iArr4 = iArr4;
                    i4 = i4;
                }
                i42 = i55;
                i43++;
                iArr5 = iArr14;
                iArr4 = iArr4;
            }
            bitmap3.setPixels(iArr, 0, width, 0, 0, width, i42);
            return bitmap3;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private static Bitmap c(Bitmap bitmap, int i) {
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint();
        paint.setColorFilter(new PorterDuffColorFilter(Color.argb((int) ((Math.abs(i) / 100.0f) * 255.0f), 0, 0, 0), PorterDuff.Mode.SRC_OVER));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmap;
    }

    private static int bL(int i, int i2) {
        int iAlpha = Color.alpha(i);
        int iRed = Color.red(i);
        int i3 = iRed - i2;
        int iGreen = Color.green(i) - i2;
        int iBlue = Color.blue(i) - i2;
        if (i3 > 255) {
            i3 = 255;
        } else if (i3 < 0) {
            i3 = 0;
        }
        if (iGreen > 255) {
            iGreen = 255;
        } else if (iGreen < 0) {
            iGreen = 0;
        }
        if (iBlue > 255) {
            iBlue = 255;
        } else if (iBlue < 0) {
            iBlue = 0;
        }
        return Color.argb(iAlpha, i3, iGreen, iBlue);
    }
}
