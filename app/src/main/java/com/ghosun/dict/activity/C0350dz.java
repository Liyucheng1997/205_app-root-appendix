package com.ghosun.dict.activity;

import android.content.Intent;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.ghosun.dict.p031f.C0575o;

/* JADX INFO: renamed from: com.ghosun.dict.activity.dz */
/* JADX INFO: loaded from: classes.dex */
class C0350dz extends ClickableSpan {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardRememberActivity f1748a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ C0575o f1749b;

    C0350dz(WordCardRememberActivity wordCardRememberActivity, C0575o c0575o) {
        this.f1748a = wordCardRememberActivity;
        this.f1749b = c0575o;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        if (this.f1749b.getEtymaId() > 10000) {
            Intent intent = new Intent(this.f1748a.f1297j, (Class<?>) DerivedListActivity.class);
            intent.putExtra("wordid", this.f1749b.getEtymaId() - 12589);
            this.f1748a.startActivity(intent);
        } else {
            Intent intent2 = new Intent(this.f1748a.f1297j, (Class<?>) EtymaWordsActivity.class);
            intent2.putExtra("etymaId", this.f1749b.getEtymaId() - 1);
            this.f1748a.startActivity(intent2);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setColor(-16776961);
        textPaint.setUnderlineText(true);
    }
}
