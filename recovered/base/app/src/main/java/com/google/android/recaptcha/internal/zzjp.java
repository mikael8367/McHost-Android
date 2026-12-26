package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class zzjp extends zzjk {
    final /* synthetic */ Iterable zza;
    final /* synthetic */ int zzb;

    public zzjp(Iterable iterable, int i4) {
        this.zza = iterable;
        this.zzb = i4;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        Iterable iterable = this.zza;
        if (iterable instanceof List) {
            List list = (List) iterable;
            return list.subList(Math.min(list.size(), this.zzb), list.size()).iterator();
        }
        int i4 = this.zzb;
        Iterator it = iterable.iterator();
        it.getClass();
        zzjf.zzb(i4 >= 0, "numberToAdvance must be nonnegative");
        for (int i10 = 0; i10 < i4 && it.hasNext(); i10++) {
            it.next();
        }
        return new zzjo(this, it);
    }
}
