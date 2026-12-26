package za;

import android.text.TextUtils;
import android.util.Log;
import cf.nj;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends nj {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f37059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FirebaseAuth f37060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f37061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f37062i;

    public /* synthetic */ a0(FirebaseAuth firebaseAuth, Object obj, Object obj2, int i4) {
        this.f37059f = i4;
        this.f37061h = obj;
        this.f37062i = obj2;
        this.f37060g = firebaseAuth;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [ab.r, za.e] */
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
    @Override // cf.nj
    public final Task z(String str) {
        switch (this.f37059f) {
            case 0:
                if (TextUtils.isEmpty(str)) {
                    Log.i("FirebaseAuth", "Linking email account with empty reCAPTCHA token");
                } else {
                    Log.i("FirebaseAuth", "Got reCAPTCHA token for linking email account");
                }
                FirebaseAuth firebaseAuth = this.f37060g;
                return firebaseAuth.f18328e.s(firebaseAuth.f18324a, (ab.d) this.f37061h, (c) this.f37062i, str, new e(firebaseAuth, 0));
            case 1:
                String str2 = (String) this.f37061h;
                if (TextUtils.isEmpty(str)) {
                    Log.i("FirebaseAuth", "Password reset request " + str2 + " with empty reCAPTCHA token");
                } else {
                    Log.i("FirebaseAuth", "Got reCAPTCHA token for password reset of email " + str2);
                }
                FirebaseAuth firebaseAuth2 = this.f37060g;
                com.google.android.gms.internal.p000firebaseauthapi.f fVar = firebaseAuth2.f18328e;
                ra.e eVar = firebaseAuth2.f18324a;
                a aVar = (a) this.f37062i;
                String str3 = firebaseAuth2.f18332i;
                fVar.getClass();
                aVar.E = 1;
                com.google.android.gms.internal.p000firebaseauthapi.m mVar = new com.google.android.gms.internal.p000firebaseauthapi.m(str2, aVar, str3, str);
                mVar.e(eVar);
                return fVar.r(mVar);
            default:
                String str4 = (String) this.f37061h;
                if (TextUtils.isEmpty(str)) {
                    Log.i("FirebaseAuth", "Creating user with " + str4 + " with empty reCAPTCHA token");
                } else {
                    Log.i("FirebaseAuth", "Got reCAPTCHA token for sign up with email " + str4);
                }
                FirebaseAuth firebaseAuth3 = this.f37060g;
                com.google.android.gms.internal.p000firebaseauthapi.f fVar2 = firebaseAuth3.f18328e;
                ra.e eVar2 = firebaseAuth3.f18324a;
                String str5 = (String) this.f37062i;
                String str6 = firebaseAuth3.f18332i;
                f fVar3 = new f(firebaseAuth3);
                fVar2.getClass();
                com.google.android.gms.internal.p000firebaseauthapi.k kVar = new com.google.android.gms.internal.p000firebaseauthapi.k(0, str4, str5, str6, str);
                kVar.e(eVar2);
                kVar.f16994e = fVar3;
                return fVar2.r(kVar);
        }
    }
}
