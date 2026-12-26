package com.google.android.play.core.integrity;

import com.google.android.gms.common.api.Status;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class StandardIntegrityException extends com.google.android.gms.common.api.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Throwable f18188a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StandardIntegrityException(int i4, Throwable th2) {
        super(new Status(i4, "Standard Integrity API error (" + i4 + "): " + com.google.android.play.core.integrity.model.b.a(i4) + ".", null, null));
        Locale locale = Locale.ROOT;
        if (i4 == 0) {
            throw new IllegalArgumentException("ErrorCode should not be 0.");
        }
        this.f18188a = th2;
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        return this.f18188a;
    }

    public int getErrorCode() {
        return super.getStatusCode();
    }
}
