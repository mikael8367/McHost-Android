package x9;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n1 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f35648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f35649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f35650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p1 f35651e;

    public /* synthetic */ n1(p1 p1Var, String str, String str2, String str3, int i4) {
        this.f35647a = i4;
        this.f35648b = str;
        this.f35649c = str2;
        this.f35650d = str3;
        this.f35651e = p1Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f35647a) {
            case 0:
                p1 p1Var = this.f35651e;
                p1Var.f35676a.V();
                m mVar = p1Var.f35676a.f35878c;
                z3.T(mVar);
                return mVar.x0(this.f35648b, this.f35649c, this.f35650d);
            case 1:
                p1 p1Var2 = this.f35651e;
                p1Var2.f35676a.V();
                m mVar2 = p1Var2.f35676a.f35878c;
                z3.T(mVar2);
                return mVar2.x0(this.f35648b, this.f35649c, this.f35650d);
            case 2:
                p1 p1Var3 = this.f35651e;
                p1Var3.f35676a.V();
                m mVar3 = p1Var3.f35676a.f35878c;
                z3.T(mVar3);
                return mVar3.B0(this.f35648b, this.f35649c, this.f35650d);
            default:
                p1 p1Var4 = this.f35651e;
                p1Var4.f35676a.V();
                m mVar4 = p1Var4.f35676a.f35878c;
                z3.T(mVar4);
                return mVar4.B0(this.f35648b, this.f35649c, this.f35650d);
        }
    }
}
