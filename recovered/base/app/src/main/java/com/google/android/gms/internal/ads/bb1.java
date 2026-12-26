package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class bb1 extends fa1 {
    public ListenableFuture D;
    public ScheduledFuture E;

    @Override // com.google.android.gms.internal.ads.g91
    public final void g() {
        o(this.D);
        ScheduledFuture scheduledFuture = this.E;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.D = null;
        this.E = null;
    }

    @Override // com.google.android.gms.internal.ads.g91
    public final String h() {
        ListenableFuture listenableFuture = this.D;
        ScheduledFuture scheduledFuture = this.E;
        if (listenableFuture == null) {
            return null;
        }
        String string = listenableFuture.toString();
        String strJ = a4.a.j(new StringBuilder(string.length() + 14), "inputFuture=[", string, "]");
        if (scheduledFuture == null) {
            return strJ;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return strJ;
        }
        int length = strJ.length();
        StringBuilder sb2 = new StringBuilder(String.valueOf(delay).length() + length + 19 + 4);
        sb2.append(strJ);
        sb2.append(", remaining delay=[");
        sb2.append(delay);
        sb2.append(" ms]");
        return sb2.toString();
    }
}
