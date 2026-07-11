package android.support.v4.p011b;

/* JADX INFO: renamed from: android.support.v4.b.c */
/* JADX INFO: loaded from: classes.dex */
public class C0060c {

    /* JADX INFO: renamed from: a */
    private static final Object f225a = new Object();

    /* JADX INFO: renamed from: b */
    private boolean f226b;

    /* JADX INFO: renamed from: c */
    private int[] f227c;

    /* JADX INFO: renamed from: d */
    private Object[] f228d;

    /* JADX INFO: renamed from: e */
    private int f229e;

    public C0060c() {
        this(10);
    }

    public C0060c(int i) {
        this.f226b = false;
        int iM202g = m202g(i);
        this.f227c = new int[iM202g];
        this.f228d = new Object[iM202g];
        this.f229e = 0;
    }

    /* JADX INFO: renamed from: a */
    private static int m199a(int[] iArr, int i, int i2, int i3) {
        int i4 = i - 1;
        int i5 = i + i2;
        while (i5 - i4 > 1) {
            int i6 = (i5 + i4) / 2;
            if (iArr[i6] < i3) {
                i4 = i6;
            } else {
                i5 = i6;
            }
        }
        if (i5 == i + i2) {
            return (i + i2) ^ (-1);
        }
        return iArr[i5] != i3 ? i5 ^ (-1) : i5;
    }

    /* JADX INFO: renamed from: c */
    private void m200c() {
        int i = this.f229e;
        int[] iArr = this.f227c;
        Object[] objArr = this.f228d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f225a) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                }
                i2++;
            }
        }
        this.f226b = false;
        this.f229e = i2;
    }

    /* JADX INFO: renamed from: f */
    static int m201f(int i) {
        for (int i2 = 4; i2 < 32; i2++) {
            if (i <= (1 << i2) - 12) {
                return (1 << i2) - 12;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: g */
    static int m202g(int i) {
        return m201f(i * 4) / 4;
    }

    /* JADX INFO: renamed from: a */
    public int m203a() {
        if (this.f226b) {
            m200c();
        }
        return this.f229e;
    }

    /* JADX INFO: renamed from: a */
    public Object m204a(int i) {
        return m205a(i, null);
    }

    /* JADX INFO: renamed from: a */
    public Object m205a(int i, Object obj) {
        int iM199a = m199a(this.f227c, 0, this.f229e, i);
        return (iM199a < 0 || this.f228d[iM199a] == f225a) ? obj : this.f228d[iM199a];
    }

    /* JADX INFO: renamed from: b */
    public void m206b() {
        int i = this.f229e;
        Object[] objArr = this.f228d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f229e = 0;
        this.f226b = false;
    }

    /* JADX INFO: renamed from: b */
    public void m207b(int i) {
        int iM199a = m199a(this.f227c, 0, this.f229e, i);
        if (iM199a < 0 || this.f228d[iM199a] == f225a) {
            return;
        }
        this.f228d[iM199a] = f225a;
        this.f226b = true;
    }

    /* JADX INFO: renamed from: b */
    public void m208b(int i, Object obj) {
        int iM199a = m199a(this.f227c, 0, this.f229e, i);
        if (iM199a >= 0) {
            this.f228d[iM199a] = obj;
            return;
        }
        int iM199a2 = iM199a ^ (-1);
        if (iM199a2 < this.f229e && this.f228d[iM199a2] == f225a) {
            this.f227c[iM199a2] = i;
            this.f228d[iM199a2] = obj;
            return;
        }
        if (this.f226b && this.f229e >= this.f227c.length) {
            m200c();
            iM199a2 = m199a(this.f227c, 0, this.f229e, i) ^ (-1);
        }
        if (this.f229e >= this.f227c.length) {
            int iM202g = m202g(this.f229e + 1);
            int[] iArr = new int[iM202g];
            Object[] objArr = new Object[iM202g];
            System.arraycopy(this.f227c, 0, iArr, 0, this.f227c.length);
            System.arraycopy(this.f228d, 0, objArr, 0, this.f228d.length);
            this.f227c = iArr;
            this.f228d = objArr;
        }
        if (this.f229e - iM199a2 != 0) {
            System.arraycopy(this.f227c, iM199a2, this.f227c, iM199a2 + 1, this.f229e - iM199a2);
            System.arraycopy(this.f228d, iM199a2, this.f228d, iM199a2 + 1, this.f229e - iM199a2);
        }
        this.f227c[iM199a2] = i;
        this.f228d[iM199a2] = obj;
        this.f229e++;
    }

    /* JADX INFO: renamed from: c */
    public void m209c(int i) {
        m207b(i);
    }

    /* JADX INFO: renamed from: d */
    public int m210d(int i) {
        if (this.f226b) {
            m200c();
        }
        return this.f227c[i];
    }

    /* JADX INFO: renamed from: e */
    public Object m211e(int i) {
        if (this.f226b) {
            m200c();
        }
        return this.f228d[i];
    }
}
