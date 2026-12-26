package gf;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f22753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List f22754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f22755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f22756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22757f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, cg.c cVar) {
        super(cVar);
        this.f22756e = uVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f22755d = obj;
        this.f22757f |= Integer.MIN_VALUE;
        return u.b(this.f22756e, null, this);
    }
}
