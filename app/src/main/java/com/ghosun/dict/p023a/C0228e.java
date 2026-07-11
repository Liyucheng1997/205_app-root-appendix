package com.ghosun.dict.p023a;

import android.content.Context;
import android.database.Cursor;
import com.android.p015b.AbstractC0208a;
import com.ghosun.dict.p031f.C0580t;
import com.tencent.p037mm.sdk.platformtools.LocaleUtil;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.dict.a.e */
/* JADX INFO: loaded from: classes.dex */
public class C0228e extends AbstractC0208a {
    public C0228e(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public int m800a(String str) {
        return m693a("select count(*) from word where name=?", new String[]{str});
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo694a(int i) {
        return new C0580t();
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo696a(Object obj, Cursor cursor, int i) {
        C0580t c0580t = (C0580t) obj;
        c0580t.f2251id = cursor.getInt(cursor.getColumnIndex(LocaleUtil.INDONESIAN));
        c0580t.name = cursor.getString(cursor.getColumnIndex("name"));
        return c0580t;
    }

    /* JADX INFO: renamed from: a */
    public List m801a() {
        return m698a("select * from word_group", (String[]) null, 1);
    }

    /* JADX INFO: renamed from: b */
    public int m802b(String str) {
        return m692a("insert into word_group (name ) values(? )", new String[]{str}, "word_group");
    }

    /* JADX INFO: renamed from: b */
    public Object m803b(int i) {
        return m697a("select * from word_group where id =?", new String[]{String.valueOf(i)}, 1);
    }

    /* JADX INFO: renamed from: b */
    public void m804b() {
        m699a("delete from word_group", (Object[]) null);
    }

    /* JADX INFO: renamed from: c */
    public void m805c(int i) {
        m699a("delete from word_group where id=?", new Object[]{Integer.valueOf(i)});
    }
}
