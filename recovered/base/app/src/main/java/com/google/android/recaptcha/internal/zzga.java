package com.google.android.recaptcha.internal;

import java.lang.reflect.Method;
import kotlin.jvm.internal.m;
import wf.l;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zzga extends zzfx {
    private final zzfz zza;
    private final String zzb;

    public zzga(zzfz zzfzVar, String str, Object obj) {
        super(obj);
        this.zza = zzfzVar;
        this.zzb = str;
    }

    @Override // com.google.android.recaptcha.internal.zzfx
    public final boolean zza(Object obj, Method method, Object[] objArr) {
        if (!m.a(method.getName(), this.zzb)) {
            return false;
        }
        this.zza.zzb(objArr != null ? l.r(objArr) : t.f35060a);
        return true;
    }
}
