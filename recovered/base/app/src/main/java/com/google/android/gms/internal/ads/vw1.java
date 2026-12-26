package com.google.android.gms.internal.ads;

import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vw1 implements Function {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ vw1 f13996b = new vw1(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ vw1 f13997c = new vw1(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13998a;

    public /* synthetic */ vw1(int i4) {
        this.f13998a = i4;
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        switch (this.f13998a) {
            case 0:
                break;
        }
        return new Integer(Integer.bitCount(((Integer) obj).intValue()));
    }
}
