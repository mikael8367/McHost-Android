package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.google.android.gms.internal.consent_sdk.d;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import d7.i;
import d7.r;
import ff.e;
import java.util.concurrent.Executor;
import n7.a;
import ze.f;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f5889a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter(HandleInvocationsFromAdViewer.KEY_EXTRAS);
        int iIntValue = Integer.valueOf(intent.getData().getQueryParameter(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY)).intValue();
        int i4 = intent.getExtras().getInt("attemptNumber");
        r.b(context);
        f fVarA = i.a();
        fVarA.x(queryParameter);
        fVarA.f37298d = a.b(iIntValue);
        if (queryParameter2 != null) {
            fVarA.f37297c = Base64.decode(queryParameter2, 0);
        }
        d dVar = r.a().f19477d;
        ((Executor) dVar.f15911e).execute(new j7.d(dVar, fVarA.b(), i4, new e(1)));
    }
}
