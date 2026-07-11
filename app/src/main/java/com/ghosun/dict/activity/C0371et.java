package com.ghosun.dict.activity;

import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.net.Uri;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import com.android.p017d.p018a.C0214b;
import com.android.p019e.C0217a;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.R;
import com.ghosun.dict.p023a.C0235l;
import com.ghosun.dict.p023a.C0236m;
import com.ghosun.dict.p031f.C0556am;
import com.ghosun.dict.p031f.C0559ap;
import com.p013a.C0201b;
import com.p013a.C0203d;
import com.p013a.C0204e;
import com.tencent.p037mm.sdk.ConstantsUI;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;
import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: renamed from: com.ghosun.dict.activity.et */
/* JADX INFO: loaded from: classes.dex */
class C0371et extends WebViewClient {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordMeaning f1785a;

    C0371et(WordMeaning wordMeaning) {
        this.f1785a = wordMeaning;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0516  */
    /* JADX WARN: Code duplicated, block: B:129:0x0522  */
    /* JADX WARN: Code duplicated, block: B:130:0x0533  */
    /* JADX WARN: Code duplicated, block: B:131:0x0553  */
    /* JADX WARN: Code duplicated, block: B:133:0x0559  */
    /* JADX WARN: Code duplicated, block: B:136:0x058b  */
    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        int iIndexOf;
        String str2;
        if (str != null) {
            if (str.startsWith("closesentence")) {
                this.f1785a.m1203i();
            } else if (str.startsWith("closediglossia")) {
                this.f1785a.m1206j();
            } else if (str.startsWith("closeetymonline")) {
                this.f1785a.m1201h();
            } else if (str.startsWith("closeensource")) {
                this.f1785a.m1199g();
            } else if (str.startsWith("closechsource")) {
                this.f1785a.m1197f();
            } else if (str.startsWith("closesynonym")) {
                this.f1785a.m1183b();
            } else if (str.startsWith("closege")) {
                this.f1785a.m1187c();
            } else if (str.startsWith("closecet4")) {
                this.f1785a.m1191d();
            } else if (str.startsWith("closecet6")) {
                this.f1785a.m1195e();
            } else if (str.startsWith("deletenote")) {
                this.f1785a.m1186b(str.substring(11));
            } else if (str.startsWith("addnote")) {
                if (MyApplication.f617n.gu_id <= 0) {
                    this.f1785a.startActivity(new Intent(this.f1785a.f1472h, (Class<?>) LoginActivity.class));
                } else {
                    Intent intent = new Intent(this.f1785a.f1472h, (Class<?>) WordNoteAddActivity.class);
                    intent.putExtra("wordId", this.f1785a.f1457A + 1);
                    intent.putExtra("word", this.f1785a.f1458B);
                    this.f1785a.startActivity(intent);
                }
            } else if (str.startsWith("etymatree")) {
                Intent intent2 = new Intent(this.f1785a.f1472h, (Class<?>) EtymonyTreeActivity.class);
                intent2.putExtra("wordId", this.f1785a.f1457A);
                intent2.putExtra("wordType", 0);
                this.f1785a.startActivity(intent2);
            } else if (str.startsWith("gedetail")) {
                try {
                    this.f1785a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://www.dicts.cn/html/exam/word/" + C0203d.m662a((String.valueOf(str.substring(9)) + "gwd10251220160426").getBytes()) + ".html")));
                } catch (Exception e) {
                }
            } else if (str.startsWith("cet4detail")) {
                try {
                    this.f1785a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://www.dicts.cn/html/exam/wordcet4/" + C0203d.m662a((String.valueOf(str.substring(11)) + "gwd10251220160426").getBytes()) + ".html")));
                } catch (Exception e2) {
                }
            } else if (str.startsWith("cet6detail")) {
                try {
                    this.f1785a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://www.dicts.cn/html/exam/wordcet6/" + C0203d.m662a((String.valueOf(str.substring(11)) + "gwd10251220160426").getBytes()) + ".html")));
                } catch (Exception e3) {
                }
            } else if (str.startsWith("jdljmore")) {
                Intent intent3 = new Intent(this.f1785a.f1472h, (Class<?>) SentenceListActivity.class);
                intent3.putExtra("word_id", -1);
                intent3.putExtra("word", this.f1785a.f1458B);
                this.f1785a.startActivity(intent3);
            } else if (str.startsWith("selectsynonym")) {
                Intent intent4 = new Intent(this.f1785a.f1472h, (Class<?>) SynonymListActivity.class);
                String[] strArrSplit = str.substring(14).split(FilePathGenerator.ANDROID_DIR_SEP);
                intent4.putExtra("synonyms", strArrSplit[0]);
                intent4.putExtra("word", strArrSplit[1]);
                this.f1785a.startActivity(intent4);
            } else if (str.startsWith("upetyma")) {
                Intent intent5 = new Intent(this.f1785a.f1472h, (Class<?>) UpSuggestionActivity.class);
                intent5.putExtra("type", 1);
                intent5.putExtra("word", this.f1785a.f1458B);
                this.f1785a.startActivity(intent5);
            } else if (str.startsWith("shareetyma")) {
                C0214b.m717a(this.f1785a.f1472h).m725a("http://a.app.qq.com/o/simple.jsp?pkgname=com.ghosun.dict", "词根词缀记忆字典-查询单词记忆法的字典", (Bitmap) null, "词根词缀记忆字典", true, (String) null);
            } else if (str.startsWith("adetyma")) {
                Intent intent6 = new Intent(this.f1785a.f1472h, (Class<?>) UpSuggestionActivity.class);
                intent6.putExtra("type", 1);
                intent6.putExtra("word", this.f1785a.f1458B);
                this.f1785a.startActivity(intent6);
            } else if (str.startsWith("etyma")) {
                int iIntValue = Integer.valueOf(str.substring(6)).intValue();
                if (iIntValue < 10000) {
                    Intent intent7 = new Intent(this.f1785a.f1472h, (Class<?>) EtymaWordsActivity.class);
                    intent7.putExtra("etymaId", iIntValue - 1);
                    this.f1785a.startActivity(intent7);
                } else {
                    Intent intent8 = new Intent(this.f1785a.f1472h, (Class<?>) DerivedListActivity.class);
                    intent8.putExtra("wordid", iIntValue - 12589);
                    this.f1785a.startActivity(intent8);
                }
            } else if (str.startsWith("author")) {
                String strSubstring = str.substring(7);
                if ("1".endsWith(strSubstring)) {
                    str2 = "栏目内容来自童哥的《童哥说单词：牛津词源全解》一书。童老师已经独家授权我发布该书的PDF版（1000多页），需要的话可以搜索关注公众号【高山词根】免费领取。另童老师新书《英语词源基础之前缀详解》已由清华大学出版社出版，各大电商平台有售。";
                } else {
                    str2 = "2".endsWith(strSubstring) ? "栏目内容来自钱博士（钱磊）的《英语词源故事集锦》，钱博士从事词源研究与写作多年，发布多本电子版词汇专著，想购买的请搜索关注公众号【高山词根】。" : "本栏目作者摩西，先后出版《摩西英语》系列、《英语单词圣经》、《SAT单词圣经》、《托福单词圣经》、《雅思单词圣经》等畅销书，更多内容请关注摩西的微信订阅号Moses-English或访问摩西的网站www.mosesenglish.com。";
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(this.f1785a);
                builder.setIcon(R.drawable.icon);
                builder.setTitle("说明");
                builder.setMessage(str2);
                builder.setPositiveButton("确 定", new DialogInterfaceOnClickListenerC0372eu(this));
                builder.show();
            } else if (str.startsWith("etymonline")) {
                str.substring(11);
                Toast.makeText(this.f1785a.f1472h, "更多内容，请扫描关注微信公众账号...", 0).show();
            } else if (str.startsWith("donor")) {
                Intent intent9 = new Intent(this.f1785a.f1472h, (Class<?>) Browser.class);
                intent9.putExtra("url", "file:///android_asset/aboutauthor.html");
                intent9.putExtra("title", "来自作者的一封信");
                intent9.putExtra("wx_share_title", ConstantsUI.PREF_FILE_PATH);
                this.f1785a.startActivity(intent9);
            } else if (str.startsWith("web")) {
                this.f1785a.f1486v = "http://www.dicts.cn/index.html";
                this.f1785a.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.f1785a.f1486v)));
            } else if (str.startsWith("voice")) {
                if (this.f1785a.f1458B != null) {
                    String lowerCase = this.f1785a.f1458B.substring(0, 1).toLowerCase();
                    String str3 = "http://hljios.10kbang.com:81/dictmp3/" + lowerCase + FilePathGenerator.ANDROID_DIR_SEP + this.f1785a.f1458B + ".mp3";
                    try {
                        this.f1785a.f1486v = String.valueOf(MyApplication.f551g) + FilePathGenerator.ANDROID_DIR_SEP + C0203d.m662a(str3.getBytes());
                    } catch (Exception e4) {
                        e4.printStackTrace();
                        this.f1785a.f1486v = ConstantsUI.PREF_FILE_PATH;
                    }
                    if (C0204e.m666a(this.f1785a.f1486v)) {
                        Toast.makeText(this.f1785a.getBaseContext(), "未知错误", 0).show();
                    } else {
                        boolean zExists = new File(this.f1785a.f1486v).exists();
                        if (!zExists) {
                            str3 = "http://www.dicts.cn/dictmp3/" + lowerCase + FilePathGenerator.ANDROID_DIR_SEP + this.f1785a.f1458B + ".mp3";
                            try {
                                this.f1785a.f1486v = String.valueOf(MyApplication.f551g) + FilePathGenerator.ANDROID_DIR_SEP + C0203d.m662a(str3.getBytes());
                            } catch (Exception e5) {
                                e5.printStackTrace();
                                this.f1785a.f1486v = ConstantsUI.PREF_FILE_PATH;
                            }
                            if (C0204e.m666a(this.f1785a.f1486v)) {
                                Toast.makeText(this.f1785a.getBaseContext(), "未知错误", 0).show();
                            } else {
                                zExists = new File(this.f1785a.f1486v).exists();
                                if (!zExists) {
                                    if (this.f1785a.f1466b == null) {
                                        this.f1785a.f1466b = new MediaPlayer();
                                    } else {
                                        this.f1785a.f1466b.reset();
                                    }
                                    try {
                                        FileInputStream fileInputStream = new FileInputStream(this.f1785a.f1486v);
                                        this.f1785a.f1466b.setDataSource(fileInputStream.getFD());
                                        fileInputStream.close();
                                        this.f1785a.f1466b.prepare();
                                    } catch (Exception e6) {
                                        e6.printStackTrace();
                                    }
                                    this.f1785a.f1466b.start();
                                } else if (C0217a.m728a(this.f1785a.f1472h)) {
                                    AsyncTaskC0373ev asyncTaskC0373ev = new AsyncTaskC0373ev(this, this.f1785a.f1472h, false);
                                    asyncTaskC0373ev.f560d = false;
                                    asyncTaskC0373ev.f561e = false;
                                    asyncTaskC0373ev.f562f = true;
                                    asyncTaskC0373ev.f567k = this.f1785a.f1486v;
                                    asyncTaskC0373ev.f565i = str3;
                                    asyncTaskC0373ev.m710a();
                                } else {
                                    Toast.makeText(this.f1785a.getBaseContext(), "无法连接到语音服务器.", 0).show();
                                }
                            }
                        } else if (!zExists) {
                            if (this.f1785a.f1466b == null) {
                                this.f1785a.f1466b = new MediaPlayer();
                            } else {
                                this.f1785a.f1466b.reset();
                            }
                            try {
                                FileInputStream fileInputStream2 = new FileInputStream(this.f1785a.f1486v);
                                this.f1785a.f1466b.setDataSource(fileInputStream2.getFD());
                                fileInputStream2.close();
                                this.f1785a.f1466b.prepare();
                                this.f1785a.f1466b.start();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        } else if (C0217a.m728a(this.f1785a.f1472h)) {
                            Toast.makeText(this.f1785a.getBaseContext(), "无法连接到语音服务器.", 0).show();
                        } else {
                            AsyncTaskC0373ev asyncTaskC0373ev2 = new AsyncTaskC0373ev(this, this.f1785a.f1472h, false);
                            asyncTaskC0373ev2.f560d = false;
                            asyncTaskC0373ev2.f561e = false;
                            asyncTaskC0373ev2.f562f = true;
                            asyncTaskC0373ev2.f567k = this.f1785a.f1486v;
                            asyncTaskC0373ev2.f565i = str3;
                            asyncTaskC0373ev2.m710a();
                        }
                    }
                }
            } else if (str.startsWith("beidanci")) {
                Intent intent10 = new Intent(this.f1785a.f1472h, (Class<?>) Browser.class);
                intent10.putExtra("url", "https://mp.weixin.qq.com/s/xW7yomOj3q9acfGHtleH0w");
                intent10.putExtra("title", "小 窍 门");
                intent10.putExtra("wx_share_title", ConstantsUI.PREF_FILE_PATH);
                this.f1785a.startActivity(intent10);
            } else if (str.startsWith("add") && this.f1785a.f1458B != null) {
                C0559ap c0559ap = new C0559ap();
                c0559ap.word = this.f1785a.f1458B;
                String str4 = ConstantsUI.PREF_FILE_PATH;
                if (this.f1785a.f1459C != null && (iIndexOf = (str4 = new String(this.f1785a.f1459C)).indexOf("<hr>")) > 0) {
                    str4 = str4.substring(0, iIndexOf);
                }
                c0559ap.meaning = str4;
                c0559ap.inDate = new C0201b().m658a("yyyy-MM-dd");
                if (this.f1785a.f1465a.m758b().f2064a == 0) {
                    c0559ap.group_id = this.f1785a.f1465a.m758b().f2065b == -1 ? 0 : this.f1785a.f1465a.m758b().f2065b;
                } else {
                    c0559ap.group_id = 0;
                }
                C0236m c0236m = new C0236m(this.f1785a.f1472h);
                if (c0236m.m862a(c0559ap.word) <= 0) {
                    c0236m.m861a(c0559ap);
                    this.f1785a.f1465a.m758b().f2066e.add(0, c0559ap);
                    Toast.makeText(this.f1785a.f1472h, "生词本已添加", 0).show();
                    int i = Integer.parseInt(this.f1785a.f1465a.m760d().m1303a(c0559ap.word)[2]);
                    C0235l c0235l = new C0235l(this.f1785a.f1472h);
                    if (c0235l.m834a(MyApplication.f617n.gu_id, i) <= 0) {
                        C0556am c0556am = new C0556am();
                        c0556am.user_id = MyApplication.f617n.gu_id;
                        c0556am.word_pos = i;
                        c0556am.remember_times = 0;
                        long jM660b = new C0201b().m660b();
                        c0556am.next_date = 0L;
                        c0556am.rem_date = jM660b;
                        c0556am.err_date = jM660b;
                        c0556am.wc_status = 2;
                        c0556am.t_count = 1;
                        c0556am.r_count = 0;
                        c0556am.e_count = 1;
                        c0235l.m839a(c0556am);
                    }
                } else {
                    Toast.makeText(this.f1785a.f1472h, "单词已经存在", 0).show();
                }
            }
        }
        return true;
    }
}
