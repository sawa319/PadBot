package com.goat.app;

import O0.AbstractC0000a;
import O0.IlIlIl;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: C:\Users\ADMIN\Pictures\goat-v3.0.12 - Copy\classes.dex */
public final class DailyScheduleBootReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action;
        AbstractC0000a.OO0(context, "context");
        if (intent == null || (action = intent.getAction()) == null || !IlIlIl.lI.contains(action)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        AbstractC0000a.O0O(applicationContext, "getApplicationContext(...)");
        IlIlIl.Il.IIl(applicationContext, System.currentTimeMillis(), true);
    }
}
