package com.ghosun.dict.p023a;

import android.content.Context;
import android.database.Cursor;
import com.android.p015b.AbstractC0208a;
import com.ghosun.dict.p031f.C0559ap;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.dict.a.k */
/* JADX INFO: loaded from: classes.dex */
public class C0234k extends AbstractC0208a {
    public C0234k(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public int m826a(C0559ap c0559ap) {
        return m692a("insert into searchword (word,meaning,indate) values(?,?,?)", new String[]{c0559ap.word, c0559ap.meaning, c0559ap.inDate}, "searchword");
    }

    /* JADX INFO: renamed from: a */
    public int m827a(String str) {
        return m693a("select count(*) from searchword where word=?", new String[]{str});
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
        c0559ap.word = cursor.getString(cursor.getColumnIndex("word"));
        c0559ap.meaning = cursor.getString(cursor.getColumnIndex("meaning"));
        c0559ap.inDate = cursor.getString(cursor.getColumnIndex("indate"));
        return c0559ap;
    }

    /* JADX INFO: renamed from: a */
    public List m828a() {
        return m698a("select * from searchword order by _id desc", (String[]) null, 1);
    }

    /* JADX INFO: renamed from: b */
    public int m829b() {
        return m693a("select count(*) from searchword", (String[]) null);
    }

    /* JADX INFO: renamed from: b */
    public void m830b(int i) {
        m699a("delete from searchword where _id=?", new Object[]{Integer.valueOf(i)});
    }

    /* JADX INFO: renamed from: b */
    public void m831b(String str) {
        m699a("delete from searchword where word=?", new Object[]{str});
    }

    /* JADX INFO: renamed from: c */
    public void m832c() {
        m699a("delete from searchword where _id not in (select _id from searchword order by _id desc limit 0,500)", (Object[]) null);
    }

    /* JADX INFO: renamed from: d */
    public void m833d() {
        m699a("delete from searchword", (Object[]) null);
    }
}
