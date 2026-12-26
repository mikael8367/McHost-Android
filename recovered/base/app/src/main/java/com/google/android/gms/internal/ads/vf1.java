package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vf1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final pn1 f13887b = pn1.a(new byte[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f13888a;

    public final Iterable a(byte[] bArr) {
        List list;
        pn1 pn1Var = f13887b;
        HashMap map = this.f13888a;
        List list2 = (List) map.get(pn1Var);
        if (bArr.length >= 5) {
            int length = bArr.length;
            list = (List) map.get(new pn1(bArr, 5 > length ? length : 5));
        } else {
            list = null;
        }
        if (list2 == null && list == null) {
            return new ArrayList();
        }
        if (list2 == null) {
            return list;
        }
        return list == null ? list2 : new tf1(this, list, list2, 0);
    }
}
