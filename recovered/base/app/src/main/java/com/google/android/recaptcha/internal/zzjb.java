package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;
import vf.g;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zzjb {
    public static final Map zza() {
        LinkedHashMap linkedHashMapR0 = z.r0(new g(-4, zzba.zzo), new g(-12, zzba.zzp), new g(-6, zzba.zzk), new g(-11, zzba.zzm), new g(-13, zzba.zzq), new g(-14, zzba.zzr), new g(-2, zzba.zzl), new g(-7, zzba.zzs), new g(-5, zzba.zzt), new g(-9, zzba.zzu), new g(-8, zzba.zzE), new g(-15, zzba.zzn), new g(-1, zzba.zzv), new g(-3, zzba.zzx), new g(-10, zzba.zzy));
        int i4 = Build.VERSION.SDK_INT;
        linkedHashMapR0.put(-16, zzba.zzw);
        if (i4 >= 27) {
            linkedHashMapR0.put(1, zzba.zzA);
            linkedHashMapR0.put(2, zzba.zzB);
            linkedHashMapR0.put(0, zzba.zzC);
            linkedHashMapR0.put(3, zzba.zzD);
        }
        if (i4 >= 29) {
            linkedHashMapR0.put(4, zzba.zzz);
        }
        return linkedHashMapR0;
    }
}
