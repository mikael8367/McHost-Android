package com.google.android.gms.internal.measurement;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class df {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f17126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final uc f17127b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ka.h f17128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final la.g f17129d;

    public df(Uri uri, uc ucVar, ka.h hVar, la.g gVar) {
        this.f17126a = uri;
        this.f17127b = ucVar;
        this.f17128c = hVar;
        this.f17129d = gVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof df)) {
            return false;
        }
        df dfVar = (df) obj;
        if (!this.f17126a.equals(dfVar.f17126a) || !this.f17127b.equals(dfVar.f17127b) || !this.f17128c.equals(dfVar.f17128c) || !this.f17129d.equals(dfVar.f17129d)) {
            return false;
        }
        Object obj2 = c1.f17074c;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((((((((((((this.f17126a.hashCode() ^ 1000003) * 1000003) ^ this.f17127b.hashCode()) * 1000003) ^ this.f17128c.hashCode()) * 1000003) ^ this.f17129d.hashCode()) * 1000003) ^ c1.f17074c.hashCode()) * 1000003) ^ 1231) * 1000003) ^ 1237;
    }

    public final String toString() {
        String string = this.f17126a.toString();
        int length = string.length();
        String string2 = this.f17127b.toString();
        int length2 = string2.length();
        c1 c1Var = c1.f17074c;
        String strValueOf = String.valueOf(this.f17128c);
        String strValueOf2 = String.valueOf(this.f17129d);
        String string3 = c1Var.toString();
        int length3 = strValueOf.length();
        int length4 = strValueOf2.length();
        StringBuilder sb2 = new StringBuilder(length + 34 + length2 + 10 + length3 + 13 + length4 + 16 + string3.length() + 32 + String.valueOf(true).length() + 22);
        a4.a.u(sb2, "ProtoDataStoreConfig{uri=", string, ", schema=", string2);
        a4.a.u(sb2, ", handler=", strValueOf, ", migrations=", strValueOf2);
        return a4.a.j(sb2, ", variantConfig=", string3, ", useGeneratedExtensionRegistry=true, enableTracing=false}");
    }
}
