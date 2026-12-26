package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b60 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e61 f6483a = new e61();

    static {
        s61 s61Var = v61.f13811b;
        new b60(r71.f12346e);
        String str = zr0.f15760a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public b60(r71 r71Var) {
        s61 s61Var = v61.f13811b;
        Object[] array = (r71Var == null ? s80.i(r71Var.listIterator(0)) : r71Var).toArray();
        int length = array.length;
        r41.o(array, length);
        Arrays.sort(array, f6483a);
        v61.p(array, length);
    }
}
