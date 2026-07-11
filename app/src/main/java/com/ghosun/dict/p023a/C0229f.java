package com.ghosun.dict.p023a;

import android.content.Context;
import android.database.Cursor;
import com.android.p015b.AbstractC0208a;
import com.ghosun.dict.p031f.C0581u;
import com.tencent.p037mm.sdk.platformtools.LocaleUtil;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.dict.a.f */
/* JADX INFO: loaded from: classes.dex */
public class C0229f extends AbstractC0208a {
    public C0229f(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public int m806a(C0581u c0581u) {
        c0581u.lineText = c0581u.lineText.replaceAll("'", "''");
        return m692a("insert into mark (bookId,readedchapter,readedpostion,lineText,markTime) values(?,?,?,?,?);", new Object[]{Integer.valueOf(c0581u.bookId), Integer.valueOf(c0581u.readedChapter), Integer.valueOf(c0581u.readedPosition), c0581u.lineText, c0581u.markTime}, "mark");
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo694a(int i) {
        return new C0581u();
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo696a(Object obj, Cursor cursor, int i) {
        C0581u c0581u = (C0581u) obj;
        c0581u.f0id = cursor.getInt(cursor.getColumnIndex(LocaleUtil.INDONESIAN));
        c0581u.bookId = cursor.getInt(cursor.getColumnIndex("bookId"));
        c0581u.readedChapter = cursor.getInt(cursor.getColumnIndex("readedchapter"));
        c0581u.readedPosition = cursor.getInt(cursor.getColumnIndex("readedpostion"));
        c0581u.lineText = cursor.getString(cursor.getColumnIndex("lineText"));
        c0581u.markTime = cursor.getString(cursor.getColumnIndex("markTime"));
        c0581u.lineText = c0581u.lineText.replaceAll("''", "'");
        return c0581u;
    }

    /* JADX INFO: renamed from: a */
    public List m807a() {
        return m698a("select * from mark", (String[]) null, 1);
    }

    /* JADX INFO: renamed from: a */
    public List m808a(int i, int i2) {
        return m698a("select * from mark where bookId = ? and readedchapter = ?", new String[]{String.valueOf(i), String.valueOf(i2)}, 1);
    }

    /* JADX INFO: renamed from: b */
    public void m809b(int i) {
        m699a("delete from mark where id=?", new Object[]{Integer.valueOf(i)});
    }
}
