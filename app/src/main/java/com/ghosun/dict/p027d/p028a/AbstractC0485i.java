package com.ghosun.dict.p027d.p028a;

import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: com.ghosun.dict.d.a.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0485i {

    /* JADX INFO: renamed from: a */
    public int f1974a;

    /* JADX INFO: renamed from: b */
    public int f1975b;

    /* JADX INFO: renamed from: c */
    public int f1976c;

    /* JADX INFO: renamed from: e */
    public int[] f1978e;

    /* JADX INFO: renamed from: f */
    public short[] f1979f;

    /* JADX INFO: renamed from: g */
    public int[] f1980g;

    /* JADX INFO: renamed from: h */
    public short[] f1981h;

    /* JADX INFO: renamed from: j */
    private byte[] f1983j;

    /* JADX INFO: renamed from: k */
    private RandomAccessFile f1984k;

    /* JADX INFO: renamed from: d */
    public int f1977d = 0;

    /* JADX INFO: renamed from: i */
    public boolean f1982i = false;

    /* JADX INFO: renamed from: a */
    private int m1336a(byte[] bArr, int i, int i2) {
        if (i >= 0 && i2 < this.f1977d) {
            if (i2 - i == 1) {
                byte[] bArr2 = new byte[this.f1979f[i]];
                System.arraycopy(this.f1983j, this.f1978e[i], bArr2, 0, this.f1979f[i]);
                if (m1337b(bArr, bArr2) == 0) {
                    return i;
                }
                byte[] bArr3 = new byte[this.f1979f[i2]];
                System.arraycopy(this.f1983j, this.f1978e[i2], bArr3, 0, this.f1979f[i2]);
                if (m1337b(bArr, bArr3) == 0) {
                    return i2;
                }
                return -1;
            }
            int i3 = ((i2 - i) / 2) + i;
            byte[] bArr4 = new byte[this.f1979f[i3]];
            System.arraycopy(this.f1983j, this.f1978e[i3], bArr4, 0, this.f1979f[i3]);
            int iM1337b = m1337b(bArr, bArr4);
            if (iM1337b == 0) {
                return i3;
            }
            if (iM1337b <= 0) {
                i2 = i3;
                i3 = i;
            }
            return m1336a(bArr, i3, i2);
        }
        return -1;
    }

    /* JADX INFO: renamed from: b */
    private int m1337b(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int length2 = bArr2.length;
        for (int i = 0; i < length && i < length2; i++) {
            int i2 = bArr[i];
            int i3 = bArr2[i];
            if (i3 >= 65 && i3 <= 90) {
                i3 += 32;
            }
            if (i2 >= 65 && i2 <= 90) {
                i2 += 32;
            }
            if (i2 > i3) {
                return 1;
            }
            if (i2 < i3) {
                return -1;
            }
        }
        if (length2 > length) {
            return -1;
        }
        return length <= length2 ? 0 : 1;
    }

    /* JADX INFO: renamed from: a */
    public int m1338a(byte[] bArr) {
        return m1336a(bArr, 0, this.f1977d - 1);
    }

    /* JADX INFO: renamed from: a */
    int m1339a(byte[] bArr, byte[] bArr2) {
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
    public abstract String mo1335a();

    /* JADX INFO: renamed from: a */
    public boolean m1340a(int i, byte[] bArr) {
        return i >= 0 && i < this.f1977d && m1339a(bArr, m1344b(i)) == 0;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m1341a(int i) {
        return m1342a(this.f1980g[i], this.f1981h[i]);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m1342a(int i, int i2) {
        byte[] bArr = new byte[i2];
        try {
            this.f1984k.seek(i + 16 + this.f1975b + this.f1976c);
            this.f1984k.read(bArr);
        } catch (IOException e) {
            e.printStackTrace();
        }
        for (int i3 = 0; i3 < bArr.length; i3++) {
            bArr[i3] = (byte) (bArr[i3] ^ 36);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    public boolean m1343b() {
        C0486j c0486j = new C0486j();
        this.f1982i = c0486j.m1350a(mo1335a());
        if (!this.f1982i) {
            return this.f1982i;
        }
        this.f1974a = c0486j.f1985a;
        this.f1975b = c0486j.f1986b;
        this.f1976c = c0486j.f1987c;
        this.f1977d = c0486j.f1989e;
        this.f1978e = c0486j.f1990f;
        this.f1979f = c0486j.f1991g;
        this.f1983j = c0486j.f1992h;
        this.f1980g = c0486j.f1993i;
        this.f1981h = c0486j.f1994j;
        this.f1984k = c0486j.f1995k;
        return this.f1982i;
    }

    /* JADX INFO: renamed from: b */
    public byte[] m1344b(int i) {
        if (i < 0) {
            i = 0;
        }
        if (i >= this.f1977d) {
            return null;
        }
        byte[] bArr = new byte[this.f1979f[i]];
        System.arraycopy(this.f1983j, this.f1978e[i], bArr, 0, this.f1979f[i]);
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    public void m1345c() {
        this.f1977d = 0;
        this.f1978e = null;
        this.f1979f = null;
        this.f1983j = null;
        this.f1980g = null;
        this.f1981h = null;
        if (this.f1984k != null) {
            try {
                this.f1984k.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        this.f1982i = false;
    }

    /* JADX INFO: renamed from: c */
    public byte[] m1346c(int i) {
        if (i < 0) {
            i = 0;
        }
        if (i >= this.f1977d) {
            return null;
        }
        return m1341a(i);
    }
}
