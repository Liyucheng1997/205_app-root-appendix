package com.ghosun.dict.p030e;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.p014a.AbstractC0207b;
import com.ghosun.dict.R;
import com.ghosun.dict.activity.ImageShowActivity;
import com.ghosun.dict.activity.WordNoteActivity;
import com.ghosun.dict.activity.WordNotePersonActivity;
import com.ghosun.dict.p031f.C0558ao;

/* JADX INFO: renamed from: com.ghosun.dict.e.af */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC0512af extends AbstractC0207b implements View.OnClickListener {

    /* JADX INFO: renamed from: d */
    LinearLayout f2088d;

    /* JADX INFO: renamed from: e */
    ImageView f2089e;

    /* JADX INFO: renamed from: f */
    TextView f2090f;

    /* JADX INFO: renamed from: g */
    TextView f2091g;

    /* JADX INFO: renamed from: h */
    ImageView f2092h;

    /* JADX INFO: renamed from: i */
    ImageView f2093i;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_wordnote;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        WordNoteActivity wordNoteActivity = (WordNoteActivity) this.f542a.f532a;
        this.f2088d = (LinearLayout) view.findViewById(R.id.LinearLayout01);
        this.f2089e = (ImageView) view.findViewById(R.id.ImageView01);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f2089e.getLayoutParams();
        layoutParams.width = wordNoteActivity.f1493b;
        layoutParams.height = wordNoteActivity.f1493b;
        this.f2089e.setOnClickListener(this);
        this.f2090f = (TextView) view.findViewById(R.id.TextView01);
        this.f2091g = (TextView) view.findViewById(R.id.TextView02);
        this.f2092h = (ImageView) view.findViewById(R.id.ImageView02);
        ((RelativeLayout.LayoutParams) this.f2092h.getLayoutParams()).height = wordNoteActivity.f1494c;
        this.f2092h.setVisibility(8);
        this.f2092h.setOnClickListener(this);
        this.f2093i = (ImageView) view.findViewById(R.id.ImageView0right);
        if (wordNoteActivity.f1492a.m759c().m1385b()) {
            this.f2091g.setTextColor(-7829368);
            this.f2090f.setTextColor(-3355444);
        } else {
            this.f2091g.setTextColor(-16777216);
            this.f2090f.setTextColor(-12303292);
        }
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        C0558ao c0558ao = (C0558ao) this.f544c;
        WordNoteActivity wordNoteActivity = (WordNoteActivity) this.f542a.f532a;
        this.f2090f.setText(c0558ao.user_name);
        this.f2091g.setText(c0558ao.nb_title);
        switch (c0558ao.nb_type) {
            case 2:
                this.f2093i.setVisibility(4);
                this.f2092h.setVisibility(0);
                String str = String.valueOf(c0558ao.nb_url) + this.f543b;
                this.f2092h.setTag(str);
                this.f2092h.setImageResource(R.drawable.icon);
                new AsyncTaskC0513ag(this, this.f542a.f532a, c0558ao.nb_url, 0, wordNoteActivity.f1494c, 0, str).m740a();
                break;
            case 3:
                this.f2093i.setVisibility(0);
                this.f2092h.setVisibility(8);
                break;
            default:
                this.f2093i.setVisibility(4);
                this.f2092h.setVisibility(8);
                break;
        }
        String str2 = String.valueOf(c0558ao.user_avatar) + this.f543b;
        this.f2089e.setTag(str2);
        this.f2089e.setImageResource(R.drawable.default_photo);
        new AsyncTaskC0514ah(this, this.f542a.f532a, c0558ao.user_avatar, wordNoteActivity.f1493b, wordNoteActivity.f1493b, 0, str2).m740a();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C0558ao c0558ao = (C0558ao) this.f544c;
        ((WordNoteActivity) this.f542a.f532a).f1496e = true;
        switch (view.getId()) {
            case R.id.ImageView01 /* 2131099816 */:
                Intent intent = new Intent(this.f542a.f532a, (Class<?>) WordNotePersonActivity.class);
                intent.putExtra("user_id", c0558ao.user_id);
                intent.putExtra("user_name", c0558ao.user_name);
                intent.putExtra("user_avatar", c0558ao.user_avatar);
                this.f542a.f532a.startActivity(intent);
                break;
            case R.id.ImageView02 /* 2131099848 */:
                Intent intent2 = new Intent(this.f542a.f532a, (Class<?>) ImageShowActivity.class);
                intent2.putExtra("IMGPATH", c0558ao.nb_url);
                this.f542a.f532a.startActivity(intent2);
                break;
        }
    }
}
