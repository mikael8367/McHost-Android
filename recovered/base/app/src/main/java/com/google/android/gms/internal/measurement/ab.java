package com.google.android.gms.internal.measurement;

import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ab extends pa.r {
    public Task D;

    @Override // pa.r
    public final void d() {
        this.D = null;
    }

    @Override // pa.r
    public final String l() {
        Task task = this.D;
        return task == null ? "" : task.toString();
    }
}
