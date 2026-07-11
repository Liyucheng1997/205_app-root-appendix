package com.ghosun.dict.p023a;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.android.p015b.AbstractC0208a;
import com.ghosun.dict.p031f.C0556am;
import com.p013a.C0201b;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.ghosun.dict.a.l */
/* JADX INFO: loaded from: classes.dex */
public class C0235l extends AbstractC0208a {
    public C0235l(Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: a */
    public int m834a(int i, int i2) {
        return m693a("select count(*) count from wordcard where (user_id=? or user_id=0) and word_pos =? ", new String[]{String.valueOf(i), String.valueOf(i2)});
    }

    /* JADX INFO: renamed from: a */
    public int m835a(int i, long j) {
        return m693a("select count(*) count from wordcard where (user_id=? or user_id=0)  and (remember_times < 9 and ( r_count>0 and e_count>0)) and next_date<?", new String[]{String.valueOf(i), String.valueOf(j)});
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo694a(int i) {
        switch (i) {
            case 1:
                return new C0556am();
            default:
                return null;
        }
    }

    @Override // com.android.p015b.AbstractC0208a
    /* JADX INFO: renamed from: a */
    protected Object mo696a(Object obj, Cursor cursor, int i) {
        switch (i) {
            case 1:
                C0556am c0556am = (C0556am) obj;
                c0556am.wc_id = cursor.getInt(cursor.getColumnIndex("wc_id"));
                c0556am.user_id = cursor.getInt(cursor.getColumnIndex("user_id"));
                c0556am.word_pos = cursor.getInt(cursor.getColumnIndex("word_pos"));
                c0556am.remember_times = cursor.getInt(cursor.getColumnIndex("remember_times"));
                c0556am.next_date = cursor.getLong(cursor.getColumnIndex("next_date"));
                c0556am.rem_date = cursor.getLong(cursor.getColumnIndex("rem_date"));
                c0556am.err_date = cursor.getLong(cursor.getColumnIndex("err_date"));
                c0556am.wc_status = cursor.getInt(cursor.getColumnIndex("wc_status"));
                c0556am.t_count = cursor.getInt(cursor.getColumnIndex("t_count"));
                c0556am.r_count = cursor.getInt(cursor.getColumnIndex("r_count"));
                c0556am.e_count = cursor.getInt(cursor.getColumnIndex("e_count"));
                c0556am.wc_word = cursor.getString(cursor.getColumnIndex("wc_word"));
                c0556am.wc_meaning = cursor.getString(cursor.getColumnIndex("wc_meaning"));
                c0556am.wc_phone = cursor.getString(cursor.getColumnIndex("wc_phone"));
                return c0556am;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public List m836a() {
        return m698a("select * from wordcard where wc_word is null", (String[]) null, 1);
    }

    /* JADX INFO: renamed from: a */
    public void m837a(int i, int i2, int i3) {
        m699a(i3 == 2 ? "update wordcard set wc_status = 2 where wc_id in (select wc_id from wordcard where (user_id=? or user_id=0)  and wc_status = 0 order by word_pos limit 0,? )" : "update wordcard set wc_status = 2 where wc_id in (select wc_id from wordcard where (user_id=? or user_id=0)  and wc_status = 0 order by wc_id limit 0,? )", new Object[]{String.valueOf(i), String.valueOf(i2)});
    }

    /* JADX INFO: renamed from: a */
    public void m838a(int i, String str) {
        m699a("update wordcard set wc_status = 2 where wc_id in (" + str + ")", (Object[]) null);
    }

    /* JADX INFO: renamed from: a */
    public void m839a(C0556am c0556am) {
        m699a("insert into wordcard( user_id,word_pos,remember_times,next_date,rem_date,err_date,wc_status,t_count,r_count,e_count,wc_word,wc_meaning,wc_phone) values(?,?,?,?,?,?,?,?,?,?,?,?,?);", new Object[]{Integer.valueOf(c0556am.user_id), Integer.valueOf(c0556am.word_pos), Integer.valueOf(c0556am.remember_times), Long.valueOf(c0556am.next_date), Long.valueOf(c0556am.rem_date), Long.valueOf(c0556am.err_date), Integer.valueOf(c0556am.wc_status), Integer.valueOf(c0556am.t_count), Integer.valueOf(c0556am.r_count), Integer.valueOf(c0556am.e_count), c0556am.wc_word, c0556am.wc_meaning, c0556am.wc_phone});
    }

    /* JADX INFO: renamed from: b */
    public List m840b(int i, int i2) {
        return m698a(i2 == 2 ? "select * from wordcard where (user_id=? or user_id=0)  and wc_status=0 order by wc_id" : "select * from wordcard where (user_id=? or user_id=0)  and wc_status=1 order by wc_id", new String[]{String.valueOf(i)}, 1);
    }

    /* JADX INFO: renamed from: b */
    public List m841b(int i, long j) {
        return m698a("select * from wordcard where (user_id=? or user_id=0)  and (((remember_times < 9 and ( r_count>0 and e_count>0)) and next_date<? ) or (wc_status =2)) order by wc_status desc", new String[]{String.valueOf(i), String.valueOf(j)}, 1);
    }

    /* JADX INFO: renamed from: b */
    public void m842b() {
        m699a("update wordcard set review_count=0", new Object[0]);
    }

    /* JADX INFO: renamed from: b */
    public void m843b(int i) {
        m699a("delete from wordcard where (user_id=? or user_id=0) ", new Object[]{Integer.valueOf(i)});
    }

    /* JADX INFO: renamed from: b */
    public void m844b(C0556am c0556am) {
        m699a("update wordcard set remember_times=?,next_date=?,rem_date=?,err_date=?,wc_status=?,t_count=?,r_count=?,e_count=? where wc_id=?", new Object[]{Integer.valueOf(c0556am.remember_times), Long.valueOf(c0556am.next_date), Long.valueOf(c0556am.rem_date), Long.valueOf(c0556am.err_date), Integer.valueOf(c0556am.wc_status), Integer.valueOf(c0556am.t_count), Integer.valueOf(c0556am.r_count), Integer.valueOf(c0556am.e_count), Integer.valueOf(c0556am.wc_id)});
    }

    /* JADX INFO: renamed from: c */
    public int m845c(int i, long j) {
        return m693a("select count(*) count from wordcard where (user_id=? or user_id=0)  and (((remember_times < 9 and ( r_count>0 and e_count>0)) and next_date<?)or(wc_status =2 ))", new String[]{String.valueOf(i), String.valueOf(j)});
    }

    /* JADX INFO: renamed from: c */
    public List m846c(int i, int i2) {
        if (i2 == 1) {
            return m698a("select * from wordcard where (user_id=? or user_id=0)  and rem_date>=? order by word_pos", new String[]{String.valueOf(i), String.valueOf(new C0201b(new Date()).m657a(0, 0, 0).m660b())}, 1);
        }
        return i2 == 2 ? m698a("select * from wordcard where (user_id=? or user_id=0)  and (remember_times < 9 and ( r_count>0 and e_count>0)) order by word_pos", new String[]{String.valueOf(i)}, 1) : m698a("select * from wordcard where (user_id=? or user_id=0)  and (remember_times > 9 or ( r_count>0 and e_count<=0)) order by word_pos", new String[]{String.valueOf(i)}, 1);
    }

    /* JADX INFO: renamed from: c */
    public void m847c(int i) {
        m699a("update wordcard set wc_status = 0 where (user_id=? or user_id=0) and wc_status = 2", new Object[]{Integer.valueOf(i)});
    }

    /* JADX INFO: renamed from: c */
    public void m848c(C0556am c0556am) {
        m699a("update wordcard set wc_word=?,wc_meaning=?,wc_phone=? where wc_id=?", new Object[]{c0556am.wc_word, c0556am.wc_meaning, c0556am.wc_phone, Integer.valueOf(c0556am.wc_id)});
    }

    /* JADX INFO: renamed from: d */
    public int m849d(int i) {
        return m693a("select count(*) count from wordcard where (user_id=? or user_id=0) ", new String[]{String.valueOf(i)});
    }

    /* JADX INFO: renamed from: d */
    public List m850d(int i, int i2) {
        switch (i2) {
            case 0:
                return m853g(i);
            case 1:
                return m854h(i);
            case 2:
                return m855i(i);
            case 3:
                return m856j(i);
            case 4:
                return m857k(i);
            case 5:
                return m840b(i, 2);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public int m851e(int i) {
        return m693a("select count(*) count from wordcard where (user_id=? or user_id=0)  and wc_status =2 ", new String[]{String.valueOf(i)});
    }

    /* JADX INFO: renamed from: f */
    public int m852f(int i) {
        return m693a("select count(*) count from wordcard where (user_id=? or user_id=0)  and wc_status =1 ", new String[]{String.valueOf(i)});
    }

    /* JADX INFO: renamed from: g */
    public List m853g(int i) {
        return m698a("select * from wordcard where (user_id=? or user_id=0)  and t_count > 0 and review_count = 0 order by wc_id   limit 0,100", new String[]{String.valueOf(i)}, 1);
    }

    /* JADX INFO: renamed from: h */
    public List m854h(int i) {
        return m698a("select * from wordcard where (user_id=? or user_id=0)  and (remember_times < 9 and ( r_count>0 and e_count>0))  and review_count = 0 order by wc_id  limit 0,100", new String[]{String.valueOf(i)}, 1);
    }

    /* JADX INFO: renamed from: i */
    public List m855i(int i) {
        return m698a("select * from wordcard where (user_id=? or user_id=0)  and (remember_times > 9 or ( r_count>0 and e_count<=0))  and review_count = 0 order by wc_id   limit 0,100", new String[]{String.valueOf(i)}, 1);
    }

    /* JADX INFO: renamed from: j */
    public List m856j(int i) {
        return m698a("select * from wordcard where (user_id=? or user_id=0)  and rem_date>? and review_count = 0 order by wc_id   limit 0,100", new String[]{String.valueOf(i), String.valueOf(new C0201b().m656a(-1).m660b())}, 1);
    }

    /* JADX INFO: renamed from: k */
    public List m857k(int i) {
        return m698a("select * from wordcard where (user_id=? or user_id=0)  and err_date>? and review_count = 0 order by wc_id   limit 0,100", new String[]{String.valueOf(i), String.valueOf(new C0201b().m656a(-1).m660b())}, 1);
    }

    /* JADX INFO: renamed from: l */
    public void m858l(int i) {
        m699a("update wordcard set review_count=1 where wc_id=?", new Object[]{Integer.valueOf(i)});
    }

    /* JADX INFO: renamed from: m */
    public int m859m(int i) {
        return m693a("select count(*) count from wordcard where (user_id=? or user_id=0)  and review_count = 0 and t_count > 0 ", new String[]{String.valueOf(i)});
    }

    /* JADX INFO: renamed from: n */
    public Set m860n(int i) {
        SQLiteDatabase readableDatabase = getReadableDatabase();
        HashSet hashSet = new HashSet();
        try {
            Cursor cursorRawQuery = readableDatabase.rawQuery("select word_pos from wordcard where (user_id=? or user_id=0)  ", new String[]{String.valueOf(i)});
            cursorRawQuery.moveToFirst();
            while (!cursorRawQuery.isAfterLast()) {
                hashSet.add(Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("word_pos"))));
                cursorRawQuery.moveToNext();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return hashSet;
    }
}
