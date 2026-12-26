package com.google.android.gms.internal.measurement;

import android.os.Process;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rd implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17608b;

    public /* synthetic */ rd(Object obj, int i4) {
        this.f17607a = i4;
        this.f17608b = obj;
    }

    @Override // java.lang.Runnable
    public final /* synthetic */ void run() {
        switch (this.f17607a) {
            case 0:
                throw new RuntimeException(((ExecutionException) this.f17608b).getCause());
            case 1:
                try {
                    pa.m0.b((ListenableFuture) this.f17608b);
                    return;
                } catch (ExecutionException e10) {
                    fb.g().post(new rd(e10, 0));
                    return;
                }
            case 2:
                try {
                    pa.m0.b((pa.h0) this.f17608b);
                    return;
                } catch (Exception e11) {
                    Log.w("PhFlagUpdateRegistry", "Failed to register flag update listener which may lead to stale flags.", e11);
                    return;
                }
            case 3:
                if (((Boolean) ((wd) this.f17608b).f17760c.get()).booleanValue()) {
                    Log.i("PhenotypeProcessReaper", "Killing process to refresh experiment configuration");
                    Process.killProcess(Process.myPid());
                    System.exit(0);
                    return;
                }
                return;
            default:
                try {
                    pa.m0.b((pa.i0) this.f17608b);
                    return;
                } catch (Exception e12) {
                    if (Log.isLoggable("StorageInfoHandler", 3)) {
                        Log.d("StorageInfoHandler", "Failed to get storage info from GMS", e12);
                        return;
                    }
                    return;
                }
        }
    }
}
