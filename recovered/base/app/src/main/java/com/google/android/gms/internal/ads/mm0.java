package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mm0 implements go0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f10645b;

    public /* synthetic */ mm0(int i4, ArrayList arrayList) {
        this.f10644a = i4;
        this.f10645b = arrayList;
    }

    @Override // com.google.android.gms.internal.ads.go0
    public final void zza(Object obj) {
        switch (this.f10644a) {
            case 0:
                ((Bundle) obj).putStringArrayList("ad_types", this.f10645b);
                break;
            default:
                Bundle bundle = (Bundle) obj;
                ArrayList arrayList = this.f10645b;
                if (arrayList != null) {
                    bundle.putStringArrayList("android_permissions", new ArrayList<>(arrayList));
                }
                break;
        }
    }
}
