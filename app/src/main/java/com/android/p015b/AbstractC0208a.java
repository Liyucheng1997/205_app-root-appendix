package com.android.p015b;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.ghosun.dict.MyApplication;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.android.b.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0208a extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a */
    public static final String f556a = MyApplication.f555k;

    public AbstractC0208a(Context context) {
        super(context, f556a, (SQLiteDatabase.CursorFactory) null, 15);
    }

    /* JADX INFO: renamed from: a */
    public int m692a(String str, Object[] objArr, String str2) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        if (objArr == null) {
            try {
                objArr = new Object[0];
            } catch (SQLException e) {
                e.printStackTrace();
                return 0;
            }
        }
        writableDatabase.execSQL(str, objArr);
        Cursor cursorRawQuery = writableDatabase.rawQuery("select last_insert_rowid() from " + str2, null);
        cursorRawQuery.moveToFirst();
        if (cursorRawQuery.isAfterLast()) {
            return 0;
        }
        return cursorRawQuery.getInt(0);
    }

    /* JADX INFO: renamed from: a */
    public int m693a(String str, String[] strArr) {
        try {
            Cursor cursorRawQuery = getReadableDatabase().rawQuery(str, strArr);
            cursorRawQuery.moveToFirst();
            if (cursorRawQuery.isAfterLast()) {
                return 0;
            }
            return cursorRawQuery.getInt(0);
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract Object mo694a(int i);

    /* JADX INFO: renamed from: a */
    protected Object m695a(Cursor cursor, int... iArr) {
        return mo696a(mo694a(iArr[0]), cursor, iArr.length >= 2 ? iArr[1] : iArr[0]);
    }

    /* JADX INFO: renamed from: a */
    protected abstract Object mo696a(Object obj, Cursor cursor, int i);

    /* JADX INFO: renamed from: a */
    public Object m697a(String str, String[] strArr, int i) {
        try {
            Cursor cursorRawQuery = getReadableDatabase().rawQuery(str, strArr);
            cursorRawQuery.moveToFirst();
            if (cursorRawQuery.isAfterLast()) {
                return null;
            }
            return m695a(cursorRawQuery, i);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public List m698a(String str, String[] strArr, int... iArr) {
        SQLiteDatabase readableDatabase = getReadableDatabase();
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorRawQuery = readableDatabase.rawQuery(str, strArr);
            cursorRawQuery.moveToFirst();
            while (!cursorRawQuery.isAfterLast()) {
                arrayList.add(m695a(cursorRawQuery, iArr));
                cursorRawQuery.moveToNext();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public void m699a(String str, Object[] objArr) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        if (objArr == null) {
            try {
                objArr = new Object[0];
            } catch (SQLException e) {
                e.printStackTrace();
                return;
            }
        }
        writableDatabase.execSQL(str, objArr);
    }

    /* JADX INFO: renamed from: a */
    public boolean m700a(InterfaceC0209b interfaceC0209b) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        try {
            boolean zMo701a = interfaceC0209b.mo701a(this);
            if (zMo701a) {
                writableDatabase.setTransactionSuccessful();
            }
            return zMo701a;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            writableDatabase.endTransaction();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT count(*) FROM sqlite_master WHERE type='table' AND name='book_new'", null);
        cursorRawQuery.moveToFirst();
        if (!cursorRawQuery.isAfterLast()) {
            int i = cursorRawQuery.getInt(0);
            if (sQLiteDatabase.getVersion() < 2 && i > 0) {
                onUpgrade(sQLiteDatabase, 1, 2);
                return;
            }
        }
        sQLiteDatabase.execSQL("CREATE TABLE if not exists book_new (id integer primary key autoincrement,netid text not null,word_count integer,name text not null,author text not null,path text not null,pic text not null,readedchapter integer not null,readedpostion integer not null,isTranslate integer not null,version integer not null,readtime integer not null);");
        sQLiteDatabase.execSQL("create table if not exists word (_id integer primary key autoincrement, group_id integer, word text, meaning text, indate text, level integer, remember_level integer, remember_date integer)");
        sQLiteDatabase.execSQL("CREATE TABLE book_word (id integer primary key autoincrement,bookId integer not null,dict_pos integer,readedchapter integer not null,readedpostion integer not null,word text not null,start integer not null,end integer not null, createdate INTEGER default 0 );");
        sQLiteDatabase.execSQL("CREATE TABLE if not exists mark( id integer primary key autoincrement, bookId integer not null, readedchapter integer not null, readedpostion integer not null, lineText text not null, markTime text not null) ");
        sQLiteDatabase.execSQL("create table if not exists searchword (_id integer primary key autoincrement, word text, meaning text, indate text)");
        sQLiteDatabase.execSQL("create table if not exists word_group (id integer primary key autoincrement, name text)");
        sQLiteDatabase.execSQL("create table if not exists note (id integer primary key autoincrement, nb_id integer, nb_title text, nb_url text, nb_type integer, user_id integer, user_name text, user_avatar text, type integer)");
        sQLiteDatabase.execSQL("CREATE TABLE if not exists character (character_id integer primary key,character_name text ,character_chname text ,character_meaning text ,book_id integer ,updatedate integer );");
        sQLiteDatabase.execSQL("CREATE TABLE if not exists news (gn_id integer primary key,gn_title text ,gn_url text ,gn_update_time text ,read_type integer  default 0,gnt_id integer  );");
        sQLiteDatabase.execSQL("CREATE TABLE if not exists wordcard (wc_id integer primary key autoincrement,user_id integer,word_pos integer,remember_times integer,next_date bigint,rem_date bigint,err_date bigint,wc_status integer,t_count integer,r_count integer,e_count integer,review_count integer default 0,wc_word text,wc_meaning text,wc_phone text);");
        sQLiteDatabase.execSQL("CREATE TABLE if not exists wordcard (wc_id integer primary key autoincrement,user_id integer,word_pos integer,remember_times integer,next_date bigint,rem_date bigint,err_date bigint,wc_status integer,t_count integer,r_count integer,e_count integer,review_count integer default 0,wc_word text,wc_meaning text,wc_phone text);");
        sQLiteDatabase.execSQL("CREATE TABLE if not exists wordmean_count (id integer primary key ,word_id integer, word text,note_count integer,book_count integer);");
        sQLiteDatabase.execSQL("CREATE TABLE if not exists wordcard_booklesson (wwb_id integer,wwb_name text,wwb_total integer,now_lesson integer);");
        sQLiteDatabase.execSQL("CREATE TABLE if not exists net_dict_down (nd_id integer primary key,nd_type integer,nd_size integer,nd_name text,nd_code text,nd_addr text,nd_version text,update_time text,state integer);");
        sQLiteDatabase.execSQL("CREATE TABLE if not exists wxarticle (a_id integer primary key,ac_id integer ,a_url text ,a_title text ,a_jpg text ,a_desc text ,a_words text ,a_date text ,read_type integer default 0 );");
        sQLiteDatabase.execSQL("create table if not exists note_user (id integer primary key autoincrement, nb_id integer, nb_title text, word_id integer, word text)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i < 2) {
            sQLiteDatabase.execSQL("alter table word add group_id integer default 0");
            sQLiteDatabase.execSQL("alter table book_new add word_count integer default 0");
            sQLiteDatabase.execSQL("create table if not exists word_group (id integer primary key autoincrement, name text)");
            sQLiteDatabase.execSQL("CREATE TABLE book_word (id integer primary key autoincrement,bookId integer not null,dict_pos integer,readedchapter integer not null,readedpostion integer not null,word text not null,start integer not null,end integer not null, createdate INTEGER default 0 );");
            sQLiteDatabase.execSQL("create table if not exists note (id integer primary key autoincrement, nb_id integer, nb_title text, nb_url text, nb_type integer, user_id integer, user_name text, user_avatar text, type integer)");
            sQLiteDatabase.execSQL("CREATE TABLE if not exists character (character_id integer primary key,character_name text ,character_chname text ,character_meaning text ,book_id integer ,updatedate integer );");
            sQLiteDatabase.execSQL("CREATE TABLE if not exists news (gn_id integer primary key,gn_title text ,gn_url text ,gnt_id integer  );");
        }
        if (i < 4) {
            sQLiteDatabase.execSQL("alter table word add remember_level integer default 0");
            sQLiteDatabase.execSQL("alter table word add remember_date integer default 0");
        }
        if (i < 5) {
            sQLiteDatabase.execSQL("CREATE TABLE if not exists wordcard (wc_id integer primary key autoincrement,user_id integer,word_pos integer,remember_times integer,next_date bigint,rem_date bigint,err_date bigint,wc_status integer,t_count integer,r_count integer,e_count integer);");
        }
        if (i < 6) {
            sQLiteDatabase.execSQL("CREATE TABLE if not exists wordmean_count (id integer primary key ,note_count integer,book_count integer, word word);");
        }
        if (i < 7) {
            sQLiteDatabase.execSQL("delete from book_new ");
            sQLiteDatabase.execSQL("alter table wordcard add review_count integer default 0");
        }
        if (i < 8) {
            sQLiteDatabase.execSQL("CREATE TABLE if not exists wordcard_booklesson (wwb_id integer,wwb_name text,wwb_total integer,now_lesson integer);");
        }
        if (i < 9) {
            sQLiteDatabase.execSQL("CREATE TABLE if not exists net_dict_down (nd_id integer primary key,nd_type integer,nd_size integer,nd_name text,nd_code text,nd_addr text,nd_version text,update_time text,state integer);");
        }
        if (i < 10) {
            try {
                sQLiteDatabase.execSQL("alter table news add gn_update_time text ");
                sQLiteDatabase.execSQL("alter table news add read_type integer default 0");
            } catch (Exception e) {
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS news");
                sQLiteDatabase.execSQL("CREATE TABLE if not exists news (gn_id integer primary key,gn_title text ,gn_url text ,gn_update_time text ,read_type integer  default 0,gnt_id integer  );");
            }
        }
        if (i < 11) {
            sQLiteDatabase.execSQL("CREATE TABLE if not exists wxarticle (a_id integer primary key,ac_id integer ,a_url text ,a_title text ,a_jpg text ,a_desc text ,a_words text ,a_date text ,read_type integer default 0 );");
        }
        if (i < 12) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS news");
            sQLiteDatabase.execSQL("CREATE TABLE if not exists news (gn_id integer primary key,gn_title text ,gn_url text ,gn_update_time text ,read_type integer  default 0,gnt_id integer  );");
        }
        if (i < 13) {
            sQLiteDatabase.execSQL("create table if not exists note_user (id integer primary key autoincrement, nb_id integer, nb_title text, word_id integer, word text)");
            sQLiteDatabase.execSQL("alter table wordmean_count add word_id integer ");
        }
        if (i < 14) {
            sQLiteDatabase.execSQL("alter table wordcard add wc_word text");
            sQLiteDatabase.execSQL("alter table wordcard add wc_meaning text");
            sQLiteDatabase.execSQL("alter table wordcard add wc_phone text ");
        }
        if (i < 15) {
            sQLiteDatabase.execSQL("alter table wordmean_count add word text ");
            sQLiteDatabase.execSQL("alter table note_user add word text ");
        }
    }
}
