package com.google.android.gms.internal.measurement;

import java.io.File;
import java.io.FileOutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class we extends ye implements te {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileOutputStream f17761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f17762b;

    public we(FileOutputStream fileOutputStream, File file) {
        super(fileOutputStream);
        this.f17761a = fileOutputStream;
        this.f17762b = file;
    }

    @Override // com.google.android.gms.internal.measurement.te
    public final File zza() {
        return this.f17762b;
    }
}
