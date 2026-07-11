package com.ghosun.dict.p023a;

import android.content.Context;
import android.database.Cursor;
import com.android.p015b.AbstractC0208a;
import com.ghosun.dict.p031f.C0557an;
import com.tencent.p037mm.sdk.platformtools.LocaleUtil;

/* JADX INFO: renamed from: com.ghosun.dict.a.n */
/* JADX INFO: loaded from: classes.dex */
public class C0237n extends AbstractC0208a {
    public C0237n(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public C0557an m872a(String str) {
        return (C0557an) m697a("select * from wordmean_count where word=?", new String[]{str}, 1);
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo694a(int i) {
        return new C0557an();
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo696a(Object obj, Cursor cursor, int i) {
        C0557an c0557an = (C0557an) obj;
        c0557an.f0id = cursor.getInt(cursor.getColumnIndex(LocaleUtil.INDONESIAN));
        c0557an.word_id = cursor.getInt(cursor.getColumnIndex("word_id"));
        c0557an.word = cursor.getString(cursor.getColumnIndex("word"));
        c0557an.note_count = cursor.getInt(cursor.getColumnIndex("note_count"));
        c0557an.book_count = cursor.getInt(cursor.getColumnIndex("book_count"));
        return c0557an;
    }

    /* JADX INFO: renamed from: a */
    public void m873a(C0557an c0557an) {
        m699a("delete from wordmean_count where word=?", new Object[]{c0557an.word});
        m699a("insert into wordmean_count(word_id,word,note_count,book_count) values(?,?,?,?);", new Object[]{Integer.valueOf(c0557an.word_id), c0557an.word, Integer.valueOf(c0557an.note_count), Integer.valueOf(c0557an.book_count)});
    }

    /* JADX INFO: renamed from: b */
    public void m874b(C0557an c0557an) {
        m699a("update wordmean_count set note_count=?  where word=?", new Object[]{Integer.valueOf(c0557an.note_count), c0557an.word});
    }

    /* JADX INFO: renamed from: c */
    public void m875c(C0557an c0557an) {
        m699a("update wordmean_count set book_count=?  where word=?", new Object[]{Integer.valueOf(c0557an.book_count), c0557an.word});
    }
}
