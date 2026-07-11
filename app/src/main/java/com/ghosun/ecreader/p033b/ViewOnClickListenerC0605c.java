package com.ghosun.ecreader.p033b;

import android.view.View;
import android.widget.Toast;
import com.ghosun.dict.p023a.C0229f;
import com.ghosun.dict.p031f.C0581u;

/* JADX INFO: renamed from: com.ghosun.ecreader.b.c */
/* JADX INFO: loaded from: classes.dex */
class ViewOnClickListenerC0605c implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    int f2411a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C0604b f2412b;

    ViewOnClickListenerC0605c(C0604b c0604b) {
        this.f2412b = c0604b;
    }

    /* JADX INFO: renamed from: a */
    public void m1491a(int i) {
        this.f2411a = i;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C0581u c0581u = (C0581u) this.f2412b.f2410d.get(this.f2411a);
        C0229f c0229f = new C0229f(this.f2412b.f2409c);
        c0229f.m809b(c0581u.f0id);
        c0229f.close();
        this.f2412b.f2410d.remove(this.f2411a);
        if (this.f2412b.f2410d.size() <= 0) {
            Toast.makeText(this.f2412b.f2409c, "没有书签", 0).show();
            this.f2412b.f2408b.dismiss();
        }
        this.f2412b.notifyDataSetChanged();
    }
}
