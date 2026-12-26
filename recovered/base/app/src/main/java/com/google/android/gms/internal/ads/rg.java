package com.google.android.gms.internal.ads;

import android.content.Context;
import android.util.Base64;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rg extends bh {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final wy0 f12420i = new wy0(7);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Context f12421h;

    public rg(hg hgVar, zd zdVar, int i4, Context context) {
        super(hgVar, "1bSMI9gtrb/6DFih4hkOd9khQZ24/v9AA5GSj7Q51UAxl5p5xEQJQqApre3l/qe1", "sKQcJmt2Y5CCra93mMKp8imJbWnEO7kxeAvbY1EsgKo=", zdVar, i4, 29);
        this.f12421h = context;
    }

    @Override // com.google.android.gms.internal.ads.bh
    public final void a() {
        zd zdVar = this.f6569d;
        zdVar.c();
        ((ne) zdVar.f6964b).B("E");
        Context context = this.f12421h;
        AtomicReference atomicReferenceE = f12420i.e(context.getPackageName());
        if (atomicReferenceE.get() == null) {
            synchronized (atomicReferenceE) {
                try {
                    if (atomicReferenceE.get() == null) {
                        atomicReferenceE.set((String) this.f6570e.invoke(null, context));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        String str = (String) atomicReferenceE.get();
        zd zdVar2 = this.f6569d;
        synchronized (zdVar2) {
            String strEncodeToString = Base64.encodeToString(str.getBytes(), 11);
            zdVar2.c();
            ((ne) zdVar2.f6964b).B(strEncodeToString);
        }
    }
}
