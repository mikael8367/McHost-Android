package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class tf1 implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13236c;

    public /* synthetic */ tf1(Object obj, List list, List list2, int i4) {
        this.f13234a = i4;
        this.f13235b = list;
        this.f13236c = list2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f13234a) {
            case 0:
                return new uf1(((List) this.f13235b).iterator(), ((List) this.f13236c).iterator(), 0);
            case 1:
                return new uf1(((List) this.f13235b).iterator(), ((List) this.f13236c).iterator(), 1);
            default:
                com.google.android.gms.common.api.internal.m mVar = (com.google.android.gms.common.api.internal.m) this.f13236c;
                String str = (String) this.f13235b;
                r8.i iVar = (r8.i) mVar.f6018a;
                iVar.getClass();
                return new ka.i(iVar, mVar, str);
        }
    }

    public String toString() {
        switch (this.f13234a) {
            case 2:
                ea.r rVar = new ea.r(", ", 2);
                StringBuilder sb2 = new StringBuilder();
                sb2.append('[');
                rVar.a(sb2, iterator());
                sb2.append(']');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public tf1(com.google.android.gms.common.api.internal.m mVar, String str) {
        this.f13234a = 2;
        this.f13236c = mVar;
        this.f13235b = str;
    }
}
