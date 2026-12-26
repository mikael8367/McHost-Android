package com.google.android.gms.common.api.internal;

import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.tx0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends tx0 {
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i4 = message.what;
        if (i4 != 1) {
            if (i4 != 2) {
                Log.wtf("BasePendingResult", s.f0.m(i4, "Don't know how to handle message: ", new StringBuilder(String.valueOf(i4).length() + 34)), new Exception());
                return;
            } else {
                ((BasePendingResult) message.obj).q(Status.D);
                return;
            }
        }
        Pair pair = (Pair) message.obj;
        if (pair.first != null) {
            throw new ClassCastException();
        }
        com.google.android.gms.common.api.n nVar = (com.google.android.gms.common.api.n) pair.second;
        try {
            throw null;
        } catch (RuntimeException e10) {
            BasePendingResult.u(nVar);
            throw e10;
        }
    }
}
