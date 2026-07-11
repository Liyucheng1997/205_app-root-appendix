package com.ghosun.dict.p023a;

import android.content.Context;
import android.database.Cursor;
import com.android.p015b.AbstractC0208a;
import com.ghosun.dict.p031f.C0558ao;

/* JADX INFO: renamed from: com.ghosun.dict.a.j */
/* JADX INFO: loaded from: classes.dex */
public class C0233j extends AbstractC0208a {
    public C0233j(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public C0558ao m823a(String str) {
        return (C0558ao) m697a("select * from note_user where word=?", new String[]{String.valueOf(str)}, 1);
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo694a(int i) {
        return new C0558ao();
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo696a(Object obj, Cursor cursor, int i) {
        C0558ao c0558ao = (C0558ao) obj;
        c0558ao.nb_id = cursor.getInt(cursor.getColumnIndex("nb_id"));
        c0558ao.nb_title = cursor.getString(cursor.getColumnIndex("nb_title"));
        c0558ao.word_id = cursor.getInt(cursor.getColumnIndex("word_id"));
        c0558ao.word = cursor.getString(cursor.getColumnIndex("word"));
        return c0558ao;
    }

    /* JADX INFO: renamed from: a */
    public void m824a(C0558ao c0558ao) {
        m699a("delete from note_user where word_id=?", new Object[]{Integer.valueOf(c0558ao.word_id)});
        m699a("insert into note_user(nb_id,nb_title,word_id,word) values(?,?,?,?);", new Object[]{Integer.valueOf(c0558ao.nb_id), c0558ao.nb_title, Integer.valueOf(c0558ao.word_id), c0558ao.word});
    }

    /* JADX INFO: renamed from: b */
    public void m825b(String str) {
        m699a("delete from note_user where word=?", new Object[]{str});
    }
}
