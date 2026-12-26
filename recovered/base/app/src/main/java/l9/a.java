package l9;

import android.content.Context;
import android.os.Binder;
import android.os.Looper;
import android.os.Parcel;
import android.text.TextUtils;
import cf.pc;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.RevocationBoundService;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.internal.h0;
import com.google.android.gms.common.api.internal.j0;
import com.google.android.gms.common.api.internal.s;
import com.google.android.gms.common.api.p;
import com.google.android.gms.tasks.TaskCompletionSource;
import org.json.JSONException;
import s.f0;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends com.google.android.gms.internal.play_billing.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f26545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f26546c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i4, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", 2);
        this.f26545b = i4;
        switch (i4) {
            case 1:
                this.f26546c = taskCompletionSource;
                super("com.google.android.gms.auth.api.identity.internal.IAuthorizationCallback", 2);
                break;
            default:
                this.f26546c = taskCompletionSource;
                break;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.play_billing.h
    public final boolean E0(int i4, Parcel parcel, Parcel parcel2) {
        BasePendingResult basePendingResult;
        String strE;
        int i10 = this.f26545b;
        Object obj = this.f26546c;
        switch (i10) {
            case 0:
                if (i4 != 1) {
                    return false;
                }
                Status status = (Status) g.a(parcel, Status.CREATOR);
                p8.h hVar = (p8.h) g.a(parcel, p8.h.CREATOR);
                g.b(parcel);
                pc.t(status, hVar, (TaskCompletionSource) obj);
                return true;
            case 1:
                if (i4 != 1) {
                    return false;
                }
                Status status2 = (Status) g.a(parcel, Status.CREATOR);
                p8.a aVar = (p8.a) g.a(parcel, p8.a.CREATOR);
                g.b(parcel);
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj;
                if (status2.e()) {
                    taskCompletionSource.setResult(aVar);
                } else {
                    taskCompletionSource.setException(z.m(status2));
                }
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i4 == 1) {
                    z1();
                    r8.b bVarA = r8.b.a(revocationBoundService);
                    GoogleSignInAccount googleSignInAccountB = bVarA.b();
                    GoogleSignInOptions googleSignInOptionsE = GoogleSignInOptions.G;
                    if (googleSignInAccountB != null) {
                        String strE2 = bVarA.e("defaultGoogleSignInAccount");
                        if (TextUtils.isEmpty(strE2) || (strE = bVarA.e(r8.b.f("googleSignInOptions", strE2))) == null) {
                            googleSignInOptionsE = null;
                        } else {
                            try {
                                googleSignInOptionsE = GoogleSignInOptions.e(strE);
                            } catch (JSONException unused) {
                                googleSignInOptionsE = null;
                            }
                        }
                    }
                    z.h(googleSignInOptionsE);
                    q8.a aVar2 = new q8.a(revocationBoundService, o8.a.f28572a, googleSignInOptionsE, new com.google.android.gms.common.api.h(new zb.d(8), Looper.getMainLooper()));
                    if (googleSignInAccountB != null) {
                        boolean z2 = aVar2.e() == 3;
                        r8.h.f31510a.f("Revoking access", new Object[0]);
                        Context context = aVar2.f5954a;
                        String strE3 = r8.b.a(context).e("refreshToken");
                        r8.h.b(context);
                        if (!z2) {
                            s sVar = aVar2.E;
                            r8.g gVar = new r8.g(sVar, 1);
                            sVar.a(gVar);
                            basePendingResult = gVar;
                        } else if (strE3 == null) {
                            j0 j0Var = r8.c.f31495c;
                            Status status3 = new Status(4, null, null, null);
                            z.a("Status code must not be SUCCESS", !status3.e());
                            p pVar = new p(status3);
                            pVar.s(status3);
                            basePendingResult = pVar;
                        } else {
                            r8.c cVar = new r8.c(strE3);
                            new Thread(cVar).start();
                            basePendingResult = cVar.f31497b;
                        }
                        kj.e eVar = new kj.e(19);
                        TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
                        basePendingResult.o(new h0(basePendingResult, taskCompletionSource2, eVar));
                        taskCompletionSource2.getTask();
                    } else {
                        aVar2.d();
                    }
                } else {
                    if (i4 != 2) {
                        return false;
                    }
                    z1();
                    r8.i.n(revocationBoundService).o();
                }
                return true;
        }
    }

    public void z1() {
        if (!b9.b.j((RevocationBoundService) this.f26546c, Binder.getCallingUid())) {
            throw new SecurityException(f0.n("Calling UID ", Binder.getCallingUid(), " is not Google Play services."));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", 2);
        this.f26545b = 2;
        this.f26546c = revocationBoundService;
    }
}
