package com.google.android.gms.internal.measurement;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class je extends xe {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f17366c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f17367b;

    public je(InputStream inputStream, ArrayList arrayList) {
        super(inputStream, 0);
        this.f17367b = arrayList;
    }

    @Override // com.google.android.gms.internal.measurement.xe, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ArrayList arrayList = this.f17367b;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            if (obj != null) {
                throw new ClassCastException();
            }
            try {
                throw null;
            } catch (Throwable unused) {
            }
        }
        super.close();
    }

    @Override // com.google.android.gms.internal.measurement.xe, java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i4 = ((FilterInputStream) this).in.read();
        if (i4 != -1) {
            Iterator it = this.f17367b.iterator();
            if (it.hasNext()) {
                throw s.f0.l(it);
            }
        }
        return i4;
    }

    @Override // com.google.android.gms.internal.measurement.xe, java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        int i4 = ((FilterInputStream) this).in.read(bArr);
        if (i4 != -1) {
            Iterator it = this.f17367b.iterator();
            if (it.hasNext()) {
                throw s.f0.l(it);
            }
        }
        return i4;
    }

    @Override // com.google.android.gms.internal.measurement.xe, java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i4, int i10) throws IOException {
        int i11 = ((FilterInputStream) this).in.read(bArr, i4, i10);
        if (i11 != -1) {
            Iterator it = this.f17367b.iterator();
            if (it.hasNext()) {
                throw s.f0.l(it);
            }
        }
        return i11;
    }
}
