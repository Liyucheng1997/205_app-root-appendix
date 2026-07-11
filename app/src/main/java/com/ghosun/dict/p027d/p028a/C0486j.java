package com.ghosun.dict.p027d.p028a;

import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p027d.C0497c;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: renamed from: com.ghosun.dict.d.a.j */
/* JADX INFO: loaded from: classes.dex */
public class C0486j {

    /* JADX INFO: renamed from: a */
    public int f1985a;

    /* JADX INFO: renamed from: b */
    public int f1986b;

    /* JADX INFO: renamed from: c */
    public int f1987c;

    /* JADX INFO: renamed from: d */
    public int f1988d;

    /* JADX INFO: renamed from: e */
    protected int f1989e = 0;

    /* JADX INFO: renamed from: f */
    protected int[] f1990f;

    /* JADX INFO: renamed from: g */
    protected short[] f1991g;

    /* JADX INFO: renamed from: h */
    protected byte[] f1992h;

    /* JADX INFO: renamed from: i */
    protected int[] f1993i;

    /* JADX INFO: renamed from: j */
    protected short[] f1994j;

    /* JADX INFO: renamed from: k */
    protected RandomAccessFile f1995k;

    /* JADX INFO: renamed from: b */
    private byte[] m1347b(RandomAccessFile randomAccessFile) throws IOException {
        byte[] bArr = new byte[this.f1987c];
        byte[] bArr2 = new byte[this.f1987c];
        int i = 0;
        do {
            int i2 = randomAccessFile.read(bArr2);
            if (i2 <= 0) {
                break;
            }
            for (int i3 = 0; i3 < i2; i3++) {
                bArr2[i3] = (byte) (bArr2[i3] ^ 36);
            }
            System.arraycopy(bArr2, 0, bArr, i, i2 + i <= this.f1987c ? i2 : this.f1987c - i);
            i += i2;
        } while (i < this.f1987c);
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    private byte[] m1348c(RandomAccessFile randomAccessFile) throws IOException {
        byte[] bArr = new byte[this.f1986b];
        byte[] bArr2 = new byte[this.f1986b];
        int i = 0;
        do {
            int i2 = randomAccessFile.read(bArr2);
            if (i2 <= 0) {
                break;
            }
            System.arraycopy(bArr2, 0, bArr, i, i2 + i <= this.f1986b ? i2 : this.f1986b - i);
            i += i2;
        } while (i < this.f1986b);
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    public void m1349a(RandomAccessFile randomAccessFile) throws IOException {
        this.f1995k = randomAccessFile;
        this.f1985a = randomAccessFile.readInt();
        this.f1986b = randomAccessFile.readInt();
        this.f1987c = randomAccessFile.readInt();
        this.f1988d = randomAccessFile.readInt();
        byte[] bArrM1348c = m1348c(randomAccessFile);
        randomAccessFile.seek(this.f1986b + 16);
        this.f1992h = m1347b(randomAccessFile);
        this.f1989e = C0497c.m1377b(bArrM1348c, 0);
        this.f1990f = new int[this.f1989e];
        this.f1991g = new short[this.f1989e];
        this.f1993i = new int[this.f1989e];
        this.f1994j = new short[this.f1989e];
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.f1989e; i3++) {
            short s = bArrM1348c[(i3 * 3) + 4];
            short sM1375a = C0497c.m1375a(bArrM1348c, (i3 * 3) + 4 + 1);
            this.f1990f[i3] = i2;
            this.f1991g[i3] = s;
            this.f1993i[i3] = i;
            this.f1994j[i3] = sM1375a;
            i2 += s + 1;
            i += sM1375a;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m1350a(String str) {
        File file = new File(String.valueOf(MyApplication.f547c) + FilePathGenerator.ANDROID_DIR_SEP + str);
        if (!file.exists()) {
            return false;
        }
        try {
            m1349a(new RandomAccessFile(file, "r"));
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
