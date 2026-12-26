package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class at {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ia.i f18233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ia.i f18234b;

    public at(ia.i iVar, ia.i iVar2) {
        this.f18233a = iVar;
        this.f18234b = iVar2;
    }

    public final as a(Activity activity, TaskCompletionSource taskCompletionSource, ia.c cVar) {
        Object objA = this.f18233a.a();
        objA.getClass();
        k kVar = (k) this.f18234b.a();
        kVar.getClass();
        activity.getClass();
        cVar.getClass();
        return new as((Context) objA, kVar, activity, taskCompletionSource, cVar);
    }
}
