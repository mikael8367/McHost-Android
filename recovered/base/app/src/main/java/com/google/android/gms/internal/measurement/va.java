package com.google.android.gms.internal.measurement;

import android.util.Pair;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class va extends com.google.android.gms.common.api.i {
    public static final /* synthetic */ int H = 0;

    static {
        Pair.create(new c1(11), Tasks.forResult(null));
    }

    public final Task d(String str) {
        com.google.android.gms.common.api.internal.m mVarD = com.google.android.gms.common.api.internal.m.d();
        mVarD.f6021d = new od(str, 2);
        return c(0, mVarD.c());
    }
}
