package cf;

import java.util.concurrent.CancellationException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m9 extends cg.i implements kg.e {
    public int C;
    public final /* synthetic */ wa D;
    public final /* synthetic */ JSONObject E;
    public final /* synthetic */ String F;
    public final /* synthetic */ b0 G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public dh.d f4318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f4319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f4321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b0 f4322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4323f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m9(wa waVar, JSONObject jSONObject, String str, b0 b0Var, ag.c cVar) {
        super(2, cVar);
        this.D = waVar;
        this.E = jSONObject;
        this.F = str;
        this.G = b0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new m9(this.D, this.E, this.F, this.G, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((m9) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v7 */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th2;
        ?? r7;
        wa waVar;
        String str;
        int i4;
        b0 b0Var;
        JSONObject jSONObject;
        dh.d dVar;
        String str2;
        dh.d dVar2;
        JSONObject jSONObject2;
        String str3;
        JSONObject jSONObject3;
        dh.d dVar3;
        b0 b0Var2;
        vf.l lVar;
        Object obj2;
        bg.a aVar = bg.a.f2840a;
        int i10 = this.C;
        ?? r10 = 1;
        try {
            try {
                if (i10 == 0) {
                    n5.y(obj);
                    waVar = this.D;
                    dh.h hVar = waVar.f5184i;
                    this.f4318a = hVar;
                    this.f4319b = waVar;
                    JSONObject jSONObject4 = this.E;
                    this.f4320c = jSONObject4;
                    str = this.F;
                    this.f4321d = str;
                    b0 b0Var3 = this.G;
                    this.f4322e = b0Var3;
                    i4 = 0;
                    this.f4323f = 0;
                    this.C = 1;
                    if (hVar.a(this) != aVar) {
                        b0Var = b0Var3;
                        jSONObject = jSONObject4;
                        dVar = hVar;
                    }
                    return aVar;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    b0 b0Var4 = (b0) this.f4321d;
                    String str4 = (String) this.f4320c;
                    jSONObject2 = (JSONObject) this.f4319b;
                    dVar2 = this.f4318a;
                    try {
                        n5.y(obj);
                        b0Var2 = b0Var4;
                        jSONObject3 = jSONObject2;
                        str3 = str4;
                        dVar3 = dVar2;
                        try {
                            ne neVar = (ne) obj;
                            lVar = new vf.l(jSONObject3, Boolean.valueOf(b0Var2.a("plugin", neVar.f4434a, neVar.f4435b, neVar.f4442i, str3)), neVar);
                            obj2 = dVar3;
                        } catch (CancellationException e10) {
                            throw e10;
                        } catch (Exception unused) {
                            jSONObject2 = jSONObject3;
                            dVar2 = dVar3;
                            lVar = new vf.l(jSONObject2, Boolean.FALSE, null);
                            obj2 = dVar2;
                        } catch (Throwable th3) {
                            th2 = th3;
                            r7 = dVar3;
                            ((dh.g) r7).c();
                            throw th2;
                        }
                    } catch (CancellationException e11) {
                        e = e11;
                        throw e;
                    } catch (Exception unused2) {
                        lVar = new vf.l(jSONObject2, Boolean.FALSE, null);
                        obj2 = dVar2;
                        ((dh.g) obj2).c();
                        return lVar;
                    }
                    ((dh.g) obj2).c();
                    return lVar;
                }
                int i11 = this.f4323f;
                b0Var = this.f4322e;
                str = (String) this.f4321d;
                jSONObject = (JSONObject) this.f4320c;
                waVar = (wa) this.f4319b;
                dh.d dVar4 = this.f4318a;
                n5.y(obj);
                dVar = dVar4;
                i4 = i11;
                String string = jSONObject.getString("project_id");
                kotlin.jvm.internal.m.e(string, "getString(...)");
                this.f4318a = dVar;
                this.f4319b = jSONObject;
                this.f4320c = str2;
                this.f4321d = b0Var;
                this.f4322e = null;
                this.f4323f = i4;
                this.C = 2;
                Object objH = waVar.H(string, str2, this);
                if (objH != aVar) {
                    str3 = str2;
                    jSONObject3 = jSONObject;
                    dVar3 = dVar;
                    obj = objH;
                    b0Var2 = b0Var;
                    ne neVar2 = (ne) obj;
                    lVar = new vf.l(jSONObject3, Boolean.valueOf(b0Var2.a("plugin", neVar2.f4434a, neVar2.f4435b, neVar2.f4442i, str3)), neVar2);
                    obj2 = dVar3;
                    ((dh.g) obj2).c();
                    return lVar;
                }
                return aVar;
            } catch (CancellationException e12) {
                e = e12;
                throw e;
            } catch (Exception unused3) {
                dVar2 = dVar;
                jSONObject2 = jSONObject;
                lVar = new vf.l(jSONObject2, Boolean.FALSE, null);
                obj2 = dVar2;
                ((dh.g) obj2).c();
                return lVar;
            } catch (Throwable th4) {
                th = th4;
                r10 = dVar;
                th2 = th;
                r7 = r10;
                ((dh.g) r7).c();
                throw th2;
            }
            str2 = str;
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
