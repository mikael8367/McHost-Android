package com.google.android.gms.internal.ads;

import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zx0 implements w3.t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final zx0 f15826a = new zx0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final yx0 f15827b;

    static {
        yx0 yx0VarC = yx0.C();
        kotlin.jvm.internal.m.e(yx0VarC, "getDefaultInstance(...)");
        f15827b = yx0VarC;
    }

    @Override // w3.t0
    public final /* synthetic */ Object getDefaultValue() {
        return f15827b;
    }

    @Override // w3.t0
    public final Object readFrom(InputStream inputStream, ag.c cVar) {
        try {
            return yx0.B((FileInputStream) inputStream);
        } catch (Exception unused) {
            return f15827b;
        }
    }

    @Override // w3.t0
    public final /* synthetic */ Object writeTo(Object obj, OutputStream outputStream, ag.c cVar) {
        ((yx0) obj).c(outputStream);
        return vf.r.f34459a;
    }
}
