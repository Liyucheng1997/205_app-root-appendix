package com.ghosun.dict.p023a;

import android.content.Context;
import android.database.Cursor;
import com.android.p015b.AbstractC0208a;
import com.ghosun.dict.p031f.C0584x;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.dict.a.h */
/* JADX INFO: loaded from: classes.dex */
public class C0231h extends AbstractC0208a {
    public C0231h(Context context) {
        super(context);
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo694a(int i) {
        switch (i) {
            case 1:
                return new C0584x();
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
                C0584x c0584x = (C0584x) obj;
                c0584x.gn_id = cursor.getInt(cursor.getColumnIndex("gn_id"));
                c0584x.gn_title = cursor.getString(cursor.getColumnIndex("gn_title"));
                c0584x.gn_url = cursor.getString(cursor.getColumnIndex("gn_url"));
                c0584x.gnt_id = cursor.getInt(cursor.getColumnIndex("gnt_id"));
                c0584x.gn_update_time = cursor.getString(cursor.getColumnIndex("gn_update_time"));
                c0584x.read_type = cursor.getInt(cursor.getColumnIndex("read_type"));
                return c0584x;
            case 2:
                return Integer.valueOf(cursor.getInt(cursor.getColumnIndex("gn_id")));
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public List m814a() {
        return m698a("select * from news order by gn_id desc", (String[]) null, 1);
    }

    /* JADX INFO: renamed from: a */
    public void m815a(C0584x c0584x) {
        m699a("insert into news(gn_id,gn_title,gn_url,gnt_id,gn_update_time,read_type) values(?,?,?,?,?,?);", new Object[]{Integer.valueOf(c0584x.gn_id), c0584x.gn_title, c0584x.gn_url, Integer.valueOf(c0584x.gnt_id), c0584x.gn_update_time, Integer.valueOf(c0584x.read_type)});
    }

    /* JADX INFO: renamed from: b */
    public int m816b(int i) {
        return m693a("select count(*) from news where gn_id=?", new String[]{String.valueOf(i)});
    }

    /* JADX INFO: renamed from: b */
    public List m817b() {
        return m698a("select gn_id from news where read_type=1 order by gn_id desc", (String[]) null, 2);
    }

    /* JADX INFO: renamed from: b */
    public void m818b(C0584x c0584x) {
        m699a("update news set gn_title=?,gn_url=?,gnt_id=?,gn_update_time=? ,read_type=? where gn_id=?", new Object[]{c0584x.gn_title, c0584x.gn_url, Integer.valueOf(c0584x.gnt_id), c0584x.gn_update_time, Integer.valueOf(c0584x.read_type), Integer.valueOf(c0584x.gn_id)});
    }

    /* JADX INFO: renamed from: c */
    public void m819c() {
        m699a("delete from news where gn_id not in (select gn_id from news order by gn_id desc limit 0,60)", (Object[]) null);
    }
}
