package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wo0 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14268a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a8.g f14269b;

    public /* synthetic */ wo0(int i4, a8.g gVar) {
        this.f14268a = i4;
        this.f14269b = gVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public Integer a() {
        Bundle bundle = ((qv) this.f14269b.f296c).f12171a.getBundle(HandleInvocationsFromAdViewer.KEY_EXTRAS);
        int i4 = -1;
        if (bundle != null && !bundle.isEmpty()) {
            String string = bundle.getString("query_info_type", "");
            switch (string.hashCode()) {
                case 1743582862:
                    if (string.equals("requester_type_0")) {
                        i4 = 0;
                    }
                    break;
                case 1743582863:
                    if (string.equals("requester_type_1")) {
                        i4 = 1;
                    }
                    break;
                case 1743582864:
                    if (string.equals("requester_type_2")) {
                        i4 = 2;
                    }
                    break;
                case 1743582865:
                    if (string.equals("requester_type_3")) {
                        i4 = 3;
                    }
                    break;
                case 1743582866:
                    if (string.equals("requester_type_4")) {
                        i4 = 4;
                    }
                    break;
                case 1743582867:
                    if (string.equals("requester_type_5")) {
                        i4 = 5;
                    }
                    break;
                case 1743582868:
                    if (string.equals("requester_type_6")) {
                        i4 = 6;
                    }
                    break;
                case 1743582869:
                    if (string.equals("requester_type_7")) {
                        i4 = 7;
                    }
                    break;
                case 1743582870:
                    if (string.equals("requester_type_8")) {
                        i4 = 8;
                    }
                    break;
            }
        }
        return Integer.valueOf(i4);
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f14268a) {
            case 0:
                String str = ((qv) this.f14269b.f296c).f12174d;
                nn1.c(str);
                return str;
            case 1:
                return Integer.valueOf(this.f14269b.f295b);
            case 2:
                return Boolean.valueOf(((qv) this.f14269b.f296c).H);
            case 3:
                return Boolean.valueOf(((qv) this.f14269b.f296c).G);
            case 4:
                String str2 = ((qv) this.f14269b.f296c).D;
                nn1.c(str2);
                return str2;
            default:
                return a();
        }
    }
}
