package com.ghosun.dict.p027d;

import android.content.SharedPreferences;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p031f.C0574n;
import com.ghosun.dict.p031f.C0575o;
import com.ghosun.dict.p031f.C0576p;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.dict.d.b */
/* JADX INFO: loaded from: classes.dex */
public class C0495b {

    /* JADX INFO: renamed from: f */
    public static int f1996f;

    /* JADX INFO: renamed from: q */
    public static List f1997q;

    /* JADX INFO: renamed from: r */
    public static List f1998r;

    /* JADX INFO: renamed from: a */
    public boolean f1999a;

    /* JADX INFO: renamed from: b */
    public boolean f2000b;

    /* JADX INFO: renamed from: c */
    public int f2001c;

    /* JADX INFO: renamed from: d */
    int f2002d;

    /* JADX INFO: renamed from: e */
    int f2003e;

    /* JADX INFO: renamed from: h */
    int[] f2005h;

    /* JADX INFO: renamed from: i */
    public int f2006i;

    /* JADX INFO: renamed from: j */
    int f2007j;

    /* JADX INFO: renamed from: n */
    int f2011n;

    /* JADX INFO: renamed from: o */
    List f2012o;

    /* JADX INFO: renamed from: p */
    List f2013p;

    /* JADX INFO: renamed from: g */
    List f2004g = null;

    /* JADX INFO: renamed from: k */
    List f2008k = null;

    /* JADX INFO: renamed from: l */
    int[] f2009l = null;

    /* JADX INFO: renamed from: m */
    int[] f2010m = null;

    /* JADX INFO: renamed from: i */
    private void m1351i() {
        int i = 4;
        int i2 = 0;
        try {
            InputStream resourceAsStream = MyApplication.class.getResourceAsStream("/assets/e");
            byte[] bArr = new byte[resourceAsStream.available()];
            byte[] bArr2 = new byte[8192];
            int i3 = 0;
            while (true) {
                int i4 = resourceAsStream.read(bArr2);
                if (i4 <= 0) {
                    break;
                }
                System.arraycopy(bArr2, 0, bArr, i3, i4);
                i3 += i4;
            }
            resourceAsStream.close();
            byte[] bArr3 = new byte[4];
            System.arraycopy(bArr, 0, bArr3, 0, 4);
            this.f2011n = C0497c.m1376b(bArr3);
            this.f2013p = new ArrayList(this.f2011n);
            byte[] bArr4 = new byte[4];
            int i5 = 0;
            int i6 = 0;
            while (i5 < this.f2011n) {
                C0574n c0574n = new C0574n();
                System.arraycopy(bArr, i, bArr4, 0, 4);
                int iM1376b = C0497c.m1376b(bArr4) - 71;
                int i7 = i + 4;
                bArr4[0] = 0;
                System.arraycopy(bArr, i7, bArr4, 1, 3);
                int iM1376b2 = C0497c.m1376b(bArr4) - 71;
                int i8 = i7 + 3;
                byte b = bArr[i8];
                int i9 = i8 + 1;
                if (i2 != iM1376b2) {
                    this.f2009l[i6] = i5;
                    i6++;
                    i2 = iM1376b2;
                }
                c0574n.setEtymaId(iM1376b);
                c0574n.setWordId(iM1376b2);
                c0574n.subPos = b;
                this.f2013p.add(c0574n);
                i5++;
                i = i9;
            }
            this.f2009l[i6] = this.f2011n;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: j */
    private void m1352j() {
        short s = 0;
        try {
            InputStream resourceAsStream = MyApplication.class.getResourceAsStream("/assets/f");
            byte[] bArr = new byte[resourceAsStream.available()];
            byte[] bArr2 = new byte[8192];
            int i = 0;
            while (true) {
                int i2 = resourceAsStream.read(bArr2);
                if (i2 <= 0) {
                    break;
                }
                System.arraycopy(bArr2, 0, bArr, i, i2);
                i += i2;
            }
            resourceAsStream.close();
            byte[] bArr3 = new byte[4];
            System.arraycopy(bArr, 0, bArr3, 0, 4);
            this.f2011n = C0497c.m1376b(bArr3);
            this.f2012o = new ArrayList(this.f2011n);
            byte[] bArr4 = new byte[4];
            short s2 = 0;
            int i3 = 4;
            for (int i4 = 0; i4 < this.f2011n; i4++) {
                C0574n c0574n = new C0574n();
                System.arraycopy(bArr, i3, bArr4, 0, 2);
                short sM1374a = (short) (((short) C0497c.m1374a(bArr4)) - 71);
                int i5 = i3 + 2;
                bArr4[0] = 0;
                System.arraycopy(bArr, i5, bArr4, 1, 3);
                int iM1376b = C0497c.m1376b(bArr4) - 71;
                i3 = i5 + 3 + 2;
                if (s != sM1374a) {
                    this.f2010m[s2] = i4;
                    s2 = (short) (s2 + 1);
                    s = sM1374a;
                }
                c0574n.setEtymaId(sM1374a);
                c0574n.setWordId(iM1376b);
                this.f2012o.add(c0574n);
            }
            this.f2010m[s2] = this.f2011n;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: k */
    private void m1353k() {
        this.f2002d = 0;
        this.f2003e = 0;
        try {
            InputStream resourceAsStream = MyApplication.class.getResourceAsStream("/assets/c");
            byte[] bArr = new byte[resourceAsStream.available()];
            byte[] bArr2 = new byte[8192];
            int i = 0;
            while (true) {
                int i2 = resourceAsStream.read(bArr2);
                if (i2 <= 0) {
                    break;
                }
                System.arraycopy(bArr2, 0, bArr, i, i2);
                i += i2;
            }
            resourceAsStream.close();
            byte[] bArr3 = new byte[4];
            System.arraycopy(bArr, 0, bArr3, 0, 4);
            f1996f = C0497c.m1376b(bArr3);
            this.f2004g = new ArrayList(f1996f);
            this.f2010m = new int[f1996f + 1];
            byte[] bArr4 = new byte[2];
            int i3 = 4;
            int i4 = 0;
            while (i4 < f1996f) {
                C0575o c0575o = new C0575o();
                System.arraycopy(bArr, i3, bArr4, 0, 2);
                int iM1374a = C0497c.m1374a(bArr4);
                c0575o.setEtymaId((short) (i4 + 1));
                int i5 = (iM1374a & 49152) >> 14;
                c0575o.setType((byte) i5);
                int i6 = i3 + 2;
                if (i5 == 2) {
                    this.f2002d++;
                } else {
                    this.f2003e++;
                }
                int i7 = bArr[i6];
                int i8 = i6 + 1;
                byte[] bArr5 = new byte[i7];
                System.arraycopy(bArr, i8, bArr5, 0, i7);
                c0575o.setWord(bArr5);
                int i9 = i8 + i7;
                System.arraycopy(bArr, i9, bArr4, 0, 2);
                int iM1374a2 = C0497c.m1374a(bArr4);
                int i10 = i9 + 2;
                byte[] bArr6 = new byte[iM1374a2];
                System.arraycopy(bArr, i10, bArr6, 0, iM1374a2);
                c0575o.setMeaning(bArr6);
                int i11 = i10 + iM1374a2;
                int i12 = bArr[i11];
                int i13 = i11 + 1;
                if (i12 > 0) {
                    i13 += i12 * 2;
                }
                this.f2004g.add(c0575o);
                i4++;
                i3 = i13 + 2;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public int m1354a(String str) {
        byte[] bytes = null;
        try {
            bytes = str.getBytes("utf-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        return m1355a(bytes, 0, this.f2007j - 1);
    }

    /* JADX INFO: renamed from: a */
    int m1355a(byte[] bArr, int i, int i2) {
        if (i2 - i == 1) {
            if (C0502h.m1405a(bArr, ((C0576p) this.f2008k.get(i)).getWord()) == 0) {
                return i;
            }
            if (C0502h.m1405a(bArr, ((C0576p) this.f2008k.get(i2)).getWord()) == 0) {
                return i2;
            }
            return -1;
        }
        int i3 = ((i2 - i) / 2) + i;
        int iM1405a = C0502h.m1405a(bArr, ((C0576p) this.f2008k.get(i3)).getWord());
        if (iM1405a == 0) {
            return i3;
        }
        if (iM1405a <= 0) {
            i2 = i3;
            i3 = i;
        }
        return m1355a(bArr, i3, i2);
    }

    /* JADX INFO: renamed from: a */
    public void m1356a() {
        m1353k();
        m1363c();
        m1352j();
        m1351i();
        m1360b();
    }

    /* JADX INFO: renamed from: a */
    public void m1357a(int i) {
        f1997q.clear();
        int i2 = this.f2009l[i];
        int i3 = this.f2009l[i + 1];
        for (int i4 = i2; i4 < i3; i4++) {
            int etymaId = ((C0574n) this.f2013p.get(i4)).getEtymaId();
            byte b = ((C0574n) this.f2013p.get(i4)).subPos;
            if (etymaId < 10000) {
                C0575o c0575o = (C0575o) this.f2004g.get(etymaId - 1);
                c0575o.setSubpos((byte) (b + 10));
                f1997q.add(c0575o);
            } else {
                C0575o c0575o2 = new C0575o();
                c0575o2.setEtymaId(etymaId);
                f1997q.add(c0575o2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1358a(SharedPreferences sharedPreferences) {
        f1997q = new ArrayList();
        f1998r = new ArrayList();
        this.f2001c = sharedPreferences.getInt("etyma_book_mark", 0);
        this.f2000b = sharedPreferences.getBoolean("etyma_show_meaning", false);
        this.f1999a = sharedPreferences.getBoolean("showPrefix", false);
    }

    /* JADX INFO: renamed from: b */
    public int m1359b(byte[] bArr, int i, int i2) {
        if (i2 - i == 1) {
            return C0502h.m1405a(bArr, ((C0575o) this.f2004g.get(this.f2005h[i])).getWord()) <= 0 ? i : i2;
        }
        int i3 = ((i2 - i) / 2) + i;
        int iM1405a = C0502h.m1405a(bArr, ((C0575o) this.f2004g.get(this.f2005h[i3])).getWord());
        if (iM1405a == 0) {
            return i3;
        }
        if (iM1405a <= 0) {
            i2 = i3;
            i3 = i;
        }
        return m1359b(bArr, i3, i2);
    }

    /* JADX INFO: renamed from: b */
    public void m1360b() {
        int i = this.f2002d;
        if (this.f1999a) {
            i += this.f2003e;
        }
        this.f2005h = new int[i];
        this.f2006i = i;
        int i2 = 0;
        for (int i3 = 0; i3 < f1996f; i3++) {
            if (((C0575o) this.f2004g.get(i3)).getType() == 2) {
                this.f2005h[i2] = i3;
                i2++;
            } else if (this.f1999a) {
                this.f2005h[i2] = i3;
                i2++;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m1361b(int i) {
        f1998r.clear();
        int i2 = this.f2010m[i - 1];
        int i3 = this.f2010m[i];
        for (int i4 = i2; i4 < i3; i4++) {
            f1998r.add((C0576p) this.f2008k.get(((C0574n) this.f2012o.get(i4)).getWordId() - 1));
        }
    }

    /* JADX INFO: renamed from: c */
    public C0575o m1362c(int i) {
        if (i < 0 || i >= this.f2006i) {
            return null;
        }
        return (C0575o) this.f2004g.get(this.f2005h[i]);
    }

    /* JADX INFO: renamed from: c */
    public void m1363c() {
        try {
            InputStream resourceAsStream = MyApplication.class.getResourceAsStream("/assets/d");
            byte[] bArr = new byte[resourceAsStream.available()];
            byte[] bArr2 = new byte[8192];
            int i = 0;
            while (true) {
                int i2 = resourceAsStream.read(bArr2);
                if (i2 <= 0) {
                    break;
                }
                System.arraycopy(bArr2, 0, bArr, i, i2);
                i += i2;
            }
            resourceAsStream.close();
            byte[] bArr3 = new byte[4];
            System.arraycopy(bArr, 0, bArr3, 0, 4);
            this.f2007j = C0497c.m1376b(bArr3);
            this.f2008k = new ArrayList(this.f2007j);
            this.f2009l = new int[this.f2007j + 1];
            int i3 = 4;
            int i4 = 0;
            while (i4 < this.f2007j) {
                C0576p c0576p = new C0576p();
                c0576p.setWordId(i4 + 1);
                int i5 = bArr[i3];
                int i6 = i3 + 1;
                byte[] bArr4 = new byte[i5];
                System.arraycopy(bArr, i6, bArr4, 0, i5);
                c0576p.setWord(bArr4);
                int i7 = i6 + i5;
                int i8 = bArr[i7];
                int i9 = i7 + 1;
                if (i8 > 0) {
                    byte[] bArr5 = new byte[i8];
                    System.arraycopy(bArr, i9, bArr5, 0, i8);
                    c0576p.setMeaning(bArr5);
                    i9 += i8;
                }
                int i10 = i9 + 2;
                this.f2008k.add(c0576p);
                i4++;
                i3 = i10;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    public int m1364d(int i) {
        if (i < 0 || i >= this.f2006i) {
            return -1;
        }
        return this.f2005h[i];
    }

    /* JADX INFO: renamed from: d */
    public final boolean m1365d() {
        return this.f1999a;
    }

    /* JADX INFO: renamed from: e */
    public C0575o m1366e(int i) {
        if (i < 0 || i >= f1996f) {
            return null;
        }
        return (C0575o) this.f2004g.get(i);
    }

    /* JADX INFO: renamed from: e */
    public void m1367e() {
        this.f1999a = !this.f1999a;
        SharedPreferences.Editor editorEdit = MyApplication.f546b.edit();
        editorEdit.putBoolean("showPrefix", this.f1999a);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: f */
    public C0576p m1368f(int i) {
        if (i < 0 || i >= this.f2007j) {
            return null;
        }
        return (C0576p) this.f2008k.get(i);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m1369f() {
        return this.f2000b;
    }

    /* JADX INFO: renamed from: g */
    public void m1370g() {
        this.f2000b = !this.f2000b;
        SharedPreferences.Editor editorEdit = MyApplication.f546b.edit();
        editorEdit.putBoolean("etyma_show_meaning", this.f2000b);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: g */
    public void m1371g(int i) {
        this.f2001c = i;
        SharedPreferences.Editor editorEdit = MyApplication.f546b.edit();
        editorEdit.putInt("etyma_book_mark", i);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: h */
    public final int m1372h() {
        return this.f2001c;
    }
}
