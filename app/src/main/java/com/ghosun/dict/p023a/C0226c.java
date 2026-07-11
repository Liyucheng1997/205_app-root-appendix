package com.ghosun.dict.p023a;

import android.content.Context;
import android.database.Cursor;
import com.android.p015b.AbstractC0208a;
import com.ghosun.dict.p031f.C0565e;
import com.tencent.p037mm.sdk.platformtools.LocaleUtil;
import java.util.Date;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.dict.a.c */
/* JADX INFO: loaded from: classes.dex */
public class C0226c extends AbstractC0208a {
    public C0226c(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public int m791a(String str) {
        return m693a("select count(*) from book_word where word=?", new String[]{str});
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo694a(int i) {
        return new C0565e();
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo696a(Object obj, Cursor cursor, int i) {
        C0565e c0565e = (C0565e) obj;
        c0565e.f0id = cursor.getInt(cursor.getColumnIndex(LocaleUtil.INDONESIAN));
        c0565e.dict_pos = cursor.getInt(cursor.getColumnIndex("dict_pos"));
        c0565e.bookId = cursor.getInt(cursor.getColumnIndex("bookId"));
        c0565e.readedChapter = cursor.getInt(cursor.getColumnIndex("readedchapter"));
        c0565e.readedPosition = cursor.getInt(cursor.getColumnIndex("readedpostion"));
        c0565e.word = cursor.getString(cursor.getColumnIndex("word"));
        c0565e.start = cursor.getInt(cursor.getColumnIndex("start"));
        c0565e.end = cursor.getInt(cursor.getColumnIndex("end"));
        c0565e.createdate = cursor.getLong(cursor.getColumnIndex("createdate"));
        return c0565e;
    }

    /* JADX INFO: renamed from: a */
    public List m792a(int i, int i2) {
        return m698a("select * from book_word where bookId=? and readedchapter=? order by start", new String[]{String.valueOf(i), String.valueOf(i2)}, 1);
    }

    /* JADX INFO: renamed from: a */
    public void m793a(C0565e c0565e) {
        m699a("insert into book_word (bookId,readedchapter,readedpostion,word,start,end,createdate,dict_pos) values(?,?,?,?,?,?,?,?)", new Object[]{Integer.valueOf(c0565e.bookId), Integer.valueOf(c0565e.readedChapter), Integer.valueOf(c0565e.readedPosition), c0565e.word, Integer.valueOf(c0565e.start), Integer.valueOf(c0565e.end), Long.valueOf(new Date().getTime()), Integer.valueOf(c0565e.dict_pos)});
    }

    /* JADX INFO: renamed from: b */
    public void m794b(int i) {
        m699a("delete from book_word where id=?", new Object[]{Integer.valueOf(i)});
    }

    /* JADX INFO: renamed from: c */
    public List m795c(int i) {
        return m698a("select * from book_word where bookId=? order by start", new String[]{String.valueOf(i)}, 1);
    }
}
