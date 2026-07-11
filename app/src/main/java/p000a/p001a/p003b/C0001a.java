package p000a.p001a.p003b;

import java.util.logging.Level;
import p000a.p001a.p004c.C0003a;

/* JADX INFO: renamed from: a.a.b.a */
/* JADX INFO: loaded from: classes.dex */
public class C0001a extends C0002b {

    /* JADX INFO: renamed from: a */
    C0003a f1a;

    public C0001a(String str, C0003a c0003a) {
        super(str);
        this.f1a = c0003a;
        if (c0003a != null) {
            c0003a.m0a(Level.WARNING, str);
        }
    }

    public C0001a(String str, Throwable th, C0003a c0003a) {
        super(str, th);
        this.f1a = c0003a;
        if (c0003a != null) {
            c0003a.m0a(Level.WARNING, str);
        }
        if (c0003a != null) {
            c0003a.m0a(Level.WARNING, th.getMessage());
        }
        th.printStackTrace();
    }
}
