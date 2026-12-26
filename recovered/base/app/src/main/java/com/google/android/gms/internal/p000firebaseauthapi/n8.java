package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.android.gms.internal.ads.tf1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f16667b = d.a(new byte[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f16668a;

    public n8(HashMap map) {
        this.f16668a = map;
    }

    public final Iterable a(byte[] bArr) {
        List list;
        d dVar = f16667b;
        HashMap map = this.f16668a;
        List list2 = (List) map.get(dVar);
        if (bArr.length >= 5) {
            list = (List) map.get(new d(bArr, 5 > bArr.length ? bArr.length : 5));
        } else {
            list = null;
        }
        if (list2 == null && list == null) {
            return new ArrayList();
        }
        if (list2 == null) {
            return list;
        }
        return list == null ? list2 : new tf1(this, list, list2, 1);
    }
}
