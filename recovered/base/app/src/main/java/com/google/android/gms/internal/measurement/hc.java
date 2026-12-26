package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.ads.uo1;
import com.google.protobuf.CodedOutputStream;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hc implements me, t6.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f17281a;

    public /* synthetic */ hc(boolean z2) {
        this.f17281a = z2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.me
    public /* bridge */ /* synthetic */ Object a(le leVar) {
        ic icVarA;
        InputStream inputStreamD = b1.d(leVar);
        try {
            boolean z2 = this.f17281a;
            int i4 = CodedOutputStream.DEFAULT_BUFFER_SIZE;
            if (z2) {
                if (inputStreamD instanceof te) {
                    long length = ((te) inputStreamD).zza().length();
                    if (length == 0) {
                        i4 = 512;
                    } else if (length < 4096) {
                        i4 = (int) length;
                    }
                }
                icVarA = ic.a(uo1.n(inputStreamD, i4), true);
            } else {
                icVarA = ic.a(uo1.n(inputStreamD, CodedOutputStream.DEFAULT_BUFFER_SIZE), false);
            }
            v6.a.e(inputStreamD, null);
            return icVarA;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(inputStreamD, th2);
                throw th3;
            }
        }
    }

    @Override // t6.h
    public boolean b() {
        return this.f17281a;
    }

    @Override // t6.h
    public boolean c(q6.g gVar) {
        return this.f17281a;
    }
}
