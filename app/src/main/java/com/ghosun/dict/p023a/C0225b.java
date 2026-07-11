package com.ghosun.dict.p023a;

import android.content.Context;
import android.database.Cursor;
import com.android.p015b.AbstractC0208a;
import com.ghosun.dict.p031f.C0562b;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.dict.a.b */
/* JADX INFO: loaded from: classes.dex */
public class C0225b extends AbstractC0208a {
    public C0225b(Context context) {
        super(context);
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo694a(int i) {
        return new C0562b();
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo696a(Object obj, Cursor cursor, int i) {
        C0562b c0562b = (C0562b) obj;
        c0562b.wwb_id = cursor.getInt(cursor.getColumnIndex("wwb_id"));
        c0562b.wwb_name = cursor.getString(cursor.getColumnIndex("wwb_name"));
        c0562b.wwb_total = cursor.getInt(cursor.getColumnIndex("wwb_total"));
        c0562b.now_lesson = cursor.getInt(cursor.getColumnIndex("now_lesson"));
        return c0562b;
    }

    /* JADX INFO: renamed from: a */
    public List m788a() {
        return m698a("select * from wordcard_booklesson", new String[0], 1);
    }

    /* JADX INFO: renamed from: a */
    public void m789a(C0562b c0562b) {
        m699a("insert into wordcard_booklesson( wwb_id,wwb_name,wwb_total,now_lesson) values( ?,?,?,?);", new Object[]{Integer.valueOf(c0562b.wwb_id), c0562b.wwb_name, Integer.valueOf(c0562b.wwb_total), Integer.valueOf(c0562b.now_lesson)});
    }

    /* JADX INFO: renamed from: b */
    public void m790b(C0562b c0562b) {
        m699a("delete from wordcard_booklesson where wwb_id=? and now_lesson=?", new Object[]{Integer.valueOf(c0562b.wwb_id), Integer.valueOf(c0562b.now_lesson)});
    }
}
