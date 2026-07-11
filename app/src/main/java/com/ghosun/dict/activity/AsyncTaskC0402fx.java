package com.ghosun.dict.activity;

import android.content.Context;
import com.android.p016c.AbstractAsyncTaskC0210a;
import com.ghosun.dict.p023a.C0233j;
import com.ghosun.dict.p023a.C0237n;
import com.ghosun.dict.p025b.C0453g;
import com.ghosun.dict.p031f.C0557an;
import com.ghosun.dict.p031f.C0558ao;
import com.tencent.p037mm.sdk.ConstantsUI;

/* JADX INFO: renamed from: com.ghosun.dict.activity.fx */
/* JADX INFO: loaded from: classes.dex */
class AsyncTaskC0402fx extends AbstractAsyncTaskC0210a {

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordMeaning f1816m;

    /* JADX INFO: renamed from: n */
    private final /* synthetic */ C0237n f1817n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncTaskC0402fx(WordMeaning wordMeaning, Context context, boolean z, C0237n c0237n) {
        super(context, z);
        this.f1816m = wordMeaning;
        this.f1817n = c0237n;
    }

    @Override // com.android.p016c.AbstractAsyncTaskC0210a
    /* JADX INFO: renamed from: b */
    public void mo713b(Integer num) {
        C0453g c0453g = new C0453g();
        c0453g.m1a((String) this.f568l);
        if (c0453g.f2d != 1) {
            return;
        }
        C0557an c0557an = new C0557an();
        c0557an.word = this.f1816m.f1458B;
        c0557an.word_id = this.f1816m.f1457A;
        c0557an.book_count = c0453g.f1888a;
        c0557an.note_count = c0453g.f1889b;
        this.f1817n.m873a(c0557an);
        this.f1816m.f1480p.setText("(");
        this.f1816m.f1480p.append(String.valueOf(c0557an.note_count));
        this.f1816m.f1480p.append(")");
        this.f1816m.f1481q.setText("(");
        this.f1816m.f1481q.append(String.valueOf(c0557an.book_count));
        this.f1816m.f1481q.append(")");
        if (c0453g.f1890c == null) {
            C0233j c0233j = new C0233j(this.f1816m.f1472h);
            C0558ao c0558ao = new C0558ao();
            c0558ao.word_id = this.f1816m.f1457A;
            c0558ao.word = this.f1816m.f1458B;
            c0558ao.nb_id = -1;
            c0558ao.nb_title = ConstantsUI.PREF_FILE_PATH;
            c0233j.m824a(c0558ao);
            return;
        }
        this.f1816m.f1479o.loadUrl("javascript:setNote('" + c0453g.f1890c.nb_title + "')");
        C0233j c0233j2 = new C0233j(this.f1816m.f1472h);
        C0558ao c0558ao2 = new C0558ao();
        c0558ao2.word_id = this.f1816m.f1457A;
        c0558ao2.word = this.f1816m.f1458B;
        c0558ao2.nb_id = c0453g.f1890c.nb_id;
        c0558ao2.nb_title = c0453g.f1890c.nb_title;
        c0233j2.m824a(c0558ao2);
    }
}
