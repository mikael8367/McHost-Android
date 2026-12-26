package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mb {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f10532c = nb.f10833a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f10533a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10534b = false;

    public final synchronized void a(long j, String str) {
        if (this.f10534b) {
            throw new IllegalStateException("Marker added to finished log");
        }
        this.f10533a.add(new lb(str, j, SystemClock.elapsedRealtime()));
    }

    public final synchronized void b(String str) {
        long j;
        this.f10534b = true;
        ArrayList arrayList = this.f10533a;
        int i4 = 0;
        if (arrayList.size() == 0) {
            j = 0;
        } else {
            j = ((lb) arrayList.get(arrayList.size() - 1)).f10085c - ((lb) arrayList.get(0)).f10085c;
        }
        if (j > 0) {
            long j10 = ((lb) arrayList.get(0)).f10085c;
            nb.b("(%-4d ms) %s", Long.valueOf(j), str);
            int size = arrayList.size();
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                lb lbVar = (lb) obj;
                long j11 = lbVar.f10085c;
                nb.b("(+%-4d) [%2d] %s", Long.valueOf(j11 - j10), Long.valueOf(lbVar.f10084b), lbVar.f10083a);
                j10 = j11;
            }
        }
    }

    public final void finalize() {
        if (this.f10534b) {
            return;
        }
        b("Request on the loose");
        nb.c("Marker log finalized without finish() - uncaught exit point for request", new Object[0]);
    }
}
