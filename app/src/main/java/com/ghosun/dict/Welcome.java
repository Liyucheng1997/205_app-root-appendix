package com.ghosun.dict;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.widget.LinearLayout;
import com.ghosun.dict.p027d.C0500f;

/* JADX INFO: loaded from: classes.dex */
public class Welcome extends Activity {

    /* JADX INFO: renamed from: a */
    LinearLayout f642a;

    /* JADX INFO: renamed from: b */
    MyApplication f643b;

    /* JADX INFO: renamed from: c */
    Context f644c;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f643b = (MyApplication) getApplicationContext();
        this.f644c = this;
        getWindowManager().getDefaultDisplay().getMetrics(MyApplication.f545a);
        setContentView(R.layout.activity_welcome);
        getWindow().addFlags(67108864);
        C0500f c0500f = new C0500f(this);
        c0500f.m1392a(true);
        c0500f.m1393b(false);
        MyApplication myApplication = (MyApplication) getApplicationContext();
        c0500f.m1391a(myApplication.m759c().f2039b);
        this.f642a = (LinearLayout) findViewById(R.id.layoutSplash);
        this.f642a.setBackgroundResource(myApplication.m759c().f2039b);
        new AsyncTaskC0223a(this).execute(new Object[0]);
    }
}
