package com.airbnb.lottie.e;

import android.util.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class h implements aj<com.airbnb.lottie.c.b> {
    public static final h aAv = new h();

    private h() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:58:0x00c1  */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v0 int, still in use, count: 9, list:
      (r3v0 int) from 0x0028: IF  (r3v0 int) != (102 int)  -> B:7:0x002a A[HIDDEN]
      (r3v0 int) from 0x002c: IF  (r3v0 int) != (106 int)  -> B:9:0x002e A[HIDDEN]
      (r3v0 int) from 0x0030: IF  (r3v0 int) != (3261 int)  -> B:11:0x0032 A[HIDDEN]
      (r3v0 int) from 0x0034: IF  (r3v0 int) != (3452 int)  -> B:13:0x0036 A[HIDDEN]
      (r3v0 int) from 0x0038: IF  (r3v0 int) != (3463 int)  -> B:15:0x003a A[HIDDEN]
      (r3v0 int) from 0x003c: IF  (r3v0 int) != (3543 int)  -> B:17:0x003e A[HIDDEN]
      (r3v0 int) from 0x0040: IF  (r3v0 int) != (3664 int)  -> B:19:0x0042 A[HIDDEN]
      (r3v0 int) from 0x0044: IF  (r3v0 int) != (3684 int)  -> B:21:0x0046 A[HIDDEN]
      (r3v0 int) from 0x0048: IF  (r3v0 int) != (3710 int)  -> B:23:0x004a A[HIDDEN]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    @Override // com.airbnb.lottie.e.aj
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.airbnb.lottie.c.b b(JsonReader jsonReader, float f) throws IOException {
        byte b2;
        jsonReader.beginObject();
        String strNextString = null;
        String strNextString2 = null;
        double dNextDouble = 0.0d;
        double dNextDouble2 = 0.0d;
        double dNextDouble3 = 0.0d;
        double dNextDouble4 = 0.0d;
        int iNextInt = 0;
        int iNextInt2 = 0;
        int iB = 0;
        int iB2 = 0;
        boolean zNextBoolean = true;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (iHashCode != 102) {
                if (iHashCode != 106) {
                    if (iHashCode != 3261) {
                        if (iHashCode != 3452) {
                            if (iHashCode != 3463) {
                                if (iHashCode != 3543) {
                                    if (iHashCode != 3664) {
                                        if (iHashCode != 3684) {
                                            if (iHashCode != 3710) {
                                                switch (strNextName) {
                                                    case "s":
                                                        b2 = 2;
                                                        break;
                                                    case "t":
                                                        b2 = 0;
                                                        break;
                                                    default:
                                                        b2 = -1;
                                                        break;
                                                }
                                            } else if (strNextName.equals("tr")) {
                                                b2 = 4;
                                            } else {
                                                b2 = -1;
                                            }
                                        } else if (strNextName.equals("sw")) {
                                            b2 = 9;
                                        } else {
                                            b2 = -1;
                                        }
                                    } else if (strNextName.equals("sc")) {
                                        b2 = 8;
                                    } else {
                                        b2 = -1;
                                    }
                                } else if (strNextName.equals("of")) {
                                    b2 = 10;
                                } else {
                                    b2 = -1;
                                }
                            } else if (strNextName.equals("ls")) {
                                b2 = 6;
                            } else {
                                b2 = -1;
                            }
                        } else if (strNextName.equals("lh")) {
                            b2 = 5;
                        } else {
                            b2 = -1;
                        }
                    } else if (strNextName.equals("fc")) {
                        b2 = 7;
                    } else {
                        b2 = -1;
                    }
                } else if (strNextName.equals("j")) {
                    b2 = 3;
                } else {
                    b2 = -1;
                }
            } else if (strNextName.equals("f")) {
                b2 = 1;
            } else {
                b2 = -1;
            }
            switch (b2) {
                case 0:
                    strNextString = jsonReader.nextString();
                    break;
                case 1:
                    strNextString2 = jsonReader.nextString();
                    break;
                case 2:
                    dNextDouble = jsonReader.nextDouble();
                    break;
                case 3:
                    iNextInt = jsonReader.nextInt();
                    break;
                case 4:
                    iNextInt2 = jsonReader.nextInt();
                    break;
                case 5:
                    dNextDouble2 = jsonReader.nextDouble();
                    break;
                case 6:
                    dNextDouble3 = jsonReader.nextDouble();
                    break;
                case 7:
                    iB = p.b(jsonReader);
                    break;
                case 8:
                    iB2 = p.b(jsonReader);
                    break;
                case 9:
                    dNextDouble4 = jsonReader.nextDouble();
                    break;
                case 10:
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.airbnb.lottie.c.b(strNextString, strNextString2, dNextDouble, iNextInt, iNextInt2, dNextDouble2, dNextDouble3, iB, iB2, dNextDouble4, zNextBoolean);
    }
}
