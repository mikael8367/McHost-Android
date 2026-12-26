package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class kr1 extends yk1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9912b;

    public kr1() {
        this.f9912b = 1;
    }

    public static kr1 a(IOException iOException, int i4) {
        int i10;
        String message = iOException.getMessage();
        if (iOException instanceof SocketTimeoutException) {
            i10 = 2002;
        } else if (iOException instanceof InterruptedIOException) {
            i10 = 1004;
        } else {
            i10 = (message == null || !r41.i(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        }
        return i10 == 2007 ? new zq1("Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted", iOException, 2007, 1) : new kr1(iOException, i10, i4);
    }

    public kr1(IOException iOException, int i4, int i10) {
        super(i4 == 2000 ? i10 != 1 ? 2000 : 2001 : i4, iOException);
        this.f9912b = i10;
    }

    public kr1(String str, int i4, int i10) {
        super(str, i4 == 2000 ? i10 != 1 ? 2000 : 2001 : i4);
        this.f9912b = i10;
    }

    public kr1(String str, IOException iOException, int i4, int i10) {
        super(str, iOException, i4 == 2000 ? i10 != 1 ? 2000 : 2001 : i4);
        this.f9912b = i10;
    }
}
