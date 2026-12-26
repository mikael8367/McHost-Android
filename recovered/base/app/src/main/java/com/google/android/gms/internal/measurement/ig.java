package com.google.android.gms.internal.measurement;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17339b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ig f17340c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f17341d = new HashMap(0);

    public ig(int i4, int i10) {
        if (i4 > i10) {
            throw new IllegalArgumentException();
        }
        this.f17338a = i4;
        this.f17339b = i10;
        this.f17340c = null;
    }

    public final String toString() {
        int iIdentityHashCode = System.identityHashCode(this);
        return s.f0.m(iIdentityHashCode, "Node", new StringBuilder(String.valueOf(iIdentityHashCode).length() + 4));
    }
}
