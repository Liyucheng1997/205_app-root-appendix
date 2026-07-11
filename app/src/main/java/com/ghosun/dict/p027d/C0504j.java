package com.ghosun.dict.p027d;

import com.ghosun.dict.p031f.C0559ap;
import java.util.Comparator;

/* JADX INFO: renamed from: com.ghosun.dict.d.j */
/* JADX INFO: loaded from: classes.dex */
final class C0504j implements Comparator<Object> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C0503i f2068a;

    private C0504j(C0503i c0503i) {
        this.f2068a = c0503i;
    }

    /* synthetic */ C0504j(C0503i c0503i, C0504j c0504j) {
        this(c0503i);
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        C0559ap c0559ap = (C0559ap) obj;
        C0559ap c0559ap2 = (C0559ap) obj2;
        if (c0559ap.f0id > c0559ap2.f0id) {
            return -1;
        }
        return c0559ap.f0id < c0559ap2.f0id ? 1 : 0;
    }
}
