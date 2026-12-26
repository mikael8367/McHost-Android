package s5;

import android.text.TextUtils;
import cf.sj;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import qf.t1;
import r5.i0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends d9.a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f32009o = r5.v.g("WorkContinuationImpl");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f32010g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f32011h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f32012i;
    public final List j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f32013k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f32014l = new ArrayList();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f32015m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public r5.w f32016n;

    public k(p pVar, String str, int i4, List list, int i10) {
        this.f32010g = pVar;
        this.f32011h = str;
        this.f32012i = i4;
        this.j = list;
        this.f32013k = new ArrayList(list.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (i4 == 1 && ((i0) list.get(i11)).f31464b.f241u != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String string = ((i0) list.get(i11)).f31463a.toString();
            kotlin.jvm.internal.m.e(string, "id.toString()");
            this.f32013k.add(string);
            this.f32014l.add(string);
        }
    }

    public static HashSet s(k kVar) {
        HashSet hashSet = new HashSet();
        kVar.getClass();
        return hashSet;
    }

    public final r5.w r() {
        String str;
        if (this.f32015m) {
            r5.v.e().h(f32009o, "Already enqueued work ids (" + TextUtils.join(", ", this.f32013k) + ")");
        } else {
            p pVar = this.f32010g;
            r5.w wVar = pVar.f32025b.f31418m;
            int i4 = this.f32012i;
            if (i4 == 1) {
                str = "REPLACE";
            } else if (i4 == 2) {
                str = "KEEP";
            } else if (i4 == 3) {
                str = "APPEND";
            } else {
                if (i4 != 4) {
                    throw null;
                }
                str = "APPEND_OR_REPLACE";
            }
            this.f32016n = sj.k(wVar, "EnqueueRunnable_".concat(str), ((c6.c) pVar.f32027d).f2971a, new t1(this, 2));
        }
        return this.f32016n;
    }
}
