package bf;

import cf.n5;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2503a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f2505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f2506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f2507e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(c2 c2Var, String str, ag.c cVar) {
        super(2, cVar);
        this.f2506d = c2Var;
        this.f2507e = str;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f2503a) {
            case 0:
                j1 j1Var = new j1(this.f2507e, this.f2506d, cVar);
                j1Var.f2505c = obj;
                return j1Var;
            default:
                j1 j1Var2 = new j1(this.f2506d, this.f2507e, cVar);
                j1Var2.f2505c = obj;
                return j1Var2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f2503a) {
            case 0:
                break;
        }
        return ((j1) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        ug.i1 i1Var;
        switch (this.f2503a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f2504b;
                try {
                    if (i4 == 0) {
                        n5.y(obj);
                        JSONObject jSONObject = new JSONObject(this.f2507e);
                        String string = jSONObject.getString(HandleInvocationsFromAdViewer.KEY_AD_TYPE);
                        if (string != null) {
                            int iHashCode = string.hashCode();
                            c2 c2Var = this.f2506d;
                            if (iHashCode != -1265201070) {
                                if (iHashCode != -577719088) {
                                    if (iHashCode == 1156335253 && string.equals("COMMAND_AVAILABLE")) {
                                        this.f2505c = null;
                                        this.f2504b = 1;
                                        if (c2Var.g(this) == aVar) {
                                            return aVar;
                                        }
                                    }
                                } else if (string.equals("CONSOLE_CLOSE") && (i1Var = (ug.i1) c2Var.f2381q.remove(jSONObject.getString("serverId"))) != null) {
                                    i1Var.cancel(null);
                                }
                            } else if (string.equals("CONSOLE_OPEN")) {
                                String string2 = jSONObject.getString("serverId");
                                kotlin.jvm.internal.m.e(string2, "getString(...)");
                                this.f2505c = null;
                                this.f2504b = 2;
                                if (c2Var.o(string2, this) == aVar) {
                                    return aVar;
                                }
                            }
                        }
                    } else {
                        if (i4 != 1 && i4 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    break;
                } catch (Throwable th2) {
                    n5.i(th2);
                }
                return vf.r.f34459a;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f2504b;
                try {
                    if (i10 == 0) {
                        n5.y(obj);
                        c2 c2Var2 = this.f2506d;
                        String str = this.f2507e;
                        q0 q0Var = c2Var2.f2367b;
                        JSONObject jSONObjectPut = new JSONObject().put("deviceId", c2Var2.f()).put("commandId", str);
                        kotlin.jvm.internal.m.e(jSONObjectPut, "put(...)");
                        this.f2505c = null;
                        this.f2504b = 1;
                        if (q0Var.a("deferred", jSONObjectPut, this) == aVar2) {
                            return aVar2;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    break;
                } catch (Throwable th3) {
                    n5.i(th3);
                }
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(String str, c2 c2Var, ag.c cVar) {
        super(2, cVar);
        this.f2507e = str;
        this.f2506d = c2Var;
    }
}
