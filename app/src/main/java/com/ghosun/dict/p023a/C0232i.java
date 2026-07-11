package com.ghosun.dict.p023a;

import android.content.Context;
import android.database.Cursor;
import com.android.p015b.AbstractC0208a;
import com.ghosun.dict.p031f.C0558ao;
import com.tencent.p037mm.sdk.platformtools.LocaleUtil;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.dict.a.i */
/* JADX INFO: loaded from: classes.dex */
public class C0232i extends AbstractC0208a {
    public C0232i(Context context) {
        super(context);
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
        c0558ao.f0id = cursor.getInt(cursor.getColumnIndex(LocaleUtil.INDONESIAN));
        c0558ao.nb_id = cursor.getInt(cursor.getColumnIndex("nb_id"));
        c0558ao.nb_title = cursor.getString(cursor.getColumnIndex("nb_title"));
        c0558ao.nb_url = cursor.getString(cursor.getColumnIndex("nb_url"));
        c0558ao.nb_type = cursor.getInt(cursor.getColumnIndex("nb_type"));
        c0558ao.user_id = cursor.getInt(cursor.getColumnIndex("user_id"));
        c0558ao.user_name = cursor.getString(cursor.getColumnIndex("user_name"));
        c0558ao.user_avatar = cursor.getString(cursor.getColumnIndex("user_avatar"));
        return c0558ao;
    }

    /* JADX INFO: renamed from: a */
    public void m820a(C0558ao c0558ao, int i) {
        m699a("insert into note(nb_id,nb_title,nb_url,nb_type,user_id,user_name,user_avatar,type) values(?,?,?,?,?,?,?,?);", new Object[]{Integer.valueOf(c0558ao.nb_id), c0558ao.nb_title, c0558ao.nb_url, Integer.valueOf(c0558ao.nb_type), Integer.valueOf(c0558ao.user_id), c0558ao.user_name, c0558ao.user_avatar, Integer.valueOf(i)});
    }

    /* JADX INFO: renamed from: b */
    public List m821b(int i) {
        return m698a("select * from note where type=?", new String[]{String.valueOf(i)}, 1);
    }

    /* JADX INFO: renamed from: c */
    public void m822c(int i) {
        m699a("delete from note where type=?", new Object[]{Integer.valueOf(i)});
    }
}
