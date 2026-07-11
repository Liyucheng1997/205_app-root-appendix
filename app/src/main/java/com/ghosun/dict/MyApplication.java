package com.ghosun.dict;

import com.android.application.RootApplication;
import com.ghosun.dict.p027d.C0476a;
import com.ghosun.dict.p027d.C0495b;
import com.ghosun.dict.p027d.C0499e;
import com.ghosun.dict.p027d.C0503i;
import com.ghosun.dict.p027d.p028a.C0477a;
import com.ghosun.dict.p027d.p028a.C0478b;
import com.ghosun.dict.p027d.p028a.C0479c;
import com.ghosun.dict.p027d.p028a.C0480d;
import com.ghosun.dict.p027d.p028a.C0481e;
import com.ghosun.dict.p027d.p028a.C0482f;
import com.ghosun.dict.p027d.p028a.C0483g;
import com.ghosun.dict.p027d.p028a.C0484h;
import com.ghosun.dict.p027d.p028a.C0487k;
import com.ghosun.dict.p027d.p028a.C0488l;
import com.ghosun.dict.p027d.p028a.C0489m;
import com.ghosun.dict.p027d.p028a.C0490n;
import com.ghosun.dict.p027d.p028a.C0491o;
import com.ghosun.dict.p027d.p028a.C0492p;
import com.ghosun.dict.p027d.p028a.C0493q;
import com.ghosun.dict.p027d.p028a.C0494r;
import com.ghosun.dict.p031f.C0552ai;
import com.ghosun.dict.p031f.C0564d;
import com.ghosun.ecreader.p035d.C0616d;
import com.p013a.C0204e;
import com.p021b.p022a.C0222a;
import p000a.p001a.p002a.C0000a;
import p000a.p001a.p008e.p009a.C0007a;

/* JADX INFO: loaded from: classes.dex */
public class MyApplication extends RootApplication {

    /* JADX INFO: renamed from: n */
    public static C0007a f617n = new C0007a();

    /* JADX INFO: renamed from: A */
    private C0494r f618A;

    /* JADX INFO: renamed from: B */
    private C0488l f619B;

    /* JADX INFO: renamed from: C */
    private C0482f f620C;

    /* JADX INFO: renamed from: D */
    private C0481e f621D;

    /* JADX INFO: renamed from: E */
    private C0479c f622E;

    /* JADX INFO: renamed from: F */
    private C0490n f623F;

    /* JADX INFO: renamed from: G */
    private C0489m f624G;

    /* JADX INFO: renamed from: H */
    private C0480d f625H;

    /* JADX INFO: renamed from: I */
    private C0491o f626I;

    /* JADX INFO: renamed from: J */
    private C0483g f627J;

    /* JADX INFO: renamed from: l */
    public C0616d f628l;

    /* JADX INFO: renamed from: m */
    public C0564d f629m;

    /* JADX INFO: renamed from: o */
    private C0552ai f630o;

    /* JADX INFO: renamed from: p */
    private String f631p;

    /* JADX INFO: renamed from: q */
    private C0487k f632q;

    /* JADX INFO: renamed from: r */
    private C0477a f633r;

    /* JADX INFO: renamed from: s */
    private C0478b f634s;

    /* JADX INFO: renamed from: t */
    private C0503i f635t;

    /* JADX INFO: renamed from: u */
    private C0499e f636u;

    /* JADX INFO: renamed from: v */
    private C0476a f637v;

    /* JADX INFO: renamed from: w */
    private C0495b f638w;

    /* JADX INFO: renamed from: x */
    private C0484h f639x;

    /* JADX INFO: renamed from: y */
    private C0492p f640y;

    /* JADX INFO: renamed from: z */
    private C0493q f641z;

    /* JADX INFO: renamed from: a */
    public C0552ai m756a(String str) {
        if (!C0204e.m665a(str, this.f631p)) {
            this.f631p = str;
            this.f630o = new C0552ai();
        }
        if (this.f630o == null) {
            this.f631p = str;
            this.f630o = new C0552ai();
        }
        return this.f630o;
    }

    /* JADX INFO: renamed from: a */
    public void m757a() {
        this.f635t = null;
    }

    /* JADX INFO: renamed from: b */
    public C0503i m758b() {
        if (this.f635t == null) {
            this.f635t = new C0503i();
            this.f635t.m1412a(this);
            this.f635t.m1410a();
        }
        return this.f635t;
    }

    /* JADX INFO: renamed from: c */
    public C0499e m759c() {
        if (this.f636u == null) {
            this.f636u = new C0499e();
            this.f636u.m1382a(f546b);
            this.f636u.m1381a(this.f636u.f2038a, f546b);
        }
        return this.f636u;
    }

    /* JADX INFO: renamed from: d */
    public C0476a m760d() {
        if (this.f637v == null) {
            this.f637v = new C0476a();
            this.f637v.m1299a(f546b);
            this.f637v.m1306b();
        }
        return this.f637v;
    }

    /* JADX INFO: renamed from: e */
    public C0495b m761e() {
        if (this.f638w == null) {
            this.f638w = new C0495b();
            this.f638w.m1358a(f546b);
            this.f638w.m1356a();
        }
        return this.f638w;
    }

    /* JADX INFO: renamed from: f */
    public C0477a m762f() {
        if (f546b.getBoolean("7AD8677D-4631-FCA3-35F1-84DCFFA1C504", false)) {
            if (this.f633r == null || !this.f633r.f1982i) {
                this.f633r = new C0477a();
                if (!this.f633r.m1343b()) {
                    f546b.edit().putBoolean("7AD8677D-4631-FCA3-35F1-84DCFFA1C504", false).commit();
                    this.f633r.m1345c();
                    this.f633r = null;
                }
            }
        } else if (this.f633r != null) {
            this.f633r.m1345c();
            this.f633r = null;
        }
        return this.f633r;
    }

    /* JADX INFO: renamed from: g */
    public C0478b m763g() {
        if (f546b.getBoolean("BBFB1744-4A9D-8705-A3A0-0F1C95076588", false)) {
            if (this.f634s == null || !this.f634s.f1982i) {
                this.f634s = new C0478b();
                if (!this.f634s.m1343b()) {
                    f546b.edit().putBoolean("BBFB1744-4A9D-8705-A3A0-0F1C95076588", false).commit();
                    this.f634s.m1345c();
                    this.f634s = null;
                }
            }
        } else if (this.f634s != null) {
            this.f634s.m1345c();
            this.f634s = null;
        }
        return this.f634s;
    }

    /* JADX INFO: renamed from: h */
    public C0487k m764h() {
        if (f546b.getBoolean("A5B05C61-AF23-A263-B0C1-79B0A1D4B4D8", false)) {
            if (this.f632q == null || !this.f632q.f1982i) {
                this.f632q = new C0487k();
                if (!this.f632q.m1343b()) {
                    f546b.edit().putBoolean("A5B05C61-AF23-A263-B0C1-79B0A1D4B4D8", false).commit();
                    this.f632q.m1345c();
                    this.f632q = null;
                }
            }
        } else if (this.f632q != null) {
            this.f632q.m1345c();
            this.f632q = null;
        }
        return this.f632q;
    }

    /* JADX INFO: renamed from: i */
    public C0494r m765i() {
        if (f546b.getBoolean("8EAAA88D-96E6-E0B2-78ED-FEC134270C42", false)) {
            if (this.f618A == null || !this.f618A.f1982i) {
                this.f618A = new C0494r();
                if (!this.f618A.m1343b()) {
                    f546b.edit().putBoolean("8EAAA88D-96E6-E0B2-78ED-FEC134270C42", false).commit();
                    this.f618A.m1345c();
                    this.f618A = null;
                }
            }
        } else if (this.f618A != null) {
            this.f618A.m1345c();
            this.f618A = null;
        }
        return this.f618A;
    }

    /* JADX INFO: renamed from: j */
    public C0479c m766j() {
        if (this.f622E == null || !this.f622E.f1982i) {
            this.f622E = new C0479c();
            if (!this.f622E.m1343b()) {
                f546b.edit().putBoolean("3CC2C276-9346-CDBB-8387-AA355D7B1B3A", false).commit();
                this.f622E.m1345c();
                this.f622E = null;
            }
        }
        return this.f622E;
    }

    /* JADX INFO: renamed from: k */
    public C0489m m767k() {
        if (this.f624G == null || !this.f624G.f1982i) {
            this.f624G = new C0489m();
            if (!this.f624G.m1343b()) {
                f546b.edit().putBoolean("7650CEC5-3175-0BD0-24F1-00EDD24FA7B6", false).commit();
                this.f624G.m1345c();
                this.f624G = null;
            }
        }
        return this.f624G;
    }

    /* JADX INFO: renamed from: l */
    public C0490n m768l() {
        if (this.f623F == null || !this.f623F.f1982i) {
            this.f623F = new C0490n();
            if (!this.f623F.m1343b()) {
                f546b.edit().putBoolean("7650CEC5-3175-0BD0-24F1-00EDD24FA7B6", false).commit();
                this.f623F.m1345c();
                this.f623F = null;
            }
        }
        return this.f623F;
    }

    /* JADX INFO: renamed from: m */
    public C0480d m769m() {
        f546b.getBoolean("056454D3-1F43-518A-402E-CBCCBE9701B8", false);
        if (this.f625H == null || !this.f625H.f1982i) {
            this.f625H = new C0480d();
            if (!this.f625H.m1343b()) {
                f546b.edit().putBoolean("056454D3-1F43-518A-402E-CBCCBE9701B8", false).commit();
                this.f625H.m1345c();
                this.f625H = null;
            }
        }
        return this.f625H;
    }

    /* JADX INFO: renamed from: n */
    public C0483g m770n() {
        f546b.getBoolean("8F5C2078-E3A7-C47B-4C01-A425C8AD336D", false);
        if (this.f627J == null || !this.f627J.f1982i) {
            this.f627J = new C0483g();
            if (!this.f627J.m1343b()) {
                f546b.edit().putBoolean("8F5C2078-E3A7-C47B-4C01-A425C8AD336D", false).commit();
                this.f627J.m1345c();
                this.f627J = null;
            }
        }
        return this.f627J;
    }

    /* JADX INFO: renamed from: o */
    public C0491o m771o() {
        f546b.getBoolean("BF9817EC-94A1-FA78-F9F3-EBF7892E95D1", false);
        if (this.f626I == null || !this.f626I.f1982i) {
            this.f626I = new C0491o();
            if (!this.f626I.m1343b()) {
                f546b.edit().putBoolean("BF9817EC-94A1-FA78-F9F3-EBF7892E95D1", false).commit();
                this.f626I.m1345c();
                this.f626I = null;
            }
        }
        return this.f626I;
    }

    @Override // com.android.application.RootApplication, android.app.Application
    public void onCreate() {
        super.onCreate();
        C0222a.m753a("gu_id,gu_type,gu_avatar,gu_login_name,gu_password,gu_real_name,gu_bcode,gu_mobile,gu_gender", (C0000a) f617n);
        this.f628l = new C0616d();
    }

    /* JADX INFO: renamed from: p */
    public C0484h m772p() {
        if (f546b.getBoolean("D8822D57-9E34-B9E4-C35B-85D05284D810", false)) {
            if (this.f639x == null || !this.f639x.f1982i) {
                this.f639x = new C0484h();
                if (!this.f639x.m1343b()) {
                    f546b.edit().putBoolean("D8822D57-9E34-B9E4-C35B-85D05284D810", false).commit();
                    this.f639x.m1345c();
                    this.f639x = null;
                }
            }
        } else if (this.f639x != null) {
            this.f639x.m1345c();
            this.f639x = null;
        }
        return this.f639x;
    }

    /* JADX INFO: renamed from: q */
    public C0492p m773q() {
        if (f546b.getBoolean("7C6A0641-8142-9626-B820-0C2A0CF0670E", false)) {
            if (this.f640y == null || !this.f640y.f1982i) {
                this.f640y = new C0492p();
                if (!this.f640y.m1343b()) {
                    f546b.edit().putBoolean("7C6A0641-8142-9626-B820-0C2A0CF0670E", false).commit();
                    this.f640y.m1345c();
                    this.f640y = null;
                }
            }
        } else if (this.f640y != null) {
            this.f640y.m1345c();
            this.f640y = null;
        }
        return this.f640y;
    }

    /* JADX INFO: renamed from: r */
    public C0493q m774r() {
        if (this.f641z == null || !this.f641z.f1982i) {
            this.f641z = new C0493q();
            if (!Boolean.valueOf(this.f641z.m1343b()).booleanValue()) {
                this.f641z.m1345c();
                this.f641z = null;
            }
        }
        return this.f641z;
    }

    /* JADX INFO: renamed from: s */
    public C0481e m775s() {
        if (f546b.getBoolean("9796F9A3-364A-5EAF-41C3-39AB686E1342", false)) {
            if (this.f621D == null || !this.f621D.f1982i) {
                this.f621D = new C0481e();
                if (!this.f621D.m1343b()) {
                    f546b.edit().putBoolean("9796F9A3-364A-5EAF-41C3-39AB686E1342", false).commit();
                    this.f621D.m1345c();
                    this.f621D = null;
                }
            }
        } else if (this.f621D != null) {
            this.f621D.m1345c();
            this.f621D = null;
        }
        return this.f621D;
    }

    /* JADX INFO: renamed from: t */
    public C0482f m776t() {
        if (this.f620C == null || !this.f620C.f1982i) {
            this.f620C = new C0482f();
            if (!this.f620C.m1343b()) {
                f546b.edit().putBoolean("3A5B2D17-E39A-20AC-E0A5-7DADA2575244", false).commit();
                this.f620C.m1345c();
                this.f620C = null;
            }
        }
        return this.f620C;
    }

    /* JADX INFO: renamed from: u */
    public C0488l m777u() {
        if (this.f619B == null) {
            this.f619B = new C0488l();
            this.f619B.m1343b();
        }
        return this.f619B;
    }
}
