package com.ghosun.dict.p031f;

import com.ghosun.dict.MyApplication;
import com.tencent.p037mm.sdk.platformtools.FilePathGenerator;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ghosun.dict.f.g */
/* JADX INFO: loaded from: classes.dex */
public class C0567g implements Serializable {

    /* JADX INFO: renamed from: a */
    public String f2237a;

    /* JADX INFO: renamed from: b */
    public String f2238b;

    /* JADX INFO: renamed from: c */
    public String f2239c;

    /* JADX INFO: renamed from: d */
    public int f2240d;

    /* JADX INFO: renamed from: e */
    public int f2241e;

    /* JADX INFO: renamed from: f */
    public List f2242f = new ArrayList();

    public C0567g(String str) {
        this.f2237a = str;
        this.f2238b = "http://wx.xinwanv.com/book/" + str + ".character";
        this.f2239c = String.valueOf(MyApplication.f552h) + FilePathGenerator.ANDROID_DIR_SEP + str + ".character";
    }
}
