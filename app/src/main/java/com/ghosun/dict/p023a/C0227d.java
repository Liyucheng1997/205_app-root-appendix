package com.ghosun.dict.p023a;

import android.content.Context;
import android.database.Cursor;
import com.android.p015b.AbstractC0208a;
import com.ghosun.dict.p031f.C0570j;
import java.util.Date;

/* JADX INFO: renamed from: com.ghosun.dict.a.d */
/* JADX INFO: loaded from: classes.dex */
public class C0227d extends AbstractC0208a {
    public C0227d(Context context) {
        super(context);
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo694a(int i) {
        return new C0570j();
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo696a(Object obj, Cursor cursor, int i) {
        C0570j c0570j = (C0570j) obj;
        c0570j.character_id = cursor.getInt(cursor.getColumnIndex("character_id"));
        c0570j.character_name = cursor.getString(cursor.getColumnIndex("character_name"));
        c0570j.character_chname = cursor.getString(cursor.getColumnIndex("character_chname"));
        c0570j.character_meaning = cursor.getString(cursor.getColumnIndex("character_meaning"));
        c0570j.book_id = cursor.getInt(cursor.getColumnIndex("book_id"));
        c0570j.updatedate = cursor.getLong(cursor.getColumnIndex("updatedate"));
        return c0570j;
    }

    /* JADX INFO: renamed from: a */
    public void m796a(C0570j c0570j) {
        m699a("insert into character (character_id,character_name,character_chname,character_meaning ,book_id,updatedate  ) values(?,?,?,?,?,? )", new Object[]{Integer.valueOf(c0570j.character_id), c0570j.character_name, c0570j.character_chname, c0570j.character_meaning, Integer.valueOf(c0570j.book_id), Long.valueOf(new Date().getTime())});
    }

    /* JADX INFO: renamed from: b */
    public C0570j m797b(int i) {
        return (C0570j) m697a("select * from character where character_id=?", new String[]{String.valueOf(i)}, 1);
    }

    /* JADX INFO: renamed from: b */
    public void m798b(C0570j c0570j) {
        m699a("update character set character_name=?,character_chname=? ,character_meaning=?,book_id=?,updatedate=? where character_id=?", new Object[]{c0570j.character_name, c0570j.character_chname, c0570j.character_meaning, Integer.valueOf(c0570j.book_id), Long.valueOf(new Date().getTime()), Integer.valueOf(c0570j.character_id)});
    }

    /* JADX INFO: renamed from: c */
    public int m799c(int i) {
        return m693a("select count(*) from character where character_id=?", new String[]{String.valueOf(i)});
    }
}
