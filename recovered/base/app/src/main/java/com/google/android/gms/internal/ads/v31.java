package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v31 implements q31 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f13784a = new ArrayList();

    @Override // com.google.android.gms.internal.ads.q31
    public final synchronized void c(HashMap map, Context context, View view) {
        ArrayList arrayList = this.f13784a;
        map.put("vst", new ArrayList(arrayList));
        arrayList.clear();
    }

    @Override // com.google.android.gms.internal.ads.q31
    public final void a(HashMap map) {
    }

    @Override // com.google.android.gms.internal.ads.q31
    public final void b(HashMap map) {
    }
}
