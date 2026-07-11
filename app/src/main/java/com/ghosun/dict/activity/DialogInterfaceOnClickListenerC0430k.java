package com.ghosun.dict.activity;

import android.content.DialogInterface;
import com.ghosun.dict.p031f.C0575o;

/* JADX INFO: renamed from: com.ghosun.dict.activity.k */
/* JADX INFO: loaded from: classes.dex */
class DialogInterfaceOnClickListenerC0430k implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ EtymonyTreeActivity f1849a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ int f1850b;

    /* JADX INFO: renamed from: c */
    private final /* synthetic */ int f1851c;

    DialogInterfaceOnClickListenerC0430k(EtymonyTreeActivity etymonyTreeActivity, int i, int i2) {
        this.f1849a = etymonyTreeActivity;
        this.f1850b = i;
        this.f1851c = i2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        for (int childCount = this.f1849a.f739i.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f1849a.f739i.removeViewAt(childCount);
        }
        this.f1849a.f742o.nextWords = null;
        this.f1849a.f742o.preWords = null;
        if (this.f1850b == 4) {
            this.f1849a.f742o.word = new String(this.f1849a.f731a.m760d().m1314e(this.f1851c));
            this.f1849a.f742o.f0id = this.f1851c;
            this.f1849a.f742o.typeId = 4;
        } else if (this.f1850b < 4) {
            System.out.println(String.valueOf(this.f1851c) + "+++++++++++++++++++");
            C0575o c0575oM1366e = this.f1849a.f731a.m761e().m1366e(this.f1851c - 1);
            this.f1849a.f742o.f0id = this.f1851c;
            this.f1849a.f742o.typeId = c0575oM1366e.getType();
            this.f1849a.f742o.word = new String(c0575oM1366e.getWord());
        }
        this.f1849a.f740m = 0;
        this.f1849a.f741n = 0;
        this.f1849a.m903b(this.f1849a.f742o);
        this.f1849a.m902a(this.f1849a.f742o);
        this.f1849a.m904c(this.f1849a.f742o);
        this.f1849a.m905d(this.f1849a.f742o);
        this.f1849a.m908g(this.f1849a.f742o);
        this.f1849a.m909h(this.f1849a.f742o);
        this.f1849a.m906e(this.f1849a.f742o);
        this.f1849a.m907f(this.f1849a.f742o);
        this.f1849a.m910i(this.f1849a.f742o);
        this.f1849a.m911j(this.f1849a.f742o);
        this.f1849a.m912k(this.f1849a.f742o);
    }
}
