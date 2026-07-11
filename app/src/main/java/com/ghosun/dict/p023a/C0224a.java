package com.ghosun.dict.p023a;

import android.content.Context;
import android.database.Cursor;
import com.android.p015b.AbstractC0208a;
import com.ghosun.dict.p031f.C0564d;
import com.tencent.p037mm.sdk.platformtools.LocaleUtil;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.dict.a.a */
/* JADX INFO: loaded from: classes.dex */
public class C0224a extends AbstractC0208a {
    public C0224a(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public C0564d m781a(String str) {
        return (C0564d) m697a("select * from book_new where netid=?", new String[]{str}, 1);
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo694a(int i) {
        return new C0564d();
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo696a(Object obj, Cursor cursor, int i) {
        C0564d c0564d = (C0564d) obj;
        c0564d.setId(cursor.getInt(cursor.getColumnIndex(LocaleUtil.INDONESIAN)));
        c0564d.netBookId = cursor.getString(cursor.getColumnIndex("netid"));
        c0564d.word_count = cursor.getInt(cursor.getColumnIndex("word_count"));
        c0564d.name = cursor.getString(cursor.getColumnIndex("name"));
        c0564d.author = cursor.getString(cursor.getColumnIndex("author"));
        c0564d.setPath(cursor.getString(cursor.getColumnIndex("path")));
        c0564d.imgPath = cursor.getString(cursor.getColumnIndex("pic"));
        c0564d.readedChapter = cursor.getInt(cursor.getColumnIndex("readedchapter"));
        c0564d.readedPosition = cursor.getInt(cursor.getColumnIndex("readedpostion"));
        c0564d.isTranslate = cursor.getInt(cursor.getColumnIndex("isTranslate"));
        c0564d.version = cursor.getInt(cursor.getColumnIndex("version"));
        c0564d.readtime = cursor.getLong(cursor.getColumnIndex("readtime"));
        return c0564d;
    }

    /* JADX INFO: renamed from: a */
    public List m782a() {
        return m698a("select * from book_new   order by readtime desc", new String[0], 1);
    }

    /* JADX INFO: renamed from: a */
    public void m783a(int i, int i2) {
        m699a("update book_new set word_count=word_count+? where id=?", new Object[]{Integer.valueOf(i), Integer.valueOf(i2)});
    }

    /* JADX INFO: renamed from: a */
    public void m784a(C0564d c0564d) {
        m699a("insert into book_new(netid,word_count,name,author,path,pic,readedchapter,readedpostion,isTranslate,version,readtime) values(?,0,?,?,?,?,?,?,?,?,?);", new Object[]{c0564d.netBookId, c0564d.name, c0564d.author, c0564d.path, c0564d.imgPath, Integer.valueOf(c0564d.readedChapter), Integer.valueOf(c0564d.readedPosition), Integer.valueOf(c0564d.isTranslate), Integer.valueOf(c0564d.version), Long.valueOf(c0564d.readtime)});
    }

    /* JADX INFO: renamed from: b */
    public void m785b(int i) {
        m699a("delete from book_new where id=?", new Object[]{Integer.valueOf(i)});
    }

    /* JADX INFO: renamed from: b */
    public void m786b(C0564d c0564d) {
        m699a("update book_new set readedchapter=?,readedpostion=?,readtime=? where id=?", new Object[]{Integer.valueOf(c0564d.readedChapter), Integer.valueOf(c0564d.readedPosition), Long.valueOf(c0564d.readtime), Integer.valueOf(c0564d.getId())});
    }

    /* JADX INFO: renamed from: c */
    public C0564d m787c(int i) {
        return (C0564d) m697a("select * from book_new where id=?", new String[]{String.valueOf(i)}, 1);
    }
}
