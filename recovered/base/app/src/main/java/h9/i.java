package h9;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends x8.a {
    public static final Parcelable.Creator<i> CREATOR = new g(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f23237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f23238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f23239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f23240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f23241f;

    public i(String type, Bundle credentialRetrievalData, Bundle candidateQueryData, String requestMatcher, String requestType, String protocolType) {
        kotlin.jvm.internal.m.f(type, "type");
        kotlin.jvm.internal.m.f(credentialRetrievalData, "credentialRetrievalData");
        kotlin.jvm.internal.m.f(candidateQueryData, "candidateQueryData");
        kotlin.jvm.internal.m.f(requestMatcher, "requestMatcher");
        kotlin.jvm.internal.m.f(requestType, "requestType");
        kotlin.jvm.internal.m.f(protocolType, "protocolType");
        this.f23236a = type;
        this.f23237b = credentialRetrievalData;
        this.f23238c = candidateQueryData;
        this.f23239d = requestMatcher;
        this.f23240e = requestType;
        this.f23241f = protocolType;
        boolean z2 = (sg.k.s0(requestType) || sg.k.s0(protocolType)) ? false : true;
        boolean z8 = !sg.k.s0(type) && requestType.length() == 0 && protocolType.length() == 0;
        if (z2 || z8) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(protocolType).length() + String.valueOf(type).length() + 31 + String.valueOf(requestType).length() + 19 + 69);
        a4.a.u(sb2, "Either type: ", type, ", or requestType: ", requestType);
        throw new IllegalArgumentException(a4.a.j(sb2, " and protocolType: ", protocolType, " must be specified, but at least one contains an invalid blank value."));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i4) {
        kotlin.jvm.internal.m.f(dest, "dest");
        int iK = g1.K(dest, 20293);
        g1.D(dest, 1, this.f23236a);
        g1.v(dest, 2, this.f23237b);
        g1.v(dest, 3, this.f23238c);
        g1.D(dest, 4, this.f23239d);
        g1.D(dest, 5, this.f23240e);
        g1.D(dest, 6, this.f23241f);
        g1.L(dest, iK);
    }
}
