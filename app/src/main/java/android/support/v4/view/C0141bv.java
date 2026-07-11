package android.support.v4.view;

import android.view.View;
import java.util.Comparator;

/* JADX INFO: renamed from: android.support.v4.view.bv */
/* JADX INFO: loaded from: classes.dex */
class C0141bv implements Comparator<View> {
    C0141bv() {
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(View view, View view2) {
        C0133bn c0133bn = (C0133bn) view.getLayoutParams();
        C0133bn c0133bn2 = (C0133bn) view2.getLayoutParams();
        if (c0133bn.f396a != c0133bn2.f396a) {
            return c0133bn.f396a ? 1 : -1;
        }
        return c0133bn.f400e - c0133bn2.f400e;
    }
}
