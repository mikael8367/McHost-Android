package com.google.android.gms.identitycredentials;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import cf.g1;
import com.google.android.gms.common.internal.ReflectedParcelable;
import h9.g;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.m;
import x8.a;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class GetCredentialRequest extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<GetCredentialRequest> CREATOR = new g(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f6065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f6066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f6067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ResultReceiver f6068d;

    public GetCredentialRequest(ArrayList credentialOptions, Bundle data, String str, ResultReceiver resultReceiver) {
        m.f(credentialOptions, "credentialOptions");
        m.f(data, "data");
        m.f(resultReceiver, "resultReceiver");
        this.f6065a = credentialOptions;
        this.f6066b = data;
        this.f6067c = str;
        this.f6068d = resultReceiver;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i4) {
        m.f(dest, "dest");
        int iK = g1.K(dest, 20293);
        g1.H(dest, 1, this.f6065a);
        g1.v(dest, 2, this.f6066b);
        g1.D(dest, 3, this.f6067c);
        g1.C(dest, 4, this.f6068d, i4);
        g1.L(dest, iK);
    }
}
