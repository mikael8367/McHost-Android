package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.ads.ur;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zf implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17875a;

    public /* synthetic */ zf(int i4) {
        this.f17875a = i4;
    }

    @Override // java.util.function.Consumer
    public final /* synthetic */ void accept(Object obj) {
        switch (this.f17875a) {
            case 0:
                if (obj != null) {
                    throw new ClassCastException();
                }
                ur urVar = ag.C;
                throw null;
            default:
                throw s.f0.k(obj);
        }
    }
}
