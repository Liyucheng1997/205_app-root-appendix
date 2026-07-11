package com.ghosun.ecreader.p032a;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.ghosun.dict.p031f.C0549af;
import com.ghosun.dict.p031f.C0564d;
import com.ghosun.dict.p031f.C0565e;
import com.ghosun.dict.p031f.C0566f;
import com.ghosun.dict.p031f.C0567g;
import com.ghosun.dict.p031f.C0568h;
import com.ghosun.dict.p031f.C0569i;
import com.ghosun.dict.p031f.C0581u;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.ConstantsUI;
import com.tencent.p037mm.sdk.platformtools.SpecilApiUtil;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

/* JADX INFO: renamed from: com.ghosun.ecreader.a.a */
/* JADX INFO: loaded from: classes.dex */
public class C0587a {

    /* JADX INFO: renamed from: C */
    private static C0587a f2252C = null;

    /* JADX INFO: renamed from: A */
    private byte[] f2253A;

    /* JADX INFO: renamed from: B */
    private Handler f2254B;

    /* JADX INFO: renamed from: c */
    RectF f2257c;

    /* JADX INFO: renamed from: g */
    public int f2261g;

    /* JADX INFO: renamed from: j */
    public float f2264j;

    /* JADX INFO: renamed from: k */
    public C0564d f2265k;

    /* JADX INFO: renamed from: l */
    public C0566f f2266l;

    /* JADX INFO: renamed from: m */
    public int f2267m;

    /* JADX INFO: renamed from: q */
    public C0567g f2271q;

    /* JADX INFO: renamed from: s */
    public List f2273s;

    /* JADX INFO: renamed from: t */
    public List f2274t;

    /* JADX INFO: renamed from: y */
    private Paint f2279y;

    /* JADX INFO: renamed from: z */
    private float f2280z;

    /* JADX INFO: renamed from: w */
    private String f2277w = "utf-8";

    /* JADX INFO: renamed from: b */
    public Bitmap f2256b = null;

    /* JADX INFO: renamed from: d */
    public int f2258d = 20;

    /* JADX INFO: renamed from: e */
    public int f2259e = 8;

    /* JADX INFO: renamed from: f */
    public int f2260f = this.f2259e + this.f2258d;

    /* JADX INFO: renamed from: h */
    public int f2262h = 15;

    /* JADX INFO: renamed from: i */
    public int f2263i = 15;

    /* JADX INFO: renamed from: n */
    public int f2268n = 0;

    /* JADX INFO: renamed from: o */
    public int f2269o = 0;

    /* JADX INFO: renamed from: p */
    public Vector f2270p = new Vector();

    /* JADX INFO: renamed from: r */
    public boolean f2272r = false;

    /* JADX INFO: renamed from: u */
    public int f2275u = 0;

    /* JADX INFO: renamed from: v */
    public int f2276v = 0;

    /* JADX INFO: renamed from: x */
    private Canvas f2278x = new Canvas();

    /* JADX INFO: renamed from: a */
    public Paint f2255a = new Paint(1);

    private C0587a(int i, int i2, Handler handler) {
        this.f2257c = new RectF(0.0f, 0.0f, i, i2);
        this.f2254B = handler;
        this.f2255a.setTextAlign(Paint.Align.LEFT);
        this.f2279y = new Paint();
        this.f2279y.setColor(-1728013825);
        this.f2279y.setStrokeWidth(2.0f);
        this.f2279y.setStyle(Paint.Style.STROKE);
        this.f2264j = i - (this.f2263i * 2);
        this.f2280z = i2 - (this.f2262h * 2);
        m1435d(this.f2258d);
    }

    /* JADX INFO: renamed from: a */
    public static C0587a m1424a() {
        return f2252C;
    }

    /* JADX INFO: renamed from: a */
    public static C0587a m1425a(int i, int i2, Handler handler) {
        f2252C = new C0587a(i, i2, handler);
        return f2252C;
    }

    /* JADX INFO: renamed from: k */
    private void m1426k() {
        C0581u c0581u;
        int size = this.f2274t.size();
        int i = 0;
        while (true) {
            if (i < size) {
                c0581u = (C0581u) this.f2274t.get(i);
                if (c0581u.readedPosition >= this.f2268n && c0581u.readedPosition < this.f2269o) {
                    break;
                } else {
                    i++;
                }
            } else {
                c0581u = null;
                break;
            }
        }
        Message message = new Message();
        Bundle bundle = new Bundle();
        bundle.putInt("markid", c0581u == null ? -1 : c0581u.f0id);
        bundle.putInt("pos", i);
        message.setData(bundle);
        message.what = 2;
        this.f2254B.sendMessage(message);
    }

    /* JADX INFO: renamed from: a */
    public void m1427a(int i) throws java.io.IOException {
        this.f2266l = this.f2265k.getReadChapterVo();
        RandomAccessFile randomAccessFile = new RandomAccessFile(this.f2265k.file, "r");
        if (this.f2265k.isTranslate != 1) {
            randomAccessFile.seek(this.f2266l.eStart);
        } else {
            randomAccessFile.seek(this.f2266l.sectionInfoStart);
            byte[] bArr = new byte[this.f2266l.sectionInfoLen];
            randomAccessFile.read(bArr);
            this.f2266l.readSectionInfo(bArr);
        }
        this.f2253A = new byte[this.f2266l.eLenght];
        randomAccessFile.read(this.f2253A);
        randomAccessFile.close();
        if (i < 0) {
            i = 0;
        }
        if (i >= this.f2266l.eLenght) {
            i = this.f2266l.eLenght - 1;
        }
        this.f2269o = i;
        this.f2268n = i;
    }

    /* JADX INFO: renamed from: a */
    public void m1428a(Bitmap bitmap) {
        C0568h c0568h;
        int i;
        int i2;
        this.f2278x.setBitmap(bitmap);
        if (this.f2270p.size() <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = this.f2273s.size();
        for (int i3 = 0; i3 < size; i3++) {
            C0565e c0565e = (C0565e) this.f2273s.get(i3);
            if (c0565e.start >= this.f2268n && c0565e.end < this.f2269o) {
                arrayList.add(c0565e);
            }
        }
        this.f2278x.drawBitmap(this.f2256b, (Rect) null, this.f2257c, (Paint) null);
        int i4 = this.f2268n;
        int i5 = this.f2262h;
        int i6 = i4;
        int i7 = i5;
        for (String str : (Iterable<String>) (Object) this.f2270p) {
            int i8 = i7 + this.f2260f;
            this.f2278x.drawText(str, this.f2263i, i8, this.f2255a);
            int length = 0;
            try {
                length = str.getBytes("utf-8").length + i6;
            } catch (Exception e) {
            }
            if (this.f2275u >= 0 && this.f2276v > 0) {
                int i9 = this.f2275u;
                int i10 = this.f2275u + this.f2276v;
                if (i10 >= i6 && i9 <= length) {
                    this.f2279y.setColor(-1728052993);
                    if (i9 < i6) {
                        i9 = i6;
                    }
                    int i11 = i9 - i6;
                    if (i10 > length) {
                        i10 = length;
                    }
                    int[] iArrM1430a = m1430a(str, i11, i10 - i6);
                    int i12 = (this.f2261g + i8) - 1;
                    this.f2278x.drawLine(iArrM1430a[0], i12, iArrM1430a[1], i12, this.f2279y);
                    this.f2275u = 0;
                    this.f2276v = 0;
                }
            }
            this.f2279y.setColor(-1728013825);
            int size2 = arrayList.size();
            for (int i13 = 0; i13 < size2; i13++) {
                C0565e c0565e2 = (C0565e) arrayList.get(i13);
                int i14 = c0565e2.start;
                int i15 = c0565e2.end;
                if (i15 >= i6 && i14 <= length) {
                    if (i14 < i6) {
                        i14 = i6;
                    }
                    int i16 = i14 - i6;
                    if (i15 > length) {
                        i15 = length;
                    }
                    int[] iArrM1430a2 = m1430a(str, i16, i15 - i6);
                    int i17 = (this.f2261g + i8) - 2;
                    this.f2278x.drawLine(iArrM1430a2[0], i17, iArrM1430a2[1], i17, this.f2279y);
                }
            }
            try {
                c0568h = (C0568h) this.f2271q.f2242f.get(this.f2266l.chapterNum);
            } catch (Exception e2) {
                c0568h = null;
            }
            if (this.f2272r && c0568h != null && c0568h.f2243a > 0) {
                this.f2279y.setColor(-1718026223);
                int i18 = c0568h.f2244b + 1;
                int i19 = c0568h.f2244b - 1;
                boolean z = true;
                boolean z2 = true;
                int i20 = i18;
                while (true) {
                    if (z2) {
                        i = i20 - 1;
                        if (i < 0) {
                            z2 = false;
                            i20 = i;
                        } else {
                            C0569i c0569i = (C0569i) c0568h.f2245c.get(i);
                            int i21 = c0569i.f2247a;
                            int i22 = c0569i.f2248b + i21;
                            if (i22 < i6) {
                                z2 = false;
                                i20 = i;
                            } else if (i21 > length) {
                                i20 = i;
                            } else {
                                if (i21 < i6) {
                                    i21 = i6;
                                }
                                int i23 = i21 - i6;
                                if (i22 > length) {
                                    i22 = length;
                                }
                                int[] iArrM1430a3 = m1430a(str, i23, i22 - i6);
                                int i24 = this.f2261g + i8 + 1;
                                this.f2278x.drawLine(iArrM1430a3[0], i24, iArrM1430a3[1], i24, this.f2279y);
                                c0568h.f2244b = i;
                            }
                        }
                    } else {
                        i = i20;
                    }
                    if (z) {
                        i19++;
                        try {
                            if (i19 >= c0568h.f2243a) {
                                z = false;
                                i20 = i;
                            } else {
                                C0569i c0569i2 = (C0569i) c0568h.f2245c.get(i19);
                                int i25 = c0569i2.f2247a;
                                int i26 = c0569i2.f2248b + i25;
                                if (i25 > length) {
                                    z = false;
                                    i20 = i;
                                } else if (i26 < i6) {
                                    i20 = i;
                                } else {
                                    if (i25 < i6) {
                                        i25 = i6;
                                    }
                                    int i27 = i25 - i6;
                                    if (i26 > length) {
                                        i26 = length;
                                    }
                                    int[] iArrM1430a4 = m1430a(str, i27, i26 - i6);
                                    int i28 = this.f2261g + i8 + 1;
                                    this.f2278x.drawLine(iArrM1430a4[0], i28, iArrM1430a4[1], i28, this.f2279y);
                                    c0568h.f2244b = i19;
                                    i2 = i19;
                                    if (!z || z2) {
                                        i19 = i2;
                                        i20 = i;
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            e3.printStackTrace();
                            i2 = i19;
                        }
                    }
                    i2 = i19;
                    if (!z) {
                    }
                    i19 = i2;
                    i20 = i;
                }
            }
            i7 = i8;
            i6 = length;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1429a(C0564d c0564d) {
        this.f2265k = c0564d;
        this.f2271q = new C0567g(c0564d.netBookId);
        new C0588b(this).start();
    }

    /* JADX INFO: renamed from: a */
    public int[] m1430a(String str, int i, int i2) {
        try {
            float[] fArr = {3.0f};
            this.f2255a.breakText(new String(str.getBytes("utf-8"), 0, i), true, this.f2264j, fArr);
            int i3 = ((int) fArr[0]) + this.f2263i;
            this.f2255a.breakText(new String(str.getBytes("utf-8"), 0, i2), true, this.f2264j, fArr);
            return new int[]{i3, this.f2263i + ((int) fArr[0])};
        } catch (Exception e) {
            return new int[2];
        }
    }

    /* JADX INFO: renamed from: b */
    public byte[] m1431b() throws IOException {
        this.f2266l = this.f2265k.getReadChapterVo();
        RandomAccessFile randomAccessFile = new RandomAccessFile(this.f2265k.file, "r");
        randomAccessFile.seek(this.f2266l.cStart);
        byte[] bArr = new byte[this.f2266l.cLenght];
        randomAccessFile.read(bArr);
        randomAccessFile.close();
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    protected byte[] m1432b(int i) {
        int i2 = i - 1;
        while (i2 > 0) {
            if (this.f2253A[i2] == 10 && i2 != i - 1) {
                i2++;
                break;
            }
            i2--;
        }
        int i3 = i - (i2 < 0 ? 0 : i2);
        byte[] bArr = new byte[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            bArr[i4] = this.f2253A[i2 + i4];
        }
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    public void m1433c() {
        this.f2269o = this.f2268n;
        m1439f();
        m1426k();
    }

    /* JADX INFO: renamed from: c */
    protected byte[] m1434c(int i) {
        int i2;
        int i3 = i;
        while (true) {
            if (i3 >= this.f2266l.eLenght) {
                i2 = i3;
                break;
            }
            i2 = i3 + 1;
            if (this.f2253A[i3] == 10) {
                break;
            }
            i3 = i2;
        }
        int i4 = i2 - i;
        byte[] bArr = new byte[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            bArr[i5] = this.f2253A[i + i5];
        }
        return bArr;
    }

    /* JADX INFO: renamed from: d */
    public void m1435d(int i) {
        this.f2258d = i;
        this.f2255a.setTextSize(i);
        this.f2261g = (int) this.f2255a.getFontMetrics().bottom;
        this.f2260f = this.f2259e + i;
        this.f2267m = (int) (this.f2280z / this.f2260f);
    }

    /* JADX INFO: renamed from: d */
    public boolean m1436d() {
        if (this.f2269o >= this.f2266l.eLenght) {
            return true;
        }
        this.f2268n = this.f2269o;
        m1439f();
        m1426k();
        return false;
    }

    /* JADX INFO: renamed from: e */
    public C0549af m1437e(int i) {
        int i2 = 0;
        while (true) {
            int i3 = i2;
            if (i3 >= this.f2266l.sectionCount) {
                return (C0549af) this.f2266l.sectionList.get(this.f2266l.sectionCount - 1);
            }
            C0549af c0549af = (C0549af) this.f2266l.sectionList.get(i3);
            if (i < c0549af.eEnd) {
                return c0549af;
            }
            i2 = i3 + 1;
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m1438e() {
        if (this.f2268n <= 0) {
            this.f2268n = 0;
            return true;
        }
        this.f2269o = this.f2268n;
        m1440g();
        m1426k();
        return false;
    }

    /* JADX INFO: renamed from: f */
    protected void m1439f() {
        this.f2270p.clear();
        if (this.f2269o > this.f2266l.eLenght) {
            this.f2269o = this.f2266l.eLenght;
        }
        String strReplaceAll = ConstantsUI.PREF_FILE_PATH;
        while (true) {
            String str = strReplaceAll;
            if (this.f2270p.size() >= this.f2267m || this.f2269o >= this.f2266l.eLenght) {
                return;
            }
            byte[] bArrM1434c = m1434c(this.f2269o);
            this.f2269o += bArrM1434c.length;
            try {
                strReplaceAll = new String(bArrM1434c, this.f2277w);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                strReplaceAll = str;
            }
            if (strReplaceAll.indexOf(SpecilApiUtil.LINE_SEP_W) != -1) {
                strReplaceAll = strReplaceAll.replaceAll(SpecilApiUtil.LINE_SEP_W, "  ");
            } else if (strReplaceAll.indexOf(SpecilApiUtil.LINE_SEP) != -1) {
                strReplaceAll = strReplaceAll.replaceAll(SpecilApiUtil.LINE_SEP, " ");
            }
            if (strReplaceAll.length() == 0) {
                this.f2270p.add(strReplaceAll);
            }
            while (strReplaceAll.length() > 0) {
                int iBreakText = this.f2255a.breakText(strReplaceAll, true, this.f2264j, null);
                try {
                    if (Character.isLetter(strReplaceAll.charAt(iBreakText))) {
                        iBreakText = C0204e.m667b(strReplaceAll, iBreakText - 1);
                    }
                } catch (Exception e2) {
                }
                this.f2270p.add(strReplaceAll.substring(0, iBreakText));
                strReplaceAll = strReplaceAll.substring(iBreakText);
                if (this.f2270p.size() >= this.f2267m) {
                    break;
                }
            }
            if (strReplaceAll.length() != 0) {
                try {
                    this.f2269o -= strReplaceAll.getBytes(this.f2277w).length;
                } catch (UnsupportedEncodingException e3) {
                    e3.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: g */
    protected void m1440g() {
        String str;
        this.f2270p.clear();
        if (this.f2268n < 0) {
            this.f2268n = 0;
        }
        String strReplaceAll = ConstantsUI.PREF_FILE_PATH;
        while (true) {
            String str2 = strReplaceAll;
            if (this.f2270p.size() >= this.f2267m || this.f2268n <= 0) {
                break;
            }
            byte[] bArrM1432b = m1432b(this.f2268n);
            this.f2268n -= bArrM1432b.length;
            try {
                str = new String(bArrM1432b, this.f2277w);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                str = str2;
            }
            strReplaceAll = str.replaceAll(SpecilApiUtil.LINE_SEP_W, "  ").replaceAll(SpecilApiUtil.LINE_SEP, " ");
            if (strReplaceAll.length() == 0) {
                this.f2270p.add(0, strReplaceAll);
            } else {
                Vector vector = new Vector();
                while (strReplaceAll.length() > 0) {
                    int iBreakText = this.f2255a.breakText(strReplaceAll, true, this.f2264j, null);
                    try {
                        if (Character.isLetter(strReplaceAll.charAt(iBreakText))) {
                            iBreakText = C0204e.m667b(strReplaceAll, iBreakText - 1);
                        }
                    } catch (Exception e2) {
                    }
                    vector.add(strReplaceAll.substring(0, iBreakText));
                    strReplaceAll = strReplaceAll.substring(iBreakText);
                }
                this.f2270p.addAll(0, vector);
            }
        }
        while (this.f2270p.size() > this.f2267m) {
            try {
                this.f2268n = ((String) this.f2270p.get(0)).getBytes(this.f2277w).length + this.f2268n;
                this.f2270p.remove(0);
            } catch (UnsupportedEncodingException e3) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public int m1441h() {
        return this.f2266l.eLenght;
    }

    /* JADX INFO: renamed from: i */
    public String m1442i() {
        if (this.f2270p.size() <= 0) {
            return "未命名标签";
        }
        String str = (String) this.f2270p.get(0);
        return C0204e.m666a(str) ? "未命名标签" : str;
    }

    /* JADX INFO: renamed from: j */
    public void m1443j() {
        try {
            if (this.f2256b != null) {
                this.f2256b.recycle();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        f2252C = null;
    }
}
