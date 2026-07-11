package com.ghosun.dict.activity;

import com.android.p015b.AbstractC0208a;
import com.android.p015b.InterfaceC0209b;
import com.ghosun.dict.MyApplication;
import com.ghosun.dict.p023a.C0235l;
import com.ghosun.dict.p031f.C0556am;
import com.p013a.C0201b;
import com.tencent.p037mm.sdk.ConstantsUI;
import com.tencent.p037mm.sdk.platformtools.SpecilApiUtil;
import java.util.Set;

/* JADX INFO: renamed from: com.ghosun.dict.activity.dk */
/* JADX INFO: loaded from: classes.dex */
class C0335dk implements InterfaceC0209b {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ AsyncTaskC0334dj f1726a;

    /* JADX INFO: renamed from: b */
    private final /* synthetic */ int[] f1727b;

    /* JADX INFO: renamed from: c */
    private final /* synthetic */ Set f1728c;

    C0335dk(AsyncTaskC0334dj asyncTaskC0334dj, int[] iArr, Set set) {
        this.f1726a = asyncTaskC0334dj;
        this.f1727b = iArr;
        this.f1728c = set;
    }

    @Override // com.android.p015b.InterfaceC0209b
    /* JADX INFO: renamed from: a */
    public boolean mo701a(AbstractC0208a abstractC0208a) {
        String strSubstring;
        String str;
        String strSubstring2;
        String str2;
        int iLastIndexOf;
        int iIndexOf;
        int iIndexOf2;
        C0235l c0235l = (C0235l) abstractC0208a;
        for (int i = 0; i < this.f1727b.length; i++) {
            if (this.f1727b[i] >= 0 && !this.f1728c.contains(Integer.valueOf(this.f1727b[i]))) {
                this.f1728c.add(Integer.valueOf(this.f1727b[i]));
                C0556am c0556am = new C0556am();
                c0556am.user_id = MyApplication.f617n.gu_id;
                c0556am.word_pos = this.f1727b[i];
                c0556am.remember_times = 0;
                long jM660b = new C0201b().m660b();
                c0556am.next_date = 0L;
                c0556am.rem_date = jM660b;
                c0556am.err_date = jM660b;
                c0556am.wc_status = 2;
                c0556am.t_count = 1;
                c0556am.r_count = 0;
                c0556am.e_count = 1;
                String strTrim = new String(this.f1726a.f1725c.f1205a.m760d().m1314e(c0556am.word_pos)).toLowerCase().trim();
                String str3 = new String(this.f1726a.f1725c.f1205a.m760d().m1316f(c0556am.word_pos));
                int iIndexOf3 = str3.indexOf("<hr>");
                if (iIndexOf3 > 0) {
                    str3 = str3.substring(0, iIndexOf3);
                }
                if (!str3.startsWith("英[") || (iIndexOf2 = str3.indexOf("]") + 1) <= 0) {
                    strSubstring = str3;
                    str = ConstantsUI.PREF_FILE_PATH;
                } else {
                    String strSubstring3 = str3.substring(0, iIndexOf2);
                    strSubstring = str3.substring(iIndexOf2);
                    str = strSubstring3;
                }
                if (!strSubstring.startsWith("美[") || (iIndexOf = strSubstring.indexOf("]") + 1) <= 0) {
                    strSubstring2 = strSubstring;
                    str2 = ConstantsUI.PREF_FILE_PATH;
                } else {
                    String strSubstring4 = strSubstring.substring(0, iIndexOf);
                    strSubstring2 = strSubstring.substring(iIndexOf);
                    str2 = strSubstring4;
                }
                if (strSubstring2.endsWith("】") && (iLastIndexOf = strSubstring2.lastIndexOf("【")) > 0) {
                    strSubstring2 = strSubstring2.substring(0, iLastIndexOf);
                }
                int length = strSubstring2.length() - 1;
                if (strSubstring2.lastIndexOf(SpecilApiUtil.LINE_SEP) == length) {
                    strSubstring2 = strSubstring2.substring(0, length);
                }
                c0556am.wc_word = strTrim;
                c0556am.wc_meaning = strSubstring2;
                c0556am.wc_phone = String.valueOf(str) + str2;
                c0235l.m839a(c0556am);
            }
        }
        return true;
    }
}
