package d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f18915b;

    public /* synthetic */ d(o oVar, int i4) {
        this.f18914a = i4;
        this.f18915b = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18914a) {
            case 0:
                o this$0 = this.f18915b;
                kotlin.jvm.internal.m.f(this$0, "this$0");
                this$0.invalidateMenu();
                return;
            default:
                o this$1 = this.f18915b;
                kotlin.jvm.internal.m.f(this$1, "this$0");
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e10) {
                    if (!kotlin.jvm.internal.m.a(e10.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e10;
                    }
                    return;
                } catch (NullPointerException e11) {
                    if (!kotlin.jvm.internal.m.a(e11.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                        throw e11;
                    }
                    return;
                }
        }
    }
}
