package com.ghosun.dict.p027d;

import com.ghosun.dict.p031f.C0559ap;
import java.util.Comparator;

/* JADX INFO: renamed from: com.ghosun.dict.d.k */
/* JADX INFO: loaded from: classes.dex */
final class C0505k implements Comparator<Object> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C0503i f2069a;

    private C0505k(C0503i c0503i) {
        this.f2069a = c0503i;
    }

    /* synthetic */ C0505k(C0503i c0503i, C0505k c0505k) {
        this(c0503i);
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return ((C0559ap) obj).word.compareTo(((C0559ap) obj2).word);
    }
}
