package com.google.android.gms.internal.measurement;

import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ve extends xe implements te {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f17730b;

    public ve(FileInputStream fileInputStream, File file) {
        super(fileInputStream, 0);
        this.f17730b = file;
    }

    @Override // com.google.android.gms.internal.measurement.te
    public final File zza() {
        return this.f17730b;
    }
}
