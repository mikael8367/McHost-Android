package lf;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.IntentSender;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w3 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27691a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f27692b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27696f;

    public /* synthetic */ w3(Context context, String str, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3) {
        this.f27692b = context;
        this.f27693c = str;
        this.f27694d = t0Var;
        this.f27695e = t0Var2;
        this.f27696f = t0Var3;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    @Override // kg.c
    public final Object invoke(Object obj) {
        String str;
        Object objI;
        switch (this.f27691a) {
            case 0:
                Context context = this.f27692b;
                l0.t0 t0Var = this.f27694d;
                String str2 = this.f27693c;
                l0.t0 t0Var2 = this.f27695e;
                l0.t0 t0Var3 = this.f27696f;
                if (((Boolean) obj).booleanValue()) {
                    Context context2 = context instanceof Activity ? (Activity) context : null;
                    if (context2 == null) {
                        ContextWrapper contextWrapper = context instanceof ContextWrapper ? (ContextWrapper) context : null;
                        Context baseContext = contextWrapper != null ? contextWrapper.getBaseContext() : null;
                        context2 = baseContext instanceof Activity ? (Activity) baseContext : null;
                    }
                    if (context2 == null) {
                        context2 = context;
                    }
                    l9.m mVarJ = s5.r.j(context2);
                    cf.t3 t3Var = cf.t3.f4887a;
                    mVarJ.d(cf.t3.g()).addOnSuccessListener(new b7.b(new w3(context, str2, t0Var2, t0Var3, t0Var), 19)).addOnFailureListener(new e.b(t0Var3));
                } else {
                    cf.t3 t3Var2 = cf.t3.f4887a;
                    cf.t3.h(context, false);
                    t0Var.setValue(Boolean.FALSE);
                }
                break;
            default:
                Context context3 = this.f27692b;
                String str3 = this.f27693c;
                l0.t0 t0Var4 = this.f27694d;
                l0.t0 t0Var5 = this.f27695e;
                l0.t0 t0Var6 = this.f27696f;
                PendingIntent pendingIntent = ((p8.a) obj).f29779f;
                if (pendingIntent == null) {
                    cf.t3 t3Var3 = cf.t3.f4887a;
                    cf.t3.h(context3, true);
                    t0Var6.setValue(Boolean.TRUE);
                    Context context4 = qf.c.f30553c;
                    if (context4 != null) {
                        try {
                            objI = context4.getString(R.string.pst_drive_on);
                        } catch (Throwable th2) {
                            objI = cf.n5.i(th2);
                        }
                        str = (String) (objI instanceof vf.h ? null : objI);
                        if (str == null) {
                            str = "Backups will also be saved to your Google Drive (on Wi‑Fi).";
                        }
                    } else {
                        str = "Backups will also be saved to your Google Drive (on Wi‑Fi).";
                    }
                    t0Var5.setValue(str);
                    break;
                } else if (pendingIntent != null) {
                    IntentSender intentSender = pendingIntent.getIntentSender();
                    kotlin.jvm.internal.m.e(intentSender, "getIntentSender(...)");
                    t0Var4.setValue(new g.k(intentSender, null, 0, 0));
                } else {
                    t0Var5.setValue(str3);
                }
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ w3(Context context, l0.t0 t0Var, String str, l0.t0 t0Var2, l0.t0 t0Var3) {
        this.f27692b = context;
        this.f27694d = t0Var;
        this.f27693c = str;
        this.f27695e = t0Var2;
        this.f27696f = t0Var3;
    }
}
