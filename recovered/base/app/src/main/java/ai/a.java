package ai;

import android.content.Context;
import com.google.android.gms.internal.ads.af0;
import com.google.android.gms.internal.ads.bz0;
import com.google.android.gms.internal.ads.dx;
import com.google.android.gms.internal.ads.dz0;
import com.google.android.gms.internal.ads.hf0;
import com.google.android.gms.internal.ads.iz;
import com.google.android.gms.internal.ads.j50;
import com.google.android.gms.internal.ads.kn0;
import com.google.android.gms.internal.ads.mm;
import com.google.android.gms.internal.ads.mt1;
import com.google.android.gms.internal.ads.n01;
import com.google.android.gms.internal.ads.n70;
import com.google.android.gms.internal.ads.nt1;
import com.google.android.gms.internal.ads.ot1;
import com.google.android.gms.internal.ads.p60;
import com.google.android.gms.internal.ads.pz0;
import com.google.android.gms.internal.ads.q30;
import com.google.android.gms.internal.ads.r80;
import com.google.android.gms.internal.ads.rt1;
import com.google.android.gms.internal.ads.s90;
import com.google.android.gms.internal.ads.st1;
import com.google.android.gms.internal.ads.tt;
import com.google.android.gms.internal.ads.v90;
import com.google.android.gms.internal.ads.x10;
import com.google.android.gms.internal.ads.x11;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f974g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f975h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f976i;
    public Object j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f977k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f978l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f979m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f980n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Object f981o;

    public a() {
        this.f968a = new HashSet();
        this.f969b = new HashSet();
        this.f970c = new HashSet();
        this.f971d = new HashSet();
        this.f972e = new HashSet();
        this.f973f = new HashSet();
        this.f974g = new HashSet();
        this.f975h = new HashSet();
        this.f976i = new HashSet();
        this.j = new HashSet();
        this.f977k = new HashSet();
        this.f978l = new HashSet();
        this.f979m = new HashSet();
        this.f980n = new HashSet();
    }

    public void a(n70 n70Var, Executor executor) {
        ((HashSet) this.f976i).add(new s90(n70Var, executor));
    }

    public void b(q7.d dVar, Executor executor) {
        ((HashSet) this.f977k).add(new s90(dVar, executor));
    }

    public void c(v90 v90Var, Executor executor) {
        ((HashSet) this.f971d).add(new s90(v90Var, executor));
    }

    public void d(r80 r80Var, Executor executor) {
        ((HashSet) this.f969b).add(new s90(r80Var, executor));
    }

    public a(ExecutorService executorService, Context context, bz0 bz0Var) {
        this.f968a = this;
        ot1 ot1VarA = ot1.a(context);
        this.f969b = ot1VarA;
        mt1 mt1VarA = mt1.a(tt.H);
        this.f970c = mt1VarA;
        ot1 ot1VarA2 = ot1.a(executorService);
        this.f971d = ot1VarA2;
        mt1 mt1VarA2 = mt1.a(new pz0(ot1VarA, mt1VarA, ot1VarA2));
        int i4 = 2;
        mt1 mt1VarA3 = mt1.a(new dx(ot1VarA, ot1VarA2, i4));
        mt1 mt1VarA4 = mt1.a(new dx(ot1VarA, ot1VarA2, 3));
        mt1 mt1VarA5 = mt1.a(new x10(mt1.a(ot1VarA2), mt1VarA, 16));
        mt1 mt1VarA6 = mt1.a(iz.f9219p);
        ot1 ot1VarA3 = ot1.a(bz0Var);
        this.f972e = ot1VarA3;
        int i10 = 0;
        mt1 mt1VarA7 = mt1.a(new pz0(mt1VarA5, mt1VarA6, ot1VarA3, i10));
        this.f973f = mt1VarA7;
        int i11 = 1;
        mt1 mt1VarA8 = mt1.a(new dx(ot1VarA2, ot1VarA3, i11));
        this.f974g = mt1VarA8;
        mt1 mt1VarA9 = mt1.a(new j50(ot1VarA, mt1VarA7, ot1VarA2, mt1VarA8, ot1VarA3, 17));
        this.f975h = mt1VarA9;
        int i12 = st1.f12923c;
        ArrayList arrayList = new ArrayList(4);
        List list = Collections.EMPTY_LIST;
        arrayList.add(mt1VarA2);
        arrayList.add(mt1VarA3);
        arrayList.add(mt1VarA4);
        arrayList.add(mt1VarA9);
        st1 st1Var = new st1(arrayList, list);
        mt1 mt1VarA10 = mt1.a(new q30(new dz0(this, i10), 23));
        mt1 mt1VarA11 = mt1.a(new q30(new dz0(this, i11), 24));
        mt1 mt1VarA12 = mt1.a(new q30(new dz0(this, i4), 25));
        mt1 mt1VarA13 = mt1.a(new q30(new dz0(this, 3), 26));
        mt1 mt1VarA14 = mt1.a(new x10(mt1VarA, mt1VarA9, 17));
        this.f976i = mt1VarA14;
        int i13 = 16;
        mt1 mt1VarA15 = mt1.a(new n01(ot1VarA3, mt1.a(new p60(mt1VarA10, mt1VarA11, mt1VarA12, mt1VarA13, ot1VarA3, ot1VarA2, mt1VarA14, 6)), mt1VarA9, ot1VarA2, mt1VarA14, 0));
        mt1 mt1VarA16 = mt1.a(new hf0(ot1VarA2, 5));
        this.j = mt1VarA16;
        mt1 mt1VarA17 = mt1.a(new x11(ot1VarA, mt1VarA14, ot1VarA3, mt1VarA16));
        mt1 mt1VarA18 = mt1.a(new n01(ot1VarA, mt1VarA14, mt1VarA16, ot1VarA3, mt1VarA7, 1));
        ArrayList arrayList2 = new ArrayList(3);
        List list2 = Collections.EMPTY_LIST;
        arrayList2.add(mt1VarA15);
        arrayList2.add(mt1VarA17);
        arrayList2.add(mt1VarA18);
        mt1 mt1VarA19 = mt1.a(new mm((rt1) st1Var, (rt1) new st1(arrayList2, list2), (nt1) ot1VarA2, mt1VarA14, 17));
        mt1 mt1VarA20 = mt1.a(tt.I);
        mt1 mt1VarA21 = mt1.a(new af0(mt1VarA, 17));
        ArrayList arrayList3 = new ArrayList(7);
        List list3 = Collections.EMPTY_LIST;
        arrayList3.add(mt1VarA20);
        arrayList3.add(mt1VarA2);
        arrayList3.add(mt1VarA3);
        arrayList3.add(mt1VarA21);
        arrayList3.add(mt1VarA4);
        arrayList3.add(mt1VarA17);
        arrayList3.add(mt1VarA18);
        mt1 mt1VarA22 = mt1.a(new kn0(mt1VarA20, new st1(arrayList3, list3), i13));
        this.f977k = mt1VarA22;
        mt1 mt1VarA23 = mt1.a(new af0(mt1VarA14, i13));
        this.f978l = mt1VarA23;
        this.f979m = mt1.a(new p60(mt1VarA19, mt1VarA15, mt1VarA22, mt1VarA14, mt1VarA7, mt1.a(new x11(ot1VarA, mt1VarA14, mt1VarA23, ot1VarA3)), ot1VarA3, 5));
        this.f980n = mt1.a(new hf0(ot1VarA, 4));
        this.f981o = mt1.a(new hf0(ot1VarA2, 6));
    }

    public a(int i4) {
        this.f968a = new boolean[256];
        this.f969b = new byte[256];
        this.f970c = new byte[18002];
        this.f971d = new byte[18002];
        this.f974g = new int[256];
        Class cls = Integer.TYPE;
        this.f977k = (int[][]) Array.newInstance((Class<?>) cls, 6, 258);
        this.f978l = (int[][]) Array.newInstance((Class<?>) cls, 6, 258);
        this.f979m = (int[][]) Array.newInstance((Class<?>) cls, 6, 258);
        this.f975h = new int[6];
        this.f976i = new int[257];
        this.f980n = new char[256];
        this.f981o = (char[][]) Array.newInstance((Class<?>) Character.TYPE, 6, 258);
        this.f972e = new byte[6];
        this.f973f = new byte[i4 * 100000];
    }
}
