package com.ghosun.dict.activity;

import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;

/* JADX INFO: renamed from: com.ghosun.dict.activity.cf */
/* JADX INFO: loaded from: classes.dex */
class ActionModeCallbackC0303cf implements ActionMode.Callback {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ WordCardExam1Activity f1670a;

    ActionModeCallbackC0303cf(WordCardExam1Activity wordCardExam1Activity) {
        this.f1670a = wordCardExam1Activity;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        return false;
    }

    @Override // android.view.ActionMode.Callback
    public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        return false;
    }

    @Override // android.view.ActionMode.Callback
    public void onDestroyActionMode(ActionMode actionMode) {
    }

    @Override // android.view.ActionMode.Callback
    public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        return false;
    }
}
