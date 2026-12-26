package com.google.android.gms.internal.measurement;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zg extends ah {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17876b;

    @Override // com.google.android.gms.internal.measurement.ah
    public final String a() {
        return "com/google/android/libraries/phenotype/client/Phlogger".replace('/', '.');
    }

    @Override // com.google.android.gms.internal.measurement.ah
    public final String b() {
        return "logInternal";
    }

    @Override // com.google.android.gms.internal.measurement.ah
    public final int c() {
        return 44;
    }

    @Override // com.google.android.gms.internal.measurement.ah
    public final String d() {
        return "Phlogger.java".substring("Phlogger.java".lastIndexOf(File.separatorChar) + 1);
    }

    @Override // com.google.android.gms.internal.measurement.ah
    public final String e() {
        return "Phlogger.java";
    }

    public final boolean equals(Object obj) {
        return obj instanceof zg;
    }

    public final int hashCode() {
        int i4 = this.f17876b;
        if (i4 != 0) {
            return i4;
        }
        this.f17876b = -1391114360;
        return -1391114360;
    }
}
