package gf;

import com.android.billingclient.api.Purchase;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class z1 extends cg.c {
    public int C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f22894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ve.h f22895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Iterator f22896c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Purchase f22897d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f22898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l2 f22899f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(l2 l2Var, cg.c cVar) {
        super(cVar);
        this.f22899f = l2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f22898e = obj;
        this.C |= Integer.MIN_VALUE;
        Set set = l2.Q1;
        return this.f22899f.c0(false, this);
    }
}
