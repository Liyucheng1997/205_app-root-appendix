package com.ghosun.dict.activity;

import android.content.Context;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p025b.C0468v;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ep */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0367ep extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordInBookSectionActivity f1773m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0367ep(WordInBookSectionActivity wordInBookSectionActivity, Context context, boolean z) {
        super(context, z);
        this.f1773m = wordInBookSectionActivity;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        int iIntValue = Integer.valueOf(this.f563g).intValue();
        this.f1773m.f1454j.f1775b.put(Integer.valueOf(iIntValue), 2);
        this.f1773m.f1454j.notifyDataSetChanged();
        C0468v c0468v = new C0468v();
        c0468v.m1a((String) this.f568l);
        if (c0468v.f2d == 1 && c0468v.f1907a != null && c0468v.f1907a.size() > 0) {
            List arrayList = (List) this.f1773m.f1454j.f1777d.get(Integer.valueOf(iIntValue));
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f1773m.f1454j.f1777d.put(Integer.valueOf(iIntValue), arrayList);
            }
            arrayList.addAll(c0468v.f1907a);
            this.f1773m.f1454j.notifyDataSetChanged();
        }
    }
}
