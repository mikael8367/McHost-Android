package com.google.android.gms.internal.ads;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class et1 implements Iterator, Closeable {
    public static final bc C = new bc("eof ", 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public wb f7713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public mz f7714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public yb f7715c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f7716d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f7717e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f7718f = new ArrayList();

    static {
        ft1.e(et1.class);
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public final yb next() {
        yb ybVarA;
        yb ybVar = this.f7715c;
        if (ybVar != null && ybVar != C) {
            this.f7715c = null;
            return ybVar;
        }
        mz mzVar = this.f7714b;
        if (mzVar == null || this.f7716d >= this.f7717e) {
            this.f7715c = C;
            throw new NoSuchElementException();
        }
        try {
            synchronized (mzVar) {
                this.f7714b.f10724a.position((int) this.f7716d);
                ybVarA = ((vb) this.f7713a).a(this.f7714b, this);
                this.f7716d = this.f7714b.I();
            }
            return ybVarA;
        } catch (EOFException unused) {
            throw new NoSuchElementException();
        } catch (IOException unused2) {
            throw new NoSuchElementException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        yb ybVar = this.f7715c;
        bc bcVar = C;
        if (ybVar == bcVar) {
            return false;
        }
        if (ybVar != null) {
            return true;
        }
        try {
            this.f7715c = next();
            return true;
        } catch (NoSuchElementException unused) {
            this.f7715c = bcVar;
            return false;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("[");
        int i4 = 0;
        while (true) {
            ArrayList arrayList = this.f7718f;
            if (i4 >= arrayList.size()) {
                sb2.append("]");
                return sb2.toString();
            }
            if (i4 > 0) {
                sb2.append(";");
            }
            sb2.append(((yb) arrayList.get(i4)).toString());
            i4++;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
