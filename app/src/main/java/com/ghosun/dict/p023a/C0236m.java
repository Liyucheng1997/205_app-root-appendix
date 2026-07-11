package com.ghosun.dict.p023a;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.android.p015b.AbstractC0208a;
import com.ghosun.dict.p031f.C0559ap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.dict.a.m */
/* JADX INFO: loaded from: classes.dex */
public class C0236m extends AbstractC0208a {
    public C0236m(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public int m861a(C0559ap c0559ap) {
        return m692a("insert into word (group_id, word,meaning,indate,level ) values(?,?,?,?,1)", new Object[]{Integer.valueOf(c0559ap.group_id), c0559ap.word, c0559ap.meaning, c0559ap.inDate}, "word");
    }

    /* JADX INFO: renamed from: a */
    public int m862a(String str) {
        return m693a("select count(*) from word where word=?", new String[]{str});
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo694a(int i) {
        return new C0559ap();
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo696a(Object obj, Cursor cursor, int i) {
        C0559ap c0559ap = (C0559ap) obj;
        c0559ap.f0id = cursor.getInt(cursor.getColumnIndex("_id"));
        c0559ap.group_id = cursor.getInt(cursor.getColumnIndex("group_id"));
        c0559ap.word = cursor.getString(cursor.getColumnIndex("word"));
        c0559ap.meaning = cursor.getString(cursor.getColumnIndex("meaning"));
        c0559ap.inDate = cursor.getString(cursor.getColumnIndex("indate"));
        c0559ap.level = cursor.getInt(cursor.getColumnIndex("level"));
        c0559ap.remember_level = cursor.getInt(cursor.getColumnIndex("remember_level"));
        c0559ap.remember_date = cursor.getLong(cursor.getColumnIndex("remember_date"));
        return c0559ap;
    }

    /* JADX INFO: renamed from: a */
    public List m863a() {
        return m698a("select * from word order by _id desc", (String[]) null, 1);
    }

    /* JADX INFO: renamed from: a */
    public void m864a(List list) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C0559ap c0559ap = (C0559ap) it.next();
                writableDatabase.execSQL("insert into word (group_id, word,meaning,indate,level ) values(?,?,?,?,1)", new Object[]{Integer.valueOf(c0559ap.group_id), c0559ap.word, c0559ap.meaning, c0559ap.inDate});
            }
            writableDatabase.setTransactionSuccessful();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            writableDatabase.endTransaction();
            writableDatabase.close();
        }
    }

    /* JADX INFO: renamed from: b */
    public int m865b() {
        return m693a("select count(*) from word", new String[0]);
    }

    /* JADX INFO: renamed from: b */
    public int m866b(int i) {
        return m693a("select count(*) from word where group_id=?", new String[]{String.valueOf(i)});
    }

    /* JADX INFO: renamed from: b */
    public void m867b(C0559ap c0559ap) {
        m699a("update word set remember_level=?,remember_date=? where _id=?", new Object[]{Integer.valueOf(c0559ap.remember_level), Long.valueOf(c0559ap.remember_date), Integer.valueOf(c0559ap.f0id)});
    }

    /* JADX INFO: renamed from: b */
    public void m868b(String str) {
        m699a("delete from word where word=?", new Object[]{str});
    }

    /* JADX INFO: renamed from: c */
    public void m869c() {
        m699a("delete from word", (Object[]) null);
    }

    /* JADX INFO: renamed from: c */
    public void m870c(int i) {
        m699a("delete from word where _id=?", new Object[]{Integer.valueOf(i)});
    }

    /* JADX INFO: renamed from: d */
    public void m871d(int i) {
        m699a("delete from word where group_id=?", new Object[]{Integer.valueOf(i)});
    }
}
