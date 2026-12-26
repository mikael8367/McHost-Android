package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class zd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f17864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f17865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r0 f17866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f17868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f17869f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f17870g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f17871h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f17872i;
    public final boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final jc f17873k;

    public zd(boolean z2, la.g enabledBackings, r0 secret, String dirPath, String gmsCoreDirPath, la.g includeStaticConfigPackages, la.g excludeStaticConfigPackages, boolean z8, boolean z10, boolean z11, jc clientFlags) {
        kotlin.jvm.internal.m.f(enabledBackings, "enabledBackings");
        kotlin.jvm.internal.m.f(secret, "secret");
        kotlin.jvm.internal.m.f(dirPath, "dirPath");
        kotlin.jvm.internal.m.f(gmsCoreDirPath, "gmsCoreDirPath");
        kotlin.jvm.internal.m.f(includeStaticConfigPackages, "includeStaticConfigPackages");
        kotlin.jvm.internal.m.f(excludeStaticConfigPackages, "excludeStaticConfigPackages");
        kotlin.jvm.internal.m.f(clientFlags, "clientFlags");
        this.f17864a = z2;
        this.f17865b = enabledBackings;
        this.f17866c = secret;
        this.f17867d = dirPath;
        this.f17868e = gmsCoreDirPath;
        this.f17869f = includeStaticConfigPackages;
        this.f17870g = excludeStaticConfigPackages;
        this.f17871h = z8;
        this.f17872i = z10;
        this.j = z11;
        this.f17873k = clientFlags;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zd)) {
            return false;
        }
        zd zdVar = (zd) obj;
        return this.f17864a == zdVar.f17864a && kotlin.jvm.internal.m.a(this.f17865b, zdVar.f17865b) && kotlin.jvm.internal.m.a(this.f17866c, zdVar.f17866c) && kotlin.jvm.internal.m.a(this.f17867d, zdVar.f17867d) && kotlin.jvm.internal.m.a(this.f17868e, zdVar.f17868e) && kotlin.jvm.internal.m.a(this.f17869f, zdVar.f17869f) && kotlin.jvm.internal.m.a(this.f17870g, zdVar.f17870g) && this.f17871h == zdVar.f17871h && this.f17872i == zdVar.f17872i && this.j == zdVar.j && kotlin.jvm.internal.m.a(this.f17873k, zdVar.f17873k);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.f17864a), this.f17865b, this.f17866c, this.f17867d, this.f17868e, this.f17869f, this.f17870g, Boolean.valueOf(this.f17871h), Boolean.valueOf(this.f17872i), Boolean.valueOf(this.j));
    }

    public final String toString() {
        boolean z2 = this.f17864a;
        int length = String.valueOf(z2).length();
        List list = this.f17865b;
        int length2 = String.valueOf(list).length();
        r0 r0Var = this.f17866c;
        int length3 = String.valueOf(r0Var).length();
        String str = this.f17867d;
        int length4 = String.valueOf(str).length();
        String str2 = this.f17868e;
        int length5 = String.valueOf(str2).length();
        List list2 = this.f17869f;
        int length6 = String.valueOf(list2).length();
        List list3 = this.f17870g;
        int length7 = String.valueOf(list3).length();
        boolean z8 = this.f17871h;
        int length8 = String.valueOf(z8).length();
        boolean z10 = this.f17872i;
        int length9 = String.valueOf(z10).length();
        boolean z11 = this.j;
        int length10 = String.valueOf(z11).length();
        jc jcVar = this.f17873k;
        StringBuilder sb2 = new StringBuilder(length + 59 + length2 + 9 + length3 + 10 + length4 + 17 + length5 + 30 + length6 + 30 + length7 + 24 + length8 + 26 + length9 + 20 + length10 + 14 + String.valueOf(jcVar).length() + 1);
        sb2.append("SharedStorageInfo(shouldUseSharedStorage=");
        sb2.append(z2);
        sb2.append(", enabledBackings=");
        sb2.append(list);
        sb2.append(", secret=");
        sb2.append(r0Var);
        sb2.append(", dirPath=");
        sb2.append(str);
        sb2.append(", gmsCoreDirPath=");
        sb2.append(str2);
        sb2.append(", includeStaticConfigPackages=");
        sb2.append(list2);
        sb2.append(", excludeStaticConfigPackages=");
        sb2.append(list3);
        sb2.append(", hasStorageInfoFromGms=");
        sb2.append(z8);
        sb2.append(", allowEmptySnapshotToken=");
        sb2.append(z10);
        sb2.append(", enableCommitV2Api=");
        sb2.append(z11);
        sb2.append(", clientFlags=");
        sb2.append(jcVar);
        sb2.append(")");
        return sb2.toString();
    }
}
