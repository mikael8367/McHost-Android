package com.google.android.recaptcha.internal;

import ag.f;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import ug.e0;
import ug.h0;
import ug.t;
import ug.t1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zzbx {
    public static final h0 zza(Task task) {
        final t tVarA = e0.a();
        task.addOnCompleteListener(zzbv.zza, new OnCompleteListener() { // from class: com.google.android.recaptcha.internal.zzbu
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task2) {
                f fVar = tVarA;
                Exception exception = task2.getException();
                if (exception != null) {
                    ((t) fVar).U(exception);
                } else if (task2.isCanceled()) {
                    ((t1) fVar).cancel(null);
                } else {
                    ((t) fVar).G(task2.getResult());
                }
            }
        });
        return new zzbw(tVarA);
    }
}
