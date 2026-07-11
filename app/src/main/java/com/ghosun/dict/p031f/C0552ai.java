package com.ghosun.dict.p031f;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ghosun.dict.f.ai */
/* JADX INFO: loaded from: classes.dex */
public class C0552ai implements Serializable {

    /* JADX INFO: renamed from: d */
    public int f2206d;

    /* JADX INFO: renamed from: e */
    public int f2207e;

    /* JADX INFO: renamed from: f */
    public int f2208f;

    /* JADX INFO: renamed from: a */
    public int f2203a = 0;

    /* JADX INFO: renamed from: b */
    public int f2204b = 68;

    /* JADX INFO: renamed from: c */
    public int f2205c = 0;

    /* JADX INFO: renamed from: g */
    public int f2209g = 0;

    /* JADX INFO: renamed from: h */
    public int f2210h = 0;

    /* JADX INFO: renamed from: i */
    public int f2211i = 0;

    /* JADX INFO: renamed from: j */
    public int f2212j = 0;

    /* JADX INFO: renamed from: k */
    public int f2213k = 0;

    /* JADX INFO: renamed from: l */
    public int f2214l = 0;

    /* JADX INFO: renamed from: m */
    public int f2215m = 0;

    /* JADX INFO: renamed from: n */
    public int f2216n = 0;

    /* JADX INFO: renamed from: o */
    public int f2217o = 0;

    /* JADX INFO: renamed from: p */
    public int f2218p = 0;

    /* JADX INFO: renamed from: q */
    public int f2219q = 0;

    /* JADX INFO: renamed from: r */
    public int f2220r = 0;

    /* JADX INFO: renamed from: s */
    public int f2221s = 0;

    /* JADX INFO: renamed from: t */
    public int f2222t = 0;

    /* JADX INFO: renamed from: u */
    public int f2223u = 0;

    /* JADX INFO: renamed from: v */
    public int f2224v = 0;

    /* JADX INFO: renamed from: w */
    public int f2225w = 0;

    /* JADX INFO: renamed from: x */
    public int f2226x = 0;

    /* JADX INFO: renamed from: y */
    public String f2227y = "ȫ���ʻ�";

    /* JADX INFO: renamed from: z */
    public String f2228z = "�и��ʻ�";

    /* JADX INFO: renamed from: A */
    public String f2193A = "GRE�ʻ�";

    /* JADX INFO: renamed from: B */
    public String f2194B = "�о���ʻ�";

    /* JADX INFO: renamed from: C */
    public String f2195C = "�ļ��ʻ�";

    /* JADX INFO: renamed from: D */
    public String f2196D = "��ʻ�";

    /* JADX INFO: renamed from: E */
    public String f2197E = "רҵ�ļ�";

    /* JADX INFO: renamed from: F */
    public String f2198F = "רҵ�˼�";

    /* JADX INFO: renamed from: G */
    public String f2199G = "רҵ�˼�200";

    /* JADX INFO: renamed from: H */
    public String f2200H = "רҵ�˼�100";

    /* JADX INFO: renamed from: I */
    public List f2201I = new ArrayList();

    /* JADX INFO: renamed from: J */
    public Map f2202J = new HashMap();

    /* JADX INFO: renamed from: a */
    public void m1422a(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.limit();
        this.f2206d = byteBufferWrap.getInt();
        this.f2207e = byteBufferWrap.getInt();
        this.f2209g = byteBufferWrap.getInt();
        this.f2210h = byteBufferWrap.getInt();
        this.f2211i = byteBufferWrap.getInt();
        this.f2212j = byteBufferWrap.getInt();
        this.f2213k = byteBufferWrap.getInt();
        this.f2214l = byteBufferWrap.getInt();
        this.f2215m = byteBufferWrap.getInt();
        this.f2208f = byteBufferWrap.getInt();
        this.f2218p = byteBufferWrap.getInt();
        this.f2219q = byteBufferWrap.getInt();
        this.f2220r = byteBufferWrap.getInt();
        this.f2221s = byteBufferWrap.getInt();
        this.f2222t = byteBufferWrap.getInt();
        this.f2223u = byteBufferWrap.getInt();
        this.f2224v = byteBufferWrap.getInt();
        int i = 68;
        while (i < bArr.length) {
            int i2 = byteBufferWrap.getInt();
            int i3 = i + 4;
            C0553aj c0553aj = (C0553aj) this.f2202J.get(Integer.valueOf(i2));
            if (c0553aj == null) {
                getClass();
                c0553aj = new C0553aj(this);
                this.f2201I.add(Integer.valueOf(i2));
                this.f2202J.put(Integer.valueOf(i2), c0553aj);
                c0553aj.f2229a = i2;
            }
            C0553aj c0553aj2 = c0553aj;
            c0553aj2.getClass();
            C0554ak c0554ak = new C0554ak(c0553aj2);
            c0554ak.f2233a = byteBufferWrap.get();
            c0554ak.f2234b = byteBufferWrap.getInt();
            c0554ak.f2235c = byteBufferWrap.get();
            i = i3 + 6;
            c0553aj2.f2231c.add(c0554ak);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m1423b(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.limit();
        int i = 0;
        while (i < bArr.length) {
            int i2 = byteBufferWrap.getInt();
            int i3 = i + 4;
            C0553aj c0553aj = (C0553aj) this.f2202J.get(Integer.valueOf(i2));
            if (c0553aj == null) {
                getClass();
                c0553aj = new C0553aj(this);
                this.f2201I.add(Integer.valueOf(i2));
                this.f2202J.put(Integer.valueOf(i2), c0553aj);
                c0553aj.f2229a = i2;
            }
            C0553aj c0553aj2 = c0553aj;
            c0553aj2.getClass();
            C0554ak c0554ak = new C0554ak(c0553aj2);
            c0554ak.f2233a = byteBufferWrap.get();
            c0554ak.f2234b = byteBufferWrap.getInt();
            c0554ak.f2235c = byteBufferWrap.get();
            i = i3 + 6;
            c0553aj2.f2231c.add(c0554ak);
        }
    }
}
