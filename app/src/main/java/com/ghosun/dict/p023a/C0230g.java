package com.ghosun.dict.p023a;

import android.content.Context;
import android.database.Cursor;
import com.android.p015b.AbstractC0208a;
import com.ghosun.dict.p031f.C0583w;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.dict.a.g */
/* JADX INFO: loaded from: classes.dex */
public class C0230g extends AbstractC0208a {
    public C0230g(Context context) {
        super(context);
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo694a(int i) {
        return new C0583w();
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo696a(Object obj, Cursor cursor, int i) {
        C0583w c0583w = (C0583w) obj;
        c0583w.nd_id = cursor.getInt(cursor.getColumnIndex("nd_id"));
        c0583w.nd_type = cursor.getInt(cursor.getColumnIndex("nd_type"));
        c0583w.nd_size = cursor.getInt(cursor.getColumnIndex("nd_size"));
        c0583w.nd_name = cursor.getString(cursor.getColumnIndex("nd_name"));
        c0583w.nd_code = cursor.getString(cursor.getColumnIndex("nd_code"));
        c0583w.nd_addr = cursor.getString(cursor.getColumnIndex("nd_addr"));
        c0583w.nd_version = cursor.getString(cursor.getColumnIndex("nd_version"));
        c0583w.update_time = cursor.getString(cursor.getColumnIndex("update_time"));
        c0583w.state = cursor.getInt(cursor.getColumnIndex("state"));
        return c0583w;
    }

    /* JADX INFO: renamed from: a */
    public List m810a() {
        return m698a("select * from net_dict_down", new String[0], 1);
    }

    /* JADX INFO: renamed from: a */
    public void m811a(int i, int i2) {
        m699a("update net_dict_down set state=? where nd_id=?", new Object[]{Integer.valueOf(i2), Integer.valueOf(i)});
    }

    /* JADX INFO: renamed from: a */
    public void m812a(C0583w c0583w) {
        m699a("insert into net_dict_down(nd_id,nd_type,nd_size,nd_name,nd_code,nd_addr,nd_version,update_time,state ) values(?,?,?,?,?,?,?,?,?);", new Object[]{Integer.valueOf(c0583w.nd_id), Integer.valueOf(c0583w.nd_type), Integer.valueOf(c0583w.nd_size), c0583w.nd_name, c0583w.nd_code, c0583w.nd_addr, c0583w.nd_version, c0583w.update_time, Integer.valueOf(c0583w.state)});
    }

    /* JADX INFO: renamed from: b */
    public void m813b(int i) {
        m699a("delete from net_dict_down where nd_id=?", new Object[]{Integer.valueOf(i)});
    }
}
