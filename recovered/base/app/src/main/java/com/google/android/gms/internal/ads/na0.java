package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class na0 implements s50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f10825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f10826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f10827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mt1 f10828d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final mb0 f10829e;

    public na0(Map map, Map map2, Map map3, mt1 mt1Var, mb0 mb0Var) {
        this.f10825a = map;
        this.f10826b = map2;
        this.f10827c = map3;
        this.f10828d = mt1Var;
        this.f10829e = mb0Var;
    }

    @Override // com.google.android.gms.internal.ads.s50
    public final vi0 a(int i4, String str) {
        vi0 vi0VarA;
        vi0 vi0Var = (vi0) this.f10825a.get(str);
        if (vi0Var != null) {
            return vi0Var;
        }
        if (i4 != 1) {
            if (i4 != 4) {
                return null;
            }
            zj0 zj0Var = (zj0) this.f10827c.get(str);
            if (zj0Var != null) {
                return new wi0(zj0Var, k6.f9701g);
            }
            vi0VarA = (vi0) this.f10826b.get(str);
            if (vi0VarA == null) {
                return null;
            }
        } else if (this.f10829e.f10539d == null || (vi0VarA = ((s50) this.f10828d.zzb()).a(i4, str)) == null) {
            return null;
        }
        return new wi0(vi0VarA, k6.f9700f);
    }
}
