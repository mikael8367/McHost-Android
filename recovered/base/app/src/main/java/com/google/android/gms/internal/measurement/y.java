package com.google.android.gms.internal.measurement;

import java.util.Calendar;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y extends androidx.datastore.preferences.protobuf.j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f17809c;

    public y(ph phVar, int i4, x xVar) {
        super(phVar, i4);
        this.f17809c = xVar;
        StringBuilder sb2 = new StringBuilder("%");
        phVar.d(sb2);
        sb2.append(true != phVar.c() ? 't' : 'T');
        sb2.append(xVar.f17778a);
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final void z(b4.t tVar, Object obj) {
        ph phVar = (ph) this.f1318b;
        StringBuilder sb2 = (StringBuilder) tVar.f1990g;
        boolean z2 = obj instanceof Date;
        x xVar = this.f17809c;
        if (z2 || (obj instanceof Calendar) || (obj instanceof Long)) {
            StringBuilder sb3 = new StringBuilder("%");
            phVar.d(sb3);
            sb3.append(true != phVar.c() ? 't' : 'T');
            sb3.append(xVar.f17778a);
            sb2.append(String.format(rh.f17620a, sb3.toString(), obj));
            return;
        }
        char c10 = xVar.f17778a;
        StringBuilder sb4 = new StringBuilder(String.valueOf(c10).length() + 2);
        sb4.append("%t");
        sb4.append(c10);
        b4.t.h(sb2, obj, sb4.toString());
    }
}
