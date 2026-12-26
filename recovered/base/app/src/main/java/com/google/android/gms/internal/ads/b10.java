package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b10 implements q10 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ lj f6408b;

    public /* synthetic */ b10(lj ljVar, int i4) {
        this.f6407a = i4;
        this.f6408b = ljVar;
    }

    @Override // com.google.android.gms.internal.ads.q10
    public final void q(String str, int i4, String str2, boolean z2) {
        switch (this.f6407a) {
            case 0:
                this.f6408b.d();
                break;
            default:
                lj ljVar = this.f6408b;
                if (!z2) {
                    int length = String.valueOf(i4).length();
                    StringBuilder sb2 = new StringBuilder(length + 58 + String.valueOf(str).length() + 15 + String.valueOf(str2).length());
                    sb2.append("Image Web View failed to load. Error code: ");
                    sb2.append(i4);
                    sb2.append(", Description: ");
                    sb2.append(str);
                    ljVar.c(new mk0(1, l.c.n(sb2, ", Failing URL: ", str2)));
                } else {
                    ljVar.d();
                }
                break;
        }
    }
}
