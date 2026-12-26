package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z extends androidx.datastore.preferences.protobuf.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Map f17838d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final oh f17839c;

    static {
        EnumMap enumMap = new EnumMap(oh.class);
        for (oh ohVar : oh.values()) {
            z[] zVarArr = new z[10];
            for (int i4 = 0; i4 < 10; i4++) {
                zVarArr[i4] = new z(i4, ohVar, ph.f17557e);
            }
            enumMap.put(ohVar, zVarArr);
        }
        f17838d = Collections.unmodifiableMap(enumMap);
    }

    public z(int i4, oh ohVar, ph phVar) {
        super(phVar, i4);
        za.b(ohVar, "format char");
        this.f17839c = ohVar;
        if (phVar.a()) {
            return;
        }
        int i10 = ohVar.f17529a;
        i10 = phVar.c() ? i10 & 65503 : i10;
        StringBuilder sb2 = new StringBuilder("%");
        phVar.d(sb2);
        sb2.append((char) i10);
    }

    @Override // androidx.datastore.preferences.protobuf.j
    public final void z(b4.t tVar, Object obj) {
        tVar.e(obj, this.f17839c, (ph) this.f1318b);
    }
}
