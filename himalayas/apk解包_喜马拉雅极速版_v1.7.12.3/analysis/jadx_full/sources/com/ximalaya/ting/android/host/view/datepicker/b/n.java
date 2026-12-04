package com.ximalaya.ting.android.host.view.datepicker.b;

import android.view.View;
import com.tencent.smtt.sdk.TbsListener;
import com.xiaomi.mipush.sdk.Constants;
import com.ximalaya.ting.android.host.view.datepicker.WheelView;
import com.ximalaya.ting.android.xmtrace.model.Event;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class n {
    public static DateFormat cwx = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private boolean[] cvR;
    private WheelView cwA;
    private WheelView cwB;
    private WheelView cwC;
    private WheelView cwD;
    private int cwI;
    private WheelView cwy;
    private WheelView cwz;
    private int gravity;
    private int textSize;
    private View view;
    private int startYear = 1900;
    private int endYear = 2100;
    private int cwE = 1;
    private int cwF = 12;
    private int cwG = 1;
    private int cwH = 31;
    float cwd = 1.6f;

    public n(View view, boolean[] zArr, int i, int i2) {
        this.textSize = 18;
        this.view = view;
        this.cvR = zArr;
        this.gravity = i;
        this.textSize = i2;
        setView(view);
    }

    public void b(int i, int i2, int i3, int i4, int i5, int i6) {
        c(i, i2, i3, i4, i5, i6);
    }

    private void c(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        final List listAsList = Arrays.asList("1", Event.VALUE_TYPE_SOURCE_MODULE, "5", "7", "8", "10", "12");
        final List listAsList2 = Arrays.asList("4", "6", "9", "11");
        this.cwI = i;
        this.cwy = (WheelView) this.view.findViewById(com.ximalaya.ting.android.host.a.e.host_year);
        this.cwy.setVisibleItems(5);
        this.cwy.setViewAdapter(new m(this.view.getContext(), this.startYear, this.endYear));
        this.cwy.setCurrentItem(i - this.startYear);
        this.cwz = (WheelView) this.view.findViewById(com.ximalaya.ting.android.host.a.e.host_month);
        this.cwz.setVisibleItems(5);
        int i9 = this.startYear;
        int i10 = this.endYear;
        if (i9 == i10) {
            this.cwz.setViewAdapter(new m(this.view.getContext(), this.cwE, this.cwF));
            this.cwz.setCurrentItem((i2 + 1) - this.cwE);
        } else if (i == i9) {
            this.cwz.setViewAdapter(new m(this.view.getContext(), this.cwE, 12));
            this.cwz.setCurrentItem((i2 + 1) - this.cwE);
        } else if (i == i10) {
            this.cwz.setViewAdapter(new m(this.view.getContext(), 1, this.cwF));
            this.cwz.setCurrentItem(i2);
        } else {
            this.cwz.setViewAdapter(new m(this.view.getContext(), 1, 12));
            this.cwz.setCurrentItem(i2);
        }
        this.cwA = (WheelView) this.view.findViewById(com.ximalaya.ting.android.host.a.e.host_day);
        this.cwA.setVisibleItems(5);
        if (this.startYear == this.endYear && this.cwE == this.cwF) {
            int i11 = i2 + 1;
            if (listAsList.contains(String.valueOf(i11))) {
                if (this.cwH > 31) {
                    this.cwH = 31;
                }
                this.cwA.setViewAdapter(new m(this.view.getContext(), this.cwG, this.cwH));
            } else if (listAsList2.contains(String.valueOf(i11))) {
                if (this.cwH > 30) {
                    this.cwH = 30;
                }
                this.cwA.setViewAdapter(new m(this.view.getContext(), this.cwG, this.cwH));
            } else if ((i % 4 == 0 && i % 100 != 0) || i % TbsListener.ErrorCode.INFO_CODE_BASE == 0) {
                if (this.cwH > 29) {
                    this.cwH = 29;
                }
                this.cwA.setViewAdapter(new m(this.view.getContext(), this.cwG, this.cwH));
            } else {
                if (this.cwH > 28) {
                    this.cwH = 28;
                }
                this.cwA.setViewAdapter(new m(this.view.getContext(), this.cwG, this.cwH));
            }
            this.cwA.setCurrentItem(i3 - this.cwG);
        } else if (i == this.startYear && (i8 = i2 + 1) == this.cwE) {
            if (listAsList.contains(String.valueOf(i8))) {
                this.cwA.setViewAdapter(new m(this.view.getContext(), this.cwG, 31));
            } else if (listAsList2.contains(String.valueOf(i8))) {
                this.cwA.setViewAdapter(new m(this.view.getContext(), this.cwG, 30));
            } else if ((i % 4 == 0 && i % 100 != 0) || i % TbsListener.ErrorCode.INFO_CODE_BASE == 0) {
                this.cwA.setViewAdapter(new m(this.view.getContext(), this.cwG, 29));
            } else {
                this.cwA.setViewAdapter(new m(this.view.getContext(), this.cwG, 28));
            }
            this.cwA.setCurrentItem(i3 - this.cwG);
        } else if (i == this.endYear && (i7 = i2 + 1) == this.cwF) {
            if (listAsList.contains(String.valueOf(i7))) {
                if (this.cwH > 31) {
                    this.cwH = 31;
                }
                this.cwA.setViewAdapter(new m(this.view.getContext(), 1, this.cwH));
            } else if (listAsList2.contains(String.valueOf(i7))) {
                if (this.cwH > 30) {
                    this.cwH = 30;
                }
                this.cwA.setViewAdapter(new m(this.view.getContext(), 1, this.cwH));
            } else if ((i % 4 == 0 && i % 100 != 0) || i % TbsListener.ErrorCode.INFO_CODE_BASE == 0) {
                if (this.cwH > 29) {
                    this.cwH = 29;
                }
                this.cwA.setViewAdapter(new m(this.view.getContext(), 1, this.cwH));
            } else {
                if (this.cwH > 28) {
                    this.cwH = 28;
                }
                this.cwA.setViewAdapter(new m(this.view.getContext(), 1, this.cwH));
            }
            this.cwA.setCurrentItem(i3 - 1);
        } else {
            int i12 = i2 + 1;
            if (listAsList.contains(String.valueOf(i12))) {
                this.cwA.setViewAdapter(new m(this.view.getContext(), 1, 31));
            } else if (listAsList2.contains(String.valueOf(i12))) {
                this.cwA.setViewAdapter(new m(this.view.getContext(), 1, 30));
            } else if ((i % 4 == 0 && i % 100 != 0) || i % TbsListener.ErrorCode.INFO_CODE_BASE == 0) {
                this.cwA.setViewAdapter(new m(this.view.getContext(), 1, 29));
            } else {
                this.cwA.setViewAdapter(new m(this.view.getContext(), 1, 28));
            }
            this.cwA.setCurrentItem(i3 - 1);
        }
        this.cwB = (WheelView) this.view.findViewById(com.ximalaya.ting.android.host.a.e.host_hour);
        this.cwB.setVisibleItems(5);
        this.cwB.setViewAdapter(new m(this.view.getContext(), 0, 23));
        this.cwB.setCurrentItem(i4);
        this.cwC = (WheelView) this.view.findViewById(com.ximalaya.ting.android.host.a.e.host_min);
        this.cwC.setVisibleItems(5);
        this.cwC.setViewAdapter(new m(this.view.getContext(), 0, 59));
        this.cwC.setCurrentItem(i5);
        this.cwD = (WheelView) this.view.findViewById(com.ximalaya.ting.android.host.a.e.host_second);
        this.cwD.setVisibleItems(5);
        this.cwD.setViewAdapter(new m(this.view.getContext(), 0, 59));
        this.cwD.setCurrentItem(i6);
        com.ximalaya.ting.android.host.view.datepicker.b bVar = new com.ximalaya.ting.android.host.view.datepicker.b() { // from class: com.ximalaya.ting.android.host.view.datepicker.b.n.1
            @Override // com.ximalaya.ting.android.host.view.datepicker.b
            public void a(WheelView wheelView, int i13, int i14) {
                int i15 = i14 + n.this.startYear;
                n.this.cwI = i15;
                int currentItem = n.this.cwz.getCurrentItem();
                if (n.this.startYear == n.this.endYear) {
                    n.this.cwz.setViewAdapter(new m(n.this.view.getContext(), n.this.cwE, n.this.cwF));
                    if (currentItem > n.this.cwz.getViewAdapter().ahf() - 1) {
                        currentItem = n.this.cwz.getViewAdapter().ahf() - 1;
                        n.this.cwz.setCurrentItem(currentItem);
                    }
                    int i16 = currentItem + n.this.cwE;
                    if (n.this.cwE != n.this.cwF) {
                        if (i16 != n.this.cwE) {
                            if (i16 != n.this.cwF) {
                                n.this.a(i15, i16, 1, 31, listAsList, listAsList2);
                                return;
                            } else {
                                n nVar = n.this;
                                nVar.a(i15, i16, 1, nVar.cwH, listAsList, listAsList2);
                                return;
                            }
                        }
                        n nVar2 = n.this;
                        nVar2.a(i15, i16, nVar2.cwG, 31, listAsList, listAsList2);
                        return;
                    }
                    n nVar3 = n.this;
                    nVar3.a(i15, i16, nVar3.cwG, n.this.cwH, listAsList, listAsList2);
                    return;
                }
                if (i15 == n.this.startYear) {
                    n.this.cwz.setViewAdapter(new m(n.this.view.getContext(), n.this.cwE, 12));
                    if (currentItem > n.this.cwz.getViewAdapter().ahf() - 1) {
                        currentItem = n.this.cwz.getViewAdapter().ahf() - 1;
                        n.this.cwz.setCurrentItem(currentItem);
                    }
                    int i17 = currentItem + n.this.cwE;
                    if (i17 != n.this.cwE) {
                        n.this.a(i15, i17, 1, 31, listAsList, listAsList2);
                        return;
                    } else {
                        n nVar4 = n.this;
                        nVar4.a(i15, i17, nVar4.cwG, 31, listAsList, listAsList2);
                        return;
                    }
                }
                if (i15 == n.this.endYear) {
                    n.this.cwz.setViewAdapter(new m(n.this.view.getContext(), 1, n.this.cwF));
                    if (currentItem > n.this.cwz.getViewAdapter().ahf() - 1) {
                        currentItem = n.this.cwz.getViewAdapter().ahf() - 1;
                        n.this.cwz.setCurrentItem(currentItem);
                    }
                    int i18 = currentItem + 1;
                    if (i18 != n.this.cwF) {
                        n.this.a(i15, i18, 1, 31, listAsList, listAsList2);
                        return;
                    } else {
                        n nVar5 = n.this;
                        nVar5.a(i15, i18, 1, nVar5.cwH, listAsList, listAsList2);
                        return;
                    }
                }
                n.this.cwz.setViewAdapter(new m(n.this.view.getContext(), 1, 12));
                n nVar6 = n.this;
                nVar6.a(i15, nVar6.cwz.getCurrentItem() + 1, 1, 31, listAsList, listAsList2);
            }
        };
        com.ximalaya.ting.android.host.view.datepicker.b bVar2 = new com.ximalaya.ting.android.host.view.datepicker.b() { // from class: com.ximalaya.ting.android.host.view.datepicker.b.n.2
            @Override // com.ximalaya.ting.android.host.view.datepicker.b
            public void a(WheelView wheelView, int i13, int i14) {
                int i15 = i14 + 1;
                if (n.this.startYear == n.this.endYear) {
                    int i16 = (i15 + n.this.cwE) - 1;
                    if (n.this.cwE != n.this.cwF) {
                        if (n.this.cwE != i16) {
                            if (n.this.cwF == i16) {
                                n nVar = n.this;
                                nVar.a(nVar.cwI, i16, 1, n.this.cwH, listAsList, listAsList2);
                                return;
                            } else {
                                n nVar2 = n.this;
                                nVar2.a(nVar2.cwI, i16, 1, 31, listAsList, listAsList2);
                                return;
                            }
                        }
                        n nVar3 = n.this;
                        nVar3.a(nVar3.cwI, i16, n.this.cwG, 31, listAsList, listAsList2);
                        return;
                    }
                    n nVar4 = n.this;
                    nVar4.a(nVar4.cwI, i16, n.this.cwG, n.this.cwH, listAsList, listAsList2);
                    return;
                }
                if (n.this.cwI == n.this.startYear) {
                    int i17 = (i15 + n.this.cwE) - 1;
                    if (i17 == n.this.cwE) {
                        n nVar5 = n.this;
                        nVar5.a(nVar5.cwI, i17, n.this.cwG, 31, listAsList, listAsList2);
                        return;
                    } else {
                        n nVar6 = n.this;
                        nVar6.a(nVar6.cwI, i17, 1, 31, listAsList, listAsList2);
                        return;
                    }
                }
                if (n.this.cwI == n.this.endYear) {
                    if (i15 == n.this.cwF) {
                        n nVar7 = n.this;
                        nVar7.a(nVar7.cwI, n.this.cwz.getCurrentItem() + 1, 1, n.this.cwH, listAsList, listAsList2);
                        return;
                    } else {
                        n nVar8 = n.this;
                        nVar8.a(nVar8.cwI, n.this.cwz.getCurrentItem() + 1, 1, 31, listAsList, listAsList2);
                        return;
                    }
                }
                n nVar9 = n.this;
                nVar9.a(nVar9.cwI, i15, 1, 31, listAsList, listAsList2);
            }
        };
        this.cwy.a(bVar);
        this.cwz.a(bVar2);
        boolean[] zArr = this.cvR;
        if (zArr.length != 6) {
            throw new IllegalArgumentException("type[] length is not 6");
        }
        this.cwy.setVisibility(zArr[0] ? 0 : 8);
        this.cwz.setVisibility(this.cvR[1] ? 0 : 8);
        this.cwA.setVisibility(this.cvR[2] ? 0 : 8);
        this.cwB.setVisibility(this.cvR[3] ? 0 : 8);
        this.cwC.setVisibility(this.cvR[4] ? 0 : 8);
        this.cwD.setVisibility(this.cvR[5] ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2, int i3, int i4, List<String> list, List<String> list2) {
        int currentItem = this.cwA.getCurrentItem();
        if (list.contains(String.valueOf(i2))) {
            this.cwA.setViewAdapter(new m(this.view.getContext(), i3, i4 <= 31 ? i4 : 31));
        } else if (list2.contains(String.valueOf(i2))) {
            this.cwA.setViewAdapter(new m(this.view.getContext(), i3, i4 <= 30 ? i4 : 30));
        } else if ((i % 4 == 0 && i % 100 != 0) || i % TbsListener.ErrorCode.INFO_CODE_BASE == 0) {
            this.cwA.setViewAdapter(new m(this.view.getContext(), i3, i4 <= 29 ? i4 : 29));
        } else {
            this.cwA.setViewAdapter(new m(this.view.getContext(), i3, i4 <= 28 ? i4 : 28));
        }
        if (currentItem > this.cwA.getViewAdapter().ahf() - 1) {
            this.cwA.setCurrentItem(this.cwA.getViewAdapter().ahf() - 1);
        }
    }

    public void setCyclic(boolean z) {
        this.cwy.setCyclic(z);
        this.cwz.setCyclic(z);
        this.cwA.setCyclic(z);
        this.cwB.setCyclic(z);
        this.cwC.setCyclic(z);
        this.cwD.setCyclic(z);
    }

    public String getTime() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.cwI == this.startYear) {
            int currentItem = this.cwz.getCurrentItem();
            int i = this.cwE;
            if (currentItem + i == i) {
                stringBuffer.append(this.cwy.getCurrentItem() + this.startYear);
                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                stringBuffer.append(this.cwz.getCurrentItem() + this.cwE);
                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                stringBuffer.append(this.cwA.getCurrentItem() + this.cwG);
                stringBuffer.append(" ");
                stringBuffer.append(this.cwB.getCurrentItem());
                stringBuffer.append(Constants.COLON_SEPARATOR);
                stringBuffer.append(this.cwC.getCurrentItem());
                stringBuffer.append(Constants.COLON_SEPARATOR);
                stringBuffer.append(this.cwD.getCurrentItem());
            } else {
                stringBuffer.append(this.cwy.getCurrentItem() + this.startYear);
                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                stringBuffer.append(this.cwz.getCurrentItem() + this.cwE);
                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                stringBuffer.append(this.cwA.getCurrentItem() + 1);
                stringBuffer.append(" ");
                stringBuffer.append(this.cwB.getCurrentItem());
                stringBuffer.append(Constants.COLON_SEPARATOR);
                stringBuffer.append(this.cwC.getCurrentItem());
                stringBuffer.append(Constants.COLON_SEPARATOR);
                stringBuffer.append(this.cwD.getCurrentItem());
            }
        } else {
            stringBuffer.append(this.cwy.getCurrentItem() + this.startYear);
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            stringBuffer.append(this.cwz.getCurrentItem() + 1);
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            stringBuffer.append(this.cwA.getCurrentItem() + 1);
            stringBuffer.append(" ");
            stringBuffer.append(this.cwB.getCurrentItem());
            stringBuffer.append(Constants.COLON_SEPARATOR);
            stringBuffer.append(this.cwC.getCurrentItem());
            stringBuffer.append(Constants.COLON_SEPARATOR);
            stringBuffer.append(this.cwD.getCurrentItem());
        }
        return stringBuffer.toString();
    }

    public void setView(View view) {
        this.view = view;
    }

    public void setStartYear(int i) {
        this.startYear = i;
    }

    public void lw(int i) {
        this.endYear = i;
    }

    public void a(Calendar calendar, Calendar calendar2) {
        if (calendar == null && calendar2 != null) {
            int i = calendar2.get(1);
            int i2 = calendar2.get(2) + 1;
            int i3 = calendar2.get(5);
            int i4 = this.startYear;
            if (i > i4) {
                this.endYear = i;
                this.cwF = i2;
                this.cwH = i3;
                return;
            } else {
                if (i == i4) {
                    int i5 = this.cwE;
                    if (i2 > i5) {
                        this.endYear = i;
                        this.cwF = i2;
                        this.cwH = i3;
                        return;
                    } else {
                        if (i2 != i5 || i3 <= this.cwG) {
                            return;
                        }
                        this.endYear = i;
                        this.cwF = i2;
                        this.cwH = i3;
                        return;
                    }
                }
                return;
            }
        }
        if (calendar == null || calendar2 != null) {
            if (calendar == null || calendar2 == null) {
                return;
            }
            this.startYear = calendar.get(1);
            this.endYear = calendar2.get(1);
            this.cwE = calendar.get(2) + 1;
            this.cwF = calendar2.get(2) + 1;
            this.cwG = calendar.get(5);
            this.cwH = calendar2.get(5);
            return;
        }
        int i6 = calendar.get(1);
        int i7 = calendar.get(2) + 1;
        int i8 = calendar.get(5);
        int i9 = this.endYear;
        if (i6 < i9) {
            this.cwE = i7;
            this.cwG = i8;
            this.startYear = i6;
        } else if (i6 == i9) {
            int i10 = this.cwF;
            if (i7 < i10) {
                this.cwE = i7;
                this.cwG = i8;
                this.startYear = i6;
            } else {
                if (i7 != i10 || i8 >= this.cwH) {
                    return;
                }
                this.cwE = i7;
                this.cwG = i8;
                this.startYear = i6;
            }
        }
    }
}
