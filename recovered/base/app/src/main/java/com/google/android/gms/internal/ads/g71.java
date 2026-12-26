package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g71 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g71 f8209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ g71[] f8210b;

    static {
        g71 g71Var = new g71("INSTANCE", 0);
        f8209a = g71Var;
        f8210b = new g71[]{g71Var};
    }

    public static g71[] values() {
        return (g71[]) f8210b.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        iz.P("no calls to next() since the last call to remove()", false);
    }
}
