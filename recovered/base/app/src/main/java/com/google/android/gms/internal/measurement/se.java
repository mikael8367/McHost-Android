package com.google.android.gms.internal.measurement;

import android.net.Uri;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class se implements cf {
    @Override // com.google.android.gms.internal.measurement.cf
    public final ve a(Uri uri) throws androidx.datastore.preferences.protobuf.l {
        File fileB = qg.b(uri);
        return new ve(new FileInputStream(fileB), fileB);
    }

    @Override // com.google.android.gms.internal.measurement.cf
    public final boolean b(Uri uri) {
        return qg.b(uri).exists();
    }

    @Override // com.google.android.gms.internal.measurement.cf
    public final File c(Uri uri) {
        return qg.b(uri);
    }

    @Override // com.google.android.gms.internal.measurement.cf
    public final OutputStream d(Uri uri) throws IOException {
        File fileB = qg.b(uri);
        cf.nh.e(fileB);
        return new we(new FileOutputStream(fileB), fileB);
    }

    @Override // com.google.android.gms.internal.measurement.cf
    public final void e(Uri uri) throws IOException {
        File fileB = qg.b(uri);
        if (fileB.isDirectory()) {
            throw new FileNotFoundException(String.format("%s is a directory", uri));
        }
        if (fileB.delete()) {
            return;
        }
        if (!fileB.exists()) {
            throw new FileNotFoundException(String.format("%s does not exist", uri));
        }
        throw new IOException(String.format("%s could not be deleted", uri));
    }

    @Override // com.google.android.gms.internal.measurement.cf
    public final void f(Uri uri, Uri uri2) throws IOException {
        File fileB = qg.b(uri);
        File fileB2 = qg.b(uri2);
        cf.nh.e(fileB2);
        if (!fileB.renameTo(fileB2)) {
            throw new IOException(String.format("%s could not be renamed to %s", uri, uri2));
        }
    }

    @Override // com.google.android.gms.internal.measurement.cf
    public final String zzc() {
        return "file";
    }
}
