package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l41 extends uh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n6.d f10035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m41 f10036b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l41(m41 m41Var, n6.d dVar) {
        super("com.google.android.play.core.lmd.protocol.ILmdOverlayServiceListener");
        this.f10036b = m41Var;
        this.f10035a = dVar;
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        uj0 uj0Var;
        if (i4 != 1) {
            if (i4 != 2) {
                return false;
            }
            vh.a(parcel);
            parcel.readInt();
            vh.f(parcel);
            return true;
        }
        Bundle bundle = (Bundle) vh.b(parcel, Bundle.CREATOR);
        vh.f(parcel);
        int i10 = bundle.getInt("statusCode", 8150);
        String string = bundle.getString("sessionToken");
        int i11 = bundle.getInt("uiMode", 0);
        byte b10 = (byte) (((byte) (0 | 1)) | 1);
        if (string == null) {
            string = null;
        }
        byte b11 = (byte) (b10 | 2);
        Boolean boolValueOf = bundle.containsKey("userInteracted") ? Boolean.valueOf(bundle.getBoolean("userInteracted")) : null;
        if (b11 != 3) {
            StringBuilder sb2 = new StringBuilder();
            if ((b11 & 1) == 0) {
                sb2.append(" statusCode");
            }
            if ((b11 & 2) == 0) {
                sb2.append(" uiMode");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
        }
        this.f10035a.r(new i41(i10, string, i11, boolValueOf));
        if (i10 == 8157 && (uj0Var = this.f10036b.f10466a) != null) {
            m41.f10464c.a("unbind LMD display overlay service", new Object[0]);
            uj0Var.f(new wr0(uj0Var, 12));
        }
        return true;
    }
}
