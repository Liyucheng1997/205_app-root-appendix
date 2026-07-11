package com.ghosun.dict.activity;

import android.content.Intent;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.Toast;

/* JADX INFO: renamed from: com.ghosun.dict.activity.ea */
/* JADX INFO: loaded from: classes.dex */
class C0352ea extends ClickableSpan {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardRememberActivity f1752a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ String f1753b;

    C0352ea(WordCardRememberActivity wordCardRememberActivity, String str) {
        this.f1752a = wordCardRememberActivity;
        this.f1753b = str;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        String[] strArrM1303a = this.f1752a.f1288a.m760d().m1303a(this.f1753b);
        if (strArrM1303a == null) {
            Toast.makeText(this.f1752a.f1297j, "抱歉，查不到该单词的翻译", 0).show();
            return;
        }
        int i = Integer.parseInt(strArrM1303a[2]);
        Intent intent = new Intent(this.f1752a.f1297j, (Class<?>) WordMeaning.class);
        intent.putExtra("wordId", i);
        intent.putExtra("insertIntoDao", false);
        intent.putExtra("meaningType", 5);
        this.f1752a.startActivity(intent);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setColor(-16776961);
        textPaint.setUnderlineText(true);
    }
}
