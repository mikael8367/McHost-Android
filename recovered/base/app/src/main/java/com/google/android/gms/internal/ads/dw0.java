package com.google.android.gms.internal.ads;

import android.os.AsyncTask;
import java.util.ArrayDeque;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class dw0 extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ju0 f7442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bc0 f7443b;

    public dw0(bc0 bc0Var) {
        this.f7443b = bc0Var;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        ju0 ju0Var = this.f7442a;
        if (ju0Var != null) {
            ju0Var.f9496d = null;
            dw0 dw0Var = (dw0) ((ArrayDeque) ju0Var.f9495c).poll();
            ju0Var.f9496d = dw0Var;
            if (dw0Var != null) {
                dw0Var.executeOnExecutor((ThreadPoolExecutor) ju0Var.f9494b, new Object[0]);
            }
        }
    }
}
