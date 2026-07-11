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
import com.ghosun.dict.activity.MainWordNoteActivity;
import com.ghosun.dict.activity.WordNotePersonActivity;
import com.ghosun.dict.p031f.C0558ao;

/* JADX INFO: renamed from: com.ghosun.dict.e.j */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC0526j extends AbstractC0207b implements View.OnClickListener {

    /* JADX INFO: renamed from: d */
    LinearLayout f2134d;

    /* JADX INFO: renamed from: e */
    ImageView f2135e;

    /* JADX INFO: renamed from: f */
    TextView f2136f;

    /* JADX INFO: renamed from: g */
    TextView f2137g;

    /* JADX INFO: renamed from: h */
    ImageView f2138h;

    /* JADX INFO: renamed from: i */
    ImageView f2139i;

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected int mo689a() {
        return R.layout.listview_wordnote;
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: a */
    protected void mo690a(View view) {
        MainWordNoteActivity mainWordNoteActivity = (MainWordNoteActivity) this.f542a.f532a;
        this.f2134d = (LinearLayout) view.findViewById(R.id.LinearLayout01);
        this.f2135e = (ImageView) view.findViewById(R.id.ImageView01);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f2135e.getLayoutParams();
        layoutParams.width = mainWordNoteActivity.f852c;
        layoutParams.height = mainWordNoteActivity.f852c;
        this.f2135e.setOnClickListener(this);
        this.f2136f = (TextView) view.findViewById(R.id.TextView01);
        this.f2137g = (TextView) view.findViewById(R.id.TextView02);
        this.f2138h = (ImageView) view.findViewById(R.id.ImageView02);
        ((RelativeLayout.LayoutParams) this.f2138h.getLayoutParams()).height = mainWordNoteActivity.f853d;
        this.f2138h.setVisibility(8);
        this.f2138h.setOnClickListener(this);
        this.f2139i = (ImageView) view.findViewById(R.id.ImageView0right);
    }

    @Override // com.android.p014a.AbstractC0207b
    /* JADX INFO: renamed from: b */
    protected void mo691b() {
        C0558ao c0558ao = (C0558ao) this.f544c;
        MainWordNoteActivity mainWordNoteActivity = (MainWordNoteActivity) this.f542a.f532a;
        this.f2136f.setText(c0558ao.user_name);
        this.f2137g.setText(c0558ao.nb_title);
        switch (c0558ao.nb_type) {
            case 2:
                this.f2139i.setVisibility(4);
                this.f2138h.setVisibility(0);
                String str = String.valueOf(c0558ao.nb_url) + this.f543b;
                this.f2138h.setTag(str);
                this.f2138h.setImageResource(R.drawable.icon);
                new AsyncTaskC0527k(this, this.f542a.f532a, c0558ao.nb_url, 0, mainWordNoteActivity.f853d, 0, str).m740a();
                break;
            case 3:
                this.f2139i.setVisibility(0);
                this.f2138h.setVisibility(8);
                break;
            default:
                this.f2139i.setVisibility(4);
                this.f2138h.setVisibility(8);
                break;
        }
        String str2 = String.valueOf(c0558ao.user_avatar) + this.f543b;
        this.f2135e.setTag(str2);
        this.f2135e.setImageResource(R.drawable.default_photo);
        new AsyncTaskC0528l(this, this.f542a.f532a, c0558ao.user_avatar, mainWordNoteActivity.f852c, mainWordNoteActivity.f852c, 0, str2).m740a();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C0558ao c0558ao = (C0558ao) this.f544c;
        ((MainWordNoteActivity) this.f542a.f532a).f855f = true;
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
