package com.google.android.gms.internal.ads;

import android.os.Parcel;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vv extends uh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13993b;

    public vv(String str, int i4) {
        super("com.google.android.gms.ads.internal.reward.client.IRewardItem");
        this.f13992a = str;
        this.f13993b = i4;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vv)) {
            return false;
        }
        vv vvVar = (vv) obj;
        if (Objects.equals(this.f13992a, vvVar.f13992a)) {
            if (Integer.valueOf(this.f13993b).equals(Integer.valueOf(vvVar.f13993b))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 == 1) {
            parcel2.writeNoException();
            parcel2.writeString(this.f13992a);
            return true;
        }
        if (i4 != 2) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.f13993b);
        return true;
    }
}
