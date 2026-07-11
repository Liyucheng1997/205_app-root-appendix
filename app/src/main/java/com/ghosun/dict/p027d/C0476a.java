package com.ghosun.dict.p027d;

import android.content.SharedPreferences;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p031f.C0571k;
import com.tencent.p037mm.sdk.platformtools.LocaleUtil;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.ghosun.dict.d.a */
/* JADX INFO: loaded from: classes.dex */
public class C0476a {

    /* JADX INFO: renamed from: A */
    private boolean f1943A;

    /* JADX INFO: renamed from: B */
    private boolean f1944B;

    /* JADX INFO: renamed from: C */
    private int f1945C;

    /* JADX INFO: renamed from: D */
    private boolean f1946D;

    /* JADX INFO: renamed from: E */
    private boolean f1947E;

    /* JADX INFO: renamed from: a */
    public int f1948a;

    /* JADX INFO: renamed from: b */
    byte[] f1949b;

    /* JADX INFO: renamed from: c */
    int[] f1950c;

    /* JADX INFO: renamed from: d */
    public int[] f1951d;

    /* JADX INFO: renamed from: e */
    public short[] f1952e;

    /* JADX INFO: renamed from: f */
    public int[] f1953f;

    /* JADX INFO: renamed from: g */
    public short[] f1954g;

    /* JADX INFO: renamed from: h */
    public int[] f1955h;

    /* JADX INFO: renamed from: i */
    public short[] f1956i;

    /* JADX INFO: renamed from: j */
    public byte[] f1957j;

    /* JADX INFO: renamed from: k */
    public int f1958k = 0;

    /* JADX INFO: renamed from: l */
    public int f1959l = 0;

    /* JADX INFO: renamed from: m */
    public int f1960m = 0;

    /* JADX INFO: renamed from: n */
    public int f1961n = 0;

    /* JADX INFO: renamed from: o */
    public int f1962o = 0;

    /* JADX INFO: renamed from: p */
    public int f1963p;

    /* JADX INFO: renamed from: q */
    public int f1964q;

    /* JADX INFO: renamed from: r */
    public int f1965r;

    /* JADX INFO: renamed from: s */
    public int f1966s;

    /* JADX INFO: renamed from: t */
    public int f1967t;

    /* JADX INFO: renamed from: u */
    public int f1968u;

    /* JADX INFO: renamed from: v */
    public int f1969v;

    /* JADX INFO: renamed from: w */
    public int f1970w;

    /* JADX INFO: renamed from: x */
    public int f1971x;

    /* JADX INFO: renamed from: y */
    private RandomAccessFile f1972y;

    /* JADX INFO: renamed from: z */
    private boolean f1973z;

    /* JADX INFO: renamed from: a */
    private int m1291a(byte[] bArr, int i, int i2) {
        int i3 = this.f1950c[i];
        if (i2 - i == 1) {
            byte[] bArr2 = new byte[this.f1952e[i3]];
            System.arraycopy(this.f1949b, this.f1951d[i3], bArr2, 0, this.f1952e[i3]);
            return m1293b(bArr, bArr2) <= 0 ? i : i2;
        }
        int i4 = ((i2 - i) / 2) + i;
        int i5 = this.f1950c[i4];
        byte[] bArr3 = new byte[this.f1952e[i5]];
        System.arraycopy(this.f1949b, this.f1951d[i5], bArr3, 0, this.f1952e[i5]);
        int iM1293b = m1293b(bArr, bArr3);
        if (iM1293b == 0) {
            return i4;
        }
        if (iM1293b <= 0) {
            i2 = i4;
            i4 = i;
        }
        return m1291a(bArr, i4, i2);
    }

    /* JADX INFO: renamed from: b */
    private int m1292b(byte[] bArr, int i, int i2) {
        int i3 = this.f1950c[i];
        if (i2 - i == 1) {
            byte[] bArr2 = new byte[this.f1952e[i3]];
            System.arraycopy(this.f1949b, this.f1951d[i3], bArr2, 0, this.f1952e[i3]);
            return m1297a(bArr, bArr2) <= 0 ? i : i2;
        }
        int i4 = ((i2 - i) / 2) + i;
        int i5 = this.f1950c[i4];
        byte[] bArr3 = new byte[this.f1952e[i5]];
        System.arraycopy(this.f1949b, this.f1951d[i5], bArr3, 0, this.f1952e[i5]);
        int iM1297a = m1297a(bArr, bArr3);
        if (iM1297a == 0) {
            return i4;
        }
        if (iM1297a <= 0) {
            i2 = i4;
            i4 = i;
        }
        return m1292b(bArr, i4, i2);
    }

    /* JADX INFO: renamed from: b */
    private int m1293b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int length2 = bArr2.length;
        for (int i = 0; i < length && i < length2; i++) {
            byte b = bArr[i];
            int i2 = bArr2[i];
            if (i2 >= 65 && i2 <= 90) {
                i2 += 32;
            }
            if (b > i2) {
                return 1;
            }
            if (b < i2) {
                return -1;
            }
        }
        if (length2 > length) {
            return -1;
        }
        return length <= length2 ? 0 : 1;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0367 A[PHI: r1 r2
  0x0367: PHI (r1v95 int) = 
  (r1v2 int)
  (r1v15 int)
  (r1v19 int)
  (r1v30 int)
  (r1v34 int)
  (r1v49 int)
  (r1v60 int)
  (r1v69 int)
  (r1v72 int)
  (r1v84 int)
  (r1v87 int)
  (r1v100 int)
  (r1v103 int)
 binds: [B:60:0x02a1, B:65:0x02e2, B:67:0x0303, B:55:0x0260, B:57:0x0281, B:49:0x021e, B:41:0x01ac, B:32:0x014b, B:34:0x015b, B:22:0x00da, B:24:0x00ea, B:12:0x006b, B:14:0x007b] A[DONT_GENERATE, DONT_INLINE]
  0x0367: PHI (r2v87 java.lang.String) = 
  (r2v14 java.lang.String)
  (r2v17 java.lang.String)
  (r2v21 java.lang.String)
  (r2v32 java.lang.String)
  (r2v36 java.lang.String)
  (r2v47 java.lang.String)
  (r2v59 java.lang.String)
  (r2v67 java.lang.String)
  (r2v68 java.lang.String)
  (r2v78 java.lang.String)
  (r2v79 java.lang.String)
  (r2v91 java.lang.String)
  (r2v92 java.lang.String)
 binds: [B:60:0x02a1, B:65:0x02e2, B:67:0x0303, B:55:0x0260, B:57:0x0281, B:49:0x021e, B:41:0x01ac, B:32:0x014b, B:34:0x015b, B:22:0x00da, B:24:0x00ea, B:12:0x006b, B:14:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: b */
    private String[] m1294b(String str) {
        int iM1308c;
        String strSubstring;
        String strTrim = str.toLowerCase().trim();
        int iM1308c2 = m1308c(strTrim.getBytes());
        if (iM1308c2 == -1) {
            int length = strTrim.length();
            if ("ed".equals(strTrim.substring(length - 2, length))) {
                if ("ied".equals(strTrim.substring(length - 3, length))) {
                    String str2 = String.valueOf(strTrim.substring(0, length - 3)) + 'y';
                    strTrim = str2;
                    iM1308c = m1308c(str2.getBytes());
                } else {
                    strSubstring = strTrim.substring(0, length - 1);
                    iM1308c2 = m1308c(strSubstring.getBytes());
                    if (iM1308c2 == -1) {
                        strSubstring = strTrim.substring(0, length - 2);
                        iM1308c2 = m1308c(strSubstring.getBytes());
                        if (iM1308c2 == -1) {
                            String strSubstring2 = strTrim.substring(0, length - 3);
                            strTrim = strSubstring2;
                            iM1308c = m1308c(strSubstring2.getBytes());
                        } else {
                            strTrim = strSubstring;
                            iM1308c = iM1308c2;
                        }
                    } else {
                        strTrim = strSubstring;
                        iM1308c = iM1308c2;
                    }
                }
            } else if ("er".equals(strTrim.substring(length - 2, length))) {
                if ("ier".equals(strTrim.substring(length - 3, length))) {
                    String str3 = String.valueOf(strTrim.substring(0, length - 3)) + 'y';
                    strTrim = str3;
                    iM1308c = m1308c(str3.getBytes());
                } else {
                    strSubstring = strTrim.substring(0, length - 1);
                    iM1308c2 = m1308c(strSubstring.getBytes());
                    if (iM1308c2 == -1) {
                        strSubstring = strTrim.substring(0, length - 2);
                        iM1308c2 = m1308c(strSubstring.getBytes());
                        if (iM1308c2 == -1) {
                            String strSubstring3 = strTrim.substring(0, length - 3);
                            strTrim = strSubstring3;
                            iM1308c = m1308c(strSubstring3.getBytes());
                        } else {
                            strTrim = strSubstring;
                            iM1308c = iM1308c2;
                        }
                    } else {
                        strTrim = strSubstring;
                        iM1308c = iM1308c2;
                    }
                }
            } else if ("est".equals(strTrim.substring(length - 3, length))) {
                if ("iest".equals(strTrim.substring(length - 4, length))) {
                    String str4 = String.valueOf(strTrim.substring(0, length - 4)) + 'y';
                    strTrim = str4;
                    iM1308c = m1308c(str4.getBytes());
                } else {
                    strSubstring = strTrim.substring(0, length - 2);
                    iM1308c2 = m1308c(strSubstring.getBytes());
                    if (iM1308c2 == -1) {
                        strSubstring = strTrim.substring(0, length - 3);
                        iM1308c2 = m1308c(strSubstring.getBytes());
                        if (iM1308c2 == -1) {
                            String strSubstring4 = strTrim.substring(0, length - 4);
                            strTrim = strSubstring4;
                            iM1308c = m1308c(strSubstring4.getBytes());
                        } else {
                            strTrim = strSubstring;
                            iM1308c = iM1308c2;
                        }
                    } else {
                        strTrim = strSubstring;
                        iM1308c = iM1308c2;
                    }
                }
            } else if ("s".equals(strTrim.substring(length - 1, length))) {
                if ("ves".equals(strTrim.substring(length - 3, length))) {
                    strSubstring = String.valueOf(strTrim.substring(0, length - 3)) + 'f';
                    iM1308c2 = m1308c(strSubstring.getBytes());
                    if (iM1308c2 == -1) {
                        String str5 = String.valueOf(strTrim.substring(0, length - 3)) + 'e';
                        strTrim = str5;
                        iM1308c = m1308c(str5.getBytes());
                    } else {
                        strTrim = strSubstring;
                        iM1308c = iM1308c2;
                    }
                } else if ("ies".equals(strTrim.substring(length - 3, length))) {
                    String str6 = String.valueOf(strTrim.substring(0, length - 3)) + 'y';
                    strTrim = str6;
                    iM1308c = m1308c(str6.getBytes());
                } else if (LocaleUtil.SPANISH.equals(strTrim.substring(length - 2, length))) {
                    strSubstring = strTrim.substring(0, length - 1);
                    iM1308c2 = m1308c(strSubstring.getBytes());
                    if (iM1308c2 == -1) {
                        String strSubstring5 = strTrim.substring(0, length - 2);
                        strTrim = strSubstring5;
                        iM1308c = m1308c(strSubstring5.getBytes());
                    } else {
                        strTrim = strSubstring;
                        iM1308c = iM1308c2;
                    }
                } else {
                    String strSubstring6 = strTrim.substring(0, length - 1);
                    strTrim = strSubstring6;
                    iM1308c = m1308c(strSubstring6.getBytes());
                }
            } else if ("ing".equals(strTrim.substring(length - 3, length))) {
                strSubstring = strTrim.substring(0, length - 3);
                iM1308c2 = m1308c(strSubstring.getBytes());
                if (iM1308c2 == -1) {
                    strSubstring = String.valueOf(strTrim.substring(0, length - 3)) + 'e';
                    iM1308c2 = m1308c(strSubstring.getBytes());
                    if (iM1308c2 == -1) {
                        String strSubstring7 = strTrim.substring(0, length - 4);
                        strTrim = strSubstring7;
                        iM1308c = m1308c(strSubstring7.getBytes());
                    } else {
                        strTrim = strSubstring;
                        iM1308c = iM1308c2;
                    }
                } else {
                    strTrim = strSubstring;
                    iM1308c = iM1308c2;
                }
            } else {
                strSubstring = strTrim.substring(length - 2, length);
                if (!"ly".equals(strSubstring)) {
                    strTrim = strSubstring;
                    iM1308c = iM1308c2;
                } else if ("ily".equals(strTrim.substring(length - 3, length))) {
                    String str7 = String.valueOf(strTrim.substring(0, length - 3)) + 'y';
                    strTrim = str7;
                    iM1308c = m1308c(str7.getBytes());
                } else {
                    strSubstring = strTrim.substring(0, length - 2);
                    iM1308c2 = m1308c(strSubstring.getBytes());
                    if (iM1308c2 == -1) {
                        strSubstring = String.valueOf(strTrim.substring(0, length - 2)) + 'e';
                        iM1308c2 = m1308c(strSubstring.getBytes());
                        if (iM1308c2 == -1) {
                            String str8 = String.valueOf(strTrim.substring(0, length - 1)) + 'e';
                            strTrim = str8;
                            iM1308c = m1308c(str8.getBytes());
                        } else {
                            strTrim = strSubstring;
                            iM1308c = iM1308c2;
                        }
                    } else {
                        strTrim = strSubstring;
                        iM1308c = iM1308c2;
                    }
                }
            }
        } else {
            iM1308c = iM1308c2;
        }
        if (iM1308c == -1) {
            return null;
        }
        System.arraycopy(this.f1949b, this.f1951d[iM1308c], new byte[this.f1952e[iM1308c]], 0, this.f1952e[iM1308c]);
        try {
            return new String[]{strTrim, new String(m1302a(this.f1953f[iM1308c], this.f1954g[iM1308c]), "utf-8"), String.valueOf(iM1308c)};
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private int m1295c(byte[] bArr, int i, int i2) {
        if (i2 - i == 1) {
            byte[] bArr2 = new byte[this.f1952e[i]];
            System.arraycopy(this.f1949b, this.f1951d[i], bArr2, 0, this.f1952e[i]);
            if (m1293b(bArr, bArr2) == 0) {
                return i;
            }
            byte[] bArr3 = new byte[this.f1952e[i2]];
            System.arraycopy(this.f1949b, this.f1951d[i2], bArr3, 0, this.f1952e[i2]);
            if (m1293b(bArr, bArr3) == 0) {
                return i2;
            }
            return -1;
        }
        int i3 = ((i2 - i) / 2) + i;
        byte[] bArr4 = new byte[this.f1952e[i3]];
        System.arraycopy(this.f1949b, this.f1951d[i3], bArr4, 0, this.f1952e[i3]);
        int iM1293b = m1293b(bArr, bArr4);
        if (iM1293b == 0) {
            return i3;
        }
        if (iM1293b <= 0) {
            i2 = i3;
            i3 = i;
        }
        return m1295c(bArr, i3, i2);
    }

    /* JADX INFO: renamed from: a */
    public int m1296a(byte[] bArr) {
        return m1291a(bArr, 0, this.f1950c.length);
    }

    /* JADX INFO: renamed from: a */
    int m1297a(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int length2 = bArr2.length;
        for (int i = 1; i <= length && i <= length2; i++) {
            byte b = bArr[length - i];
            int i2 = bArr2[length2 - i];
            if (i2 >= 65 && i2 <= 90) {
                i2 += 32;
            }
            if (b > i2) {
                return 1;
            }
            if (b < i2) {
                return -1;
            }
        }
        if (length2 > length) {
            return -1;
        }
        return length <= length2 ? 0 : 1;
    }

    /* JADX INFO: renamed from: a */
    public void m1298a() {
        SharedPreferences.Editor editorEdit = MyApplication.f546b.edit();
        editorEdit.putBoolean("showPhrase", this.f1943A);
        editorEdit.putBoolean("showLevel", this.f1973z);
        editorEdit.putBoolean("showSpecial", this.f1944B);
        editorEdit.putBoolean("dict_show_meaning", this.f1946D);
        editorEdit.putInt("dict_book_mark", this.f1945C);
        editorEdit.putInt("dict_show_star", this.f1948a);
        editorEdit.putBoolean("showDictDesc", this.f1947E);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: a */
    public void m1299a(SharedPreferences sharedPreferences) {
        this.f1943A = sharedPreferences.getBoolean("showPhrase", false);
        this.f1973z = sharedPreferences.getBoolean("showLevel", false);
        this.f1944B = sharedPreferences.getBoolean("showSpecial", false);
        this.f1946D = sharedPreferences.getBoolean("dict_show_meaning", false);
        this.f1945C = sharedPreferences.getInt("dict_book_mark", 0);
        this.f1948a = sharedPreferences.getInt("dict_show_star", 2);
        this.f1947E = sharedPreferences.getBoolean("showDictDesc", false);
    }

    /* JADX INFO: renamed from: a */
    public void m1300a(boolean z) {
        this.f1973z = z;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m1301a(int i) {
        int i2 = this.f1953f[i];
        byte[] bArr = new byte[this.f1954g[i]];
        try {
            this.f1972y.seek(i2);
            this.f1972y.read(bArr);
        } catch (IOException e) {
            e.printStackTrace();
        }
        for (int i3 = 0; i3 < bArr.length; i3++) {
            bArr[i3] = (byte) (bArr[i3] ^ 36);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m1302a(int i, int i2) {
        byte[] bArr = new byte[i2];
        try {
            this.f1972y.seek(i);
            this.f1972y.read(bArr);
        } catch (IOException e) {
            e.printStackTrace();
        }
        for (int i3 = 0; i3 < bArr.length; i3++) {
            bArr[i3] = (byte) (bArr[i3] ^ 36);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    public String[] m1303a(String str) {
        String strSubstring;
        String[] strArrM1294b = m1294b(str);
        if (strArrM1294b != null && (strSubstring = strArrM1294b[1]) != null) {
            int iIndexOf = strSubstring.indexOf("<hr>");
            if (iIndexOf > 0) {
                strSubstring = strSubstring.substring(0, iIndexOf);
            }
            strArrM1294b[1] = strSubstring;
            return strArrM1294b;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public int m1304b(int i) {
        int length = this.f1950c.length;
        if (i < 0 || i >= length) {
            return -1;
        }
        return this.f1950c[i];
    }

    /* JADX INFO: renamed from: b */
    public int m1305b(byte[] bArr) {
        return m1292b(bArr, 0, this.f1950c.length);
    }

    /* JADX INFO: renamed from: b */
    public void m1306b() {
        C0498d c0498dM1378a = C0498d.m1378a();
        this.f1949b = c0498dM1378a.f2015a;
        this.f1951d = c0498dM1378a.f2016b;
        this.f1952e = c0498dM1378a.f2017c;
        this.f1953f = c0498dM1378a.f2018d;
        this.f1954g = c0498dM1378a.f2019e;
        this.f1955h = c0498dM1378a.f2020f;
        this.f1956i = c0498dM1378a.f2021g;
        this.f1957j = c0498dM1378a.f2022h;
        this.f1958k = c0498dM1378a.f2023i;
        this.f1959l = c0498dM1378a.f2024j;
        this.f1960m = c0498dM1378a.f2025k;
        this.f1961n = c0498dM1378a.f2026l;
        this.f1962o = c0498dM1378a.f2027m;
        this.f1963p = c0498dM1378a.f2028n;
        this.f1964q = c0498dM1378a.f2029o;
        this.f1965r = c0498dM1378a.f2030p;
        this.f1966s = c0498dM1378a.f2031q;
        this.f1967t = c0498dM1378a.f2032r;
        this.f1968u = c0498dM1378a.f2033s;
        this.f1969v = c0498dM1378a.f2034t;
        this.f1970w = c0498dM1378a.f2035u;
        this.f1971x = c0498dM1378a.f2036v;
        this.f1972y = c0498dM1378a.f2037w;
        m1310c();
    }

    /* JADX INFO: renamed from: b */
    public void m1307b(boolean z) {
        this.f1943A = z;
    }

    /* JADX INFO: renamed from: c */
    public int m1308c(byte[] bArr) {
        return m1295c(bArr, 0, this.f1958k);
    }

    /* JADX INFO: renamed from: c */
    public C0571k m1309c(int i) {
        C0571k c0571k = new C0571k();
        c0571k.f0id = i;
        if (i < 0) {
            i = 0;
        }
        if (i >= this.f1950c.length) {
            return null;
        }
        int i2 = this.f1950c[i];
        c0571k.type = this.f1957j[i2];
        c0571k.level = this.f1956i[i2];
        c0571k.pos = this.f1953f[i2];
        c0571k.length = this.f1954g[i2];
        c0571k.word = m1314e(i2);
        c0571k.meaning = m1316f(i2);
        return c0571k;
    }

    /* JADX INFO: renamed from: c */
    public void m1310c() {
        int i = 0;
        m1298a();
        if (this.f1973z) {
            int[] iArr = new int[this.f1962o];
            int i2 = 0;
            for (int i3 = 0; i3 < this.f1958k; i3++) {
                if (this.f1947E) {
                    if (((byte) (this.f1956i[this.f1955h[i3]] & this.f1948a)) != 0) {
                        iArr[i2] = this.f1955h[i3];
                        i2++;
                    }
                } else if ((this.f1956i[i3] & this.f1948a) != 0) {
                    iArr[i2] = i3;
                    i2++;
                }
            }
            if (i2 > 0) {
                this.f1950c = new int[i2];
                while (i < i2) {
                    this.f1950c[i] = iArr[i];
                    i++;
                }
                return;
            }
            return;
        }
        int i4 = this.f1959l;
        if (this.f1943A) {
            i4 += this.f1960m;
        }
        if (this.f1944B) {
            i4 += this.f1961n;
        }
        this.f1950c = new int[i4];
        int i5 = 0;
        while (i < this.f1958k) {
            int i6 = this.f1947E ? this.f1955h[i] : i;
            if (this.f1957j[i6] == 0) {
                if (this.f1947E) {
                    this.f1950c[i5] = this.f1955h[i];
                } else {
                    this.f1950c[i5] = i;
                }
                i5++;
            } else if (this.f1957j[i6] == 1) {
                if (this.f1944B) {
                    if (this.f1947E) {
                        this.f1950c[i5] = this.f1955h[i];
                    } else {
                        this.f1950c[i5] = i;
                    }
                    i5++;
                }
            } else if (this.f1957j[i6] == 3 && this.f1943A) {
                if (this.f1947E) {
                    this.f1950c[i5] = this.f1955h[i];
                } else {
                    this.f1950c[i5] = i;
                }
                i5++;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m1311c(boolean z) {
        this.f1944B = z;
    }

    /* JADX INFO: renamed from: d */
    public C0571k m1312d(int i) {
        if (i < 0) {
            i = 0;
        }
        if (i >= this.f1958k) {
            return null;
        }
        C0571k c0571k = new C0571k();
        c0571k.type = this.f1957j[i];
        c0571k.level = this.f1956i[i];
        c0571k.pos = this.f1953f[i];
        c0571k.length = this.f1954g[i];
        c0571k.word = m1314e(i);
        return c0571k;
    }

    /* JADX INFO: renamed from: d */
    public int[] m1313d() {
        int[] iArr = new int[this.f1962o];
        int i = 0;
        for (int i2 = 0; i2 < this.f1958k; i2++) {
            if ((m1318g(i2) & 1022) != 0) {
                iArr[i] = i2;
                i++;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: e */
    public byte[] m1314e(int i) {
        if (i < 0) {
            i = 0;
        }
        if (i >= this.f1958k) {
            return null;
        }
        byte[] bArr = new byte[this.f1952e[i]];
        System.arraycopy(this.f1949b, this.f1951d[i], bArr, 0, this.f1952e[i]);
        return bArr;
    }

    /* JADX INFO: renamed from: e */
    public int[] m1315e() {
        int[] iArr = new int[this.f1967t];
        int i = 0;
        for (int i2 = 0; i2 < this.f1958k; i2++) {
            if ((m1318g(i2) & 32) != 0) {
                iArr[i] = i2;
                i++;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: f */
    public byte[] m1316f(int i) {
        if (i < 0) {
            i = 0;
        }
        if (i >= this.f1958k) {
            return null;
        }
        return m1302a(this.f1953f[i], this.f1954g[i]);
    }

    /* JADX INFO: renamed from: f */
    public int[] m1317f() {
        int[] iArr = new int[this.f1966s];
        int i = 0;
        for (int i2 = 0; i2 < this.f1958k; i2++) {
            if ((m1318g(i2) & 2) != 0) {
                iArr[i] = i2;
                i++;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: g */
    public short m1318g(int i) {
        if (i >= 0 && i < this.f1958k) {
            return this.f1956i[i];
        }
        return (short) 0;
    }

    /* JADX INFO: renamed from: g */
    public int[] m1319g() {
        int[] iArr = new int[this.f1965r];
        int i = 0;
        for (int i2 = 0; i2 < this.f1958k; i2++) {
            if ((m1318g(i2) & 4) != 0) {
                iArr[i] = i2;
                i++;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: h */
    public void m1320h(int i) {
        this.f1945C = i;
        m1298a();
    }

    /* JADX INFO: renamed from: h */
    public int[] m1321h() {
        int[] iArr = new int[this.f1964q];
        int i = 0;
        for (int i2 = 0; i2 < this.f1958k; i2++) {
            if ((m1318g(i2) & 8) != 0) {
                iArr[i] = i2;
                i++;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: i */
    public int[] m1322i() {
        int[] iArr = new int[this.f1963p];
        int i = 0;
        for (int i2 = 0; i2 < this.f1958k; i2++) {
            if ((m1318g(i2) & 16) != 0) {
                iArr[i] = i2;
                i++;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: j */
    public int[] m1323j() {
        int[] iArr = new int[this.f1968u];
        int i = 0;
        for (int i2 = 0; i2 < this.f1958k; i2++) {
            if ((m1318g(i2) & 128) != 0) {
                iArr[i] = i2;
                i++;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: k */
    public int[] m1324k() {
        int[] iArr = new int[this.f1969v];
        int i = 0;
        for (int i2 = 0; i2 < this.f1958k; i2++) {
            if ((m1318g(i2) & 64) != 0) {
                iArr[i] = i2;
                i++;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: l */
    public int[] m1325l() {
        int[] iArr = new int[this.f1970w];
        int i = 0;
        for (int i2 = 0; i2 < this.f1958k; i2++) {
            if ((m1318g(i2) & 256) != 0) {
                iArr[i] = i2;
                i++;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: m */
    public int[] m1326m() {
        int[] iArr = new int[this.f1971x];
        int i = 0;
        for (int i2 = 0; i2 < this.f1958k; i2++) {
            if ((m1318g(i2) & 512) != 0) {
                iArr[i] = i2;
                i++;
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m1327n() {
        return this.f1973z;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m1328o() {
        return this.f1943A;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m1329p() {
        return this.f1944B;
    }

    /* JADX INFO: renamed from: q */
    public final int m1330q() {
        return this.f1945C;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m1331r() {
        return this.f1946D;
    }

    /* JADX INFO: renamed from: s */
    public void m1332s() {
        this.f1946D = !this.f1946D;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m1333t() {
        return this.f1947E;
    }

    /* JADX INFO: renamed from: u */
    public void m1334u() {
        this.f1947E = !this.f1947E;
    }
}
