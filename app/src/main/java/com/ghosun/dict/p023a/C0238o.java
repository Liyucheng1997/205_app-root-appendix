package com.ghosun.dict.p023a;

import android.content.Context;
import android.database.Cursor;
import com.android.p015b.AbstractC0208a;
import com.ghosun.dict.p031f.C0561ar;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.dict.a.o */
/* JADX INFO: loaded from: classes.dex */
public class C0238o extends AbstractC0208a {
    public C0238o(Context context) {
        super(context);
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo694a(int i) {
        switch (i) {
            case 1:
                return new C0561ar();
            case 2:
                return new Integer(0);
            default:
                return null;
        }
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo696a(Object obj, Cursor cursor, int i) {
        switch (i) {
            case 1:
                C0561ar c0561ar = (C0561ar) obj;
                c0561ar.a_id = cursor.getInt(cursor.getColumnIndex("a_id"));
                c0561ar.ac_id = cursor.getInt(cursor.getColumnIndex("ac_id"));
                c0561ar.a_url = cursor.getString(cursor.getColumnIndex("a_url"));
                c0561ar.a_title = cursor.getString(cursor.getColumnIndex("a_title"));
                c0561ar.a_jpg = cursor.getString(cursor.getColumnIndex("a_jpg"));
                c0561ar.a_desc = cursor.getString(cursor.getColumnIndex("a_desc"));
                c0561ar.a_words = cursor.getString(cursor.getColumnIndex("a_words"));
                c0561ar.a_date = cursor.getString(cursor.getColumnIndex("a_date"));
                c0561ar.read_type = cursor.getInt(cursor.getColumnIndex("read_type"));
                return c0561ar;
            case 2:
                return Integer.valueOf(cursor.getInt(cursor.getColumnIndex("a_id")));
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public List m876a() {
        return m698a("select a_id from wxarticle where read_type=1 order by a_id desc", (String[]) null, 2);
    }

    /* JADX INFO: renamed from: a */
    public void m877a(C0561ar c0561ar) {
        m699a("insert into wxarticle(a_id,ac_id,a_url,a_title,a_jpg,a_desc,a_words,a_date,read_type) values(?,?,?,?,?,?,?,?,?);", new Object[]{Integer.valueOf(c0561ar.a_id), Integer.valueOf(c0561ar.ac_id), c0561ar.a_url, c0561ar.a_title, c0561ar.a_jpg, c0561ar.a_desc, c0561ar.a_words, c0561ar.a_date, Integer.valueOf(c0561ar.read_type)});
    }

    /* JADX INFO: renamed from: b */
    public List m878b(int i) {
        return m698a("select * from wxarticle where ac_id=? or '0' = ? order by a_id desc", new String[]{String.valueOf(i), String.valueOf(i)}, 1);
    }

    /* JADX INFO: renamed from: b */
    public void m879b() {
        m699a("delete from wxarticle where a_id not in (select a_id from wxarticle order by a_id desc limit 0,120)", (Object[]) null);
    }

    /* JADX INFO: renamed from: b */
    public void m880b(C0561ar c0561ar) {
        m699a("update wxarticle set ac_id=?, a_url=?,a_title=?,a_jpg=?,a_desc=?,a_words=?,a_date=?,read_type=? where a_id=?", new Object[]{Integer.valueOf(c0561ar.ac_id), c0561ar.a_url, c0561ar.a_title, c0561ar.a_jpg, c0561ar.a_desc, c0561ar.a_words, c0561ar.a_date, Integer.valueOf(c0561ar.read_type), Integer.valueOf(c0561ar.a_id)});
    }

    /* JADX INFO: renamed from: c */
    public int m881c(int i) {
        return m693a("select count(*) from wxarticle where a_id=?", new String[]{String.valueOf(i)});
    }
}
